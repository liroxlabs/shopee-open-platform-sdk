package io.github.liroxlabs.shopee.core;

import com.fasterxml.jackson.databind.JsonNode;
import io.github.liroxlabs.shopee.core.auth.ShopeeAuthClient;
import io.github.liroxlabs.shopee.core.auth.model.ShopeeTokenResult;
import io.github.liroxlabs.shopee.core.constants.ApiConstants;
import io.github.liroxlabs.shopee.core.http.BinaryHttpResponse;
import io.github.liroxlabs.shopee.core.http.HttpExecutor;
import io.github.liroxlabs.shopee.core.http.HttpResponse;
import io.github.liroxlabs.shopee.core.http.UrlUtils;
import io.github.liroxlabs.shopee.core.json.JsonMapper;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.MultipartForm;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import io.github.liroxlabs.shopee.core.shop.ShopeeShopRegistry;
import io.github.liroxlabs.shopee.core.sign.ShopeeSigner;
import io.github.liroxlabs.shopee.core.store.ShopeeTokenPair;
import io.github.liroxlabs.shopee.core.store.ShopeeTokenRefreshCoordinator;
import io.github.liroxlabs.shopee.core.store.ShopeeTokenStore;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.*;
import java.util.function.LongSupplier;

/**
 * Shopee Open Platform v2 API client.
 *
 * <p>One client per partner (partnerId + apiPartnerKey); shops are addressed per
 * call either with an explicit access token or through a {@link ShopeeShopRegistry}
 * (multi-shop setups). The client:
 *
 * <ol>
 *   <li>assembles the common parameters (partner_id, shop_id/merchant_id,
 *       timestamp, access_token) and signs the request (HMAC-SHA256, lowercase hex)</li>
 *   <li>GET: business parameters go to the query string; POST: JSON body</li>
 *   <li>parses the {@code {error, message, request_id, warning, response}} envelope</li>
 *   <li>on {@code common.error_auth}, two independent self-heals:
 *       (a) transparently refresh the access token via
 *       {@code /auth/access_token/get} and write the new pair back - gated by
 *       {@code autoRefreshTokens} (and requires a refresh token);
 *       (b) reload a newer pair from the {@link ShopeeTokenStore} and retry once -
 *       always on, regardless of {@code autoRefreshTokens}: another instance
 *       or an external refresher may have refreshed already</li>
 *   <li>multi-instance hardening (when a {@link ShopeeTokenStore} is configured):
 *       an optional {@link ShopeeTokenRefreshCoordinator} lets only one instance
 *       refresh at a time (losers wait for the store to change); a failed
 *       refresh re-loads the store in case another instance already
 *       refreshed, and retries once with the stored pair</li>
 *   <li>API partner key rotation: on {@code error_partner_key_expired} /
 *       {@code error_sign} a configured {@link ApiPartnerKeyProvider} is
 *       consulted once and the call retried when the key changed; keys can
 *       also be hot-swapped via {@link #updateApiPartnerKey(String)} or
 *       {@link #reloadApiPartnerKey()}</li>
 * </ol>
 *
 * <p>Business errors are returned in {@link ShopeeApiResponse} (check
 * {@code isSuccess()}); network/transport failures throw
 * {@link ShopeeApiException}.
 *
 * <p>Build instances with {@link ShopeeClientBuilder}.
 */
@Slf4j
public final class ShopeeClient {

    private final long partnerId;
    private final String defaultHost;
    private final ShopeeSigner signer;
    /** Nullable: rotation source, consulted on partner-key errors and on
     *  explicit reloads - never per request. */
    private final ApiPartnerKeyProvider apiPartnerKeyProvider;
    private final HttpExecutor httpExecutor;
    private final JsonMapper jsonMapper;
    private final ShopeeShopRegistry registry;
    private final ShopeeTokenStore shopeeTokenStore;
    private final ShopeeTokenRefreshCoordinator refreshCoordinator;
    private final boolean autoRefreshTokens;
    private final LongSupplier clock;
    private volatile ShopeeAuthClient shopeeAuthClient;

    /** Lock wait / poll interval for a losing instance (package-visible for tests). */
    long lockWaitMs = 10_000L;
    long lockPollIntervalMs = 500L;

    ShopeeClient(long partnerId, String defaultHost, ShopeeSigner signer, HttpExecutor httpExecutor,
                 JsonMapper jsonMapper, ShopeeShopRegistry registry, ShopeeTokenStore shopeeTokenStore,
                 ShopeeTokenRefreshCoordinator refreshCoordinator, boolean autoRefreshTokens,
                 LongSupplier clock, ApiPartnerKeyProvider apiPartnerKeyProvider) {
        this.partnerId = partnerId;
        this.defaultHost = defaultHost;
        this.signer = signer;
        this.apiPartnerKeyProvider = apiPartnerKeyProvider;
        this.httpExecutor = httpExecutor;
        this.jsonMapper = jsonMapper;
        this.registry = registry;
        this.shopeeTokenStore = shopeeTokenStore;
        this.refreshCoordinator = refreshCoordinator;
        this.autoRefreshTokens = autoRefreshTokens;
        this.clock = clock;
    }

    // ------------------------------------------------------------------
    // accessors (used by AuthClient and advanced callers)
    // ------------------------------------------------------------------

    public long partnerId() {
        return partnerId;
    }

    /** Default gateway host of this client. */
    public String host() {
        return defaultHost;
    }

    public ShopeeSigner signer() {
        return signer;
    }

    public JsonMapper json() {
        return jsonMapper;
    }

    public boolean hasRegistry() {
        return registry != null;
    }

    /**
     * @throws IllegalStateException when this client was built without a registry
     */
    public ShopeeShopRegistry registry() {
        if (registry == null) {
            throw new IllegalStateException(
                    "No ShopRegistry configured on this client; "
                            + "use the (request, shopId, accessToken) overloads instead");
        }
        return registry;
    }

    public boolean isAutoRefreshTokens() {
        return autoRefreshTokens;
    }

    public long currentEpochSecond() {
        return clock.getAsLong();
    }

    /** The authorization-flow client (build auth URL / exchange / refresh tokens). */
    public ShopeeAuthClient auth() {
        ShopeeAuthClient local = shopeeAuthClient;
        if (local == null) {
            synchronized (this) {
                if (shopeeAuthClient == null) {
                    shopeeAuthClient = new ShopeeAuthClient(this);
                }
                local = shopeeAuthClient;
            }
        }
        return local;
    }

    // ------------------------------------------------------------------
    // API partner key rotation
    // ------------------------------------------------------------------

    /**
     * Hot-swaps the API partner key used for signing - e.g. from a Nacos
     * config listener (listener fires &rarr; call this with the new key). No
     * provider is required for this path; requests already on the wire keep
     * the signature they were built with, subsequent ones use the new key.
     *
     * @param newKey the new key; must not be null/empty
     * @throws IllegalArgumentException when the key is null/empty
     */
    public void updateApiPartnerKey(String newKey) {
        signer.updateApiPartnerKey(newKey);
        log.info("Shopee API partner key updated for partnerId={}", partnerId);
    }

    /**
     * Re-reads the key from the configured {@link ApiPartnerKeyProvider} and
     * hot-swaps it when it differs from the current one. Use from a polling
     * task to compress the error-path self-heal window; the provider is also
     * consulted automatically on partner-key errors (see
     * {@code ApiConstants.isPartnerKeyError}). A provider failure or an
     * empty/null result keeps the current key.
     *
     * @return true when the key changed
     */
    public boolean reloadApiPartnerKey() {
        if (apiPartnerKeyProvider == null) {
            return false;
        }
        String latest;
        try {
            latest = apiPartnerKeyProvider.currentApiPartnerKey();
        } catch (RuntimeException e) {
            log.warn("Shopee ApiPartnerKeyProvider failed for partnerId={}; "
                    + "keeping the current key", partnerId, e);
            return false;
        }
        if (latest == null || latest.isEmpty()) {
            log.warn("Shopee ApiPartnerKeyProvider returned no key for partnerId={}; "
                    + "keeping the current key", partnerId);
            return false;
        }
        if (latest.equals(signer.getApiPartnerKey())) {
            return false;
        }
        signer.updateApiPartnerKey(latest);
        log.info("Shopee API partner key reloaded from provider for partnerId={}", partnerId);
        return true;
    }

    // ------------------------------------------------------------------
    // execution
    // ------------------------------------------------------------------

    /**
     * Executes a request with an explicit access token (works without a
     * ShopRegistry; uses the client default host).
     */
    public <T> ShopeeApiResponse<T> execute(ShopeeApiRequest request, String accessToken,
                                            Class<T> dataType) {
        ShopTarget target = ShopTarget.of(request.getScopeId(), accessToken);
        return executeWithTarget(request, target, dataType, false);
    }

    /**
     * Executes a request with a target resolved from the ShopRegistry
     * (per-shop host + token, auto-refresh capable).
     */
    public <T> ShopeeApiResponse<T> execute(ShopTarget target, ShopeeApiRequest request,
                                            Class<T> dataType) {
        return executeWithTarget(request, target, dataType, false);
    }

    /**
     * Executes a request for a generic data type (e.g.
     * {@code new TypeReference<List<Entry>>() {}}) - needed by endpoints
     * whose {@code response} field is a JSON array.
     */
    public <T> ShopeeApiResponse<T> execute(ShopTarget target, ShopeeApiRequest request,
                                            com.fasterxml.jackson.core.type.TypeReference<T> dataType) {
        return executeWithTarget(request, target, dataType, false);
    }

    /** Signed raw request (no envelope parsing) - used by AuthClient. */
    public HttpResponse executeRaw(ShopeeApiRequest request) {
        return doHttp(request, new ShopTarget(request.getScopeId(), request.getHost(), null, null));
    }

    /**
     * Executes a signed request whose successful answer is a binary document
     * instead of the JSON envelope (e.g. {@code v2.order.download_invoice_doc}).
     *
     * <p>Returns the raw {@link HttpResponse}: inspect {@code is2xx()} and read
     * the document from {@code getBody()}. On transport failure a
     * {@link ShopeeApiException} is thrown; a non-2xx HTTP status is returned
     * as-is (the body may still carry an error message).
     *
     * <p>Note: unlike {@link #execute(ShopTarget, ShopeeApiRequest, Class)},
     * no transparent token refresh is performed (the JSON error envelope that
     * would trigger it cannot be parsed from a binary body).
     */
    public BinaryHttpResponse download(ShopTarget target, ShopeeApiRequest request) {
        long startMs = System.currentTimeMillis();
        String host = target.getHost() != null ? target.getHost() : defaultHost;
        BinaryHttpResponse http;
        try {
            SignedRequest signed = buildSignedRequest(request, target);
            http = httpExecutor.download(request.getMethod().name(), signed.url,
                    signed.headers, signed.body);
        } catch (IOException e) {
            log.warn("Shopee download network failure: path={} partnerId={} host={}",
                    request.getApiPath(), partnerId, host);
            throw new ShopeeApiException("network_error",
                    "Request to " + host + request.getApiPath() + " failed: " + e.getMessage(),
                    null, e);
        }
        log.debug("Shopee download: path={} status={} bytes={} latencyMs={}",
                request.getApiPath(), http.getStatus(), http.getBodyBytes().length,
                System.currentTimeMillis() - startMs);
        return http;
    }

    private <T> ShopeeApiResponse<T> executeWithTarget(ShopeeApiRequest request, ShopTarget target,
                                                       Class<T> dataType, boolean retried) {
        return executeCore(request, target,
                node -> jsonMapper.convertValue(node, dataType), retried);
    }

    private <T> ShopeeApiResponse<T> executeWithTarget(ShopeeApiRequest request, ShopTarget target,
                                                        com.fasterxml.jackson.core.type.TypeReference<T> dataType,
                                                        boolean retried) {
        return executeCore(request, target,
                node -> jsonMapper.convertValue(node, dataType), retried);
    }

    private <T> ShopeeApiResponse<T> executeCore(ShopeeApiRequest request, ShopTarget target,
                                                 java.util.function.Function<JsonNode, T> dataConverter,
                                                 boolean retried) {
        long startMs = System.currentTimeMillis();
        String host = target.getHost() != null ? target.getHost() : defaultHost;
        HttpResponse http;
        try {
            http = doHttp(request, target);
        } catch (ShopeeApiException e) {
            log.warn("Shopee API network failure: path={} partnerId={} host={}",
                    request.getApiPath(), partnerId, host);
            throw e;
        }

        ShopeeApiResponse<T> response =
                parseEnvelope(http.getBody(), dataConverter, request.getDataField());
        if (response == null) {
            log.warn("Shopee API non-JSON response: path={} partnerId={} host={} status={}",
                    request.getApiPath(), partnerId, host, http.getStatus());
            throw new ShopeeApiException("non_json_response." + http.getStatus(),
                    truncate(http.getBody()), null, http.getStatus());
        }

        // Transparent token handling on auth errors (multi-instance hardened).
        // Two independent capabilities:
        //   A. call /auth/access_token/get and write the new pair back - gated
        //      by autoRefreshTokens (and needs a refresh token to call with);
        //   B. reload a newer pair from the store and retry - always on, NOT
        //      gated by autoRefreshTokens: another instance or an external
        //      refresher may have refreshed already, so this instance only
        //      needs to pick the stored pair up.
        if (!response.isSuccess()
                && ApiConstants.ERROR_AUTH.equalsIgnoreCase(response.getError())
                && !retried) {
            if (autoRefreshTokens && target.getRefreshToken() != null) {
                // ---- capability A: transparent endpoint refresh ----
                // Multi-instance: only the instance holding the lock may call the
                // refresh endpoint. A loser first waits for another instance's
                // refreshed pair to appear in the store.
                boolean holdsLock = true;
                if (refreshCoordinator != null && target.getScopeId() != null) {
                    holdsLock = tryAcquireRefreshLock(target.getScopeId());
                    if (!holdsLock) {
                        ShopeeTokenPair stored = waitForStoreChange(target);
                        if (stored != null) {
                            applyStoredTokens(target, stored);
                            log.info("Shopee token reloaded from store for scopeId={} while waiting "
                                    + "for the refresh lock", target.getScopeId());
                            ShopTarget healed = target.withTokens(stored.getAccessToken(),
                                    stored.getRefreshToken());
                            return executeCore(request, healed, dataConverter, true);
                        }
                        holdsLock = tryAcquireRefreshLock(target.getScopeId());
                        // still no lock: degrade to an unlocked refresh (the lock
                        // should have expired by now, or the coordinator is down)
                    }
                }
                ShopeeTokenResult tr;
                try {
                    tr = auth().refreshAccessToken(request.getApiType(), target.getScopeId(),
                            target.getRefreshToken(), host);
                } finally {
                    if (holdsLock && refreshCoordinator != null) {
                        safeEndRefresh(target.getScopeId());
                    }
                }
                if (tr.isSuccess()) {
                    if (registry != null) {
                        Long expireAtEpochSec = tr.getExpireIn() != null
                                ? clock.getAsLong() + tr.getExpireIn()
                                : null;
                        registry.updateTokens(target.getScopeId(), tr.getAccessToken(),
                                tr.getRefreshToken(), expireAtEpochSec);
                    }
                    log.info("Shopee access token refreshed for scopeId={} after {}",
                            target.getScopeId(), response.getError());
                    ShopTarget refreshed = target.withTokens(tr.getAccessToken(), tr.getRefreshToken());
                    return executeCore(request, refreshed, dataConverter, true);
                }
                // Self-heal: our refresh may have failed because another instance
                // refreshed first and our refresh_token was rotated out from under
                // us - the store then already holds a usable pair.
                ShopeeTokenPair healed = loadNewerTokensFromStore(target);
                if (healed != null) {
                    applyStoredTokens(target, healed);
                    log.info("Shopee token reloaded from store for scopeId={} after refresh failure",
                            target.getScopeId());
                    ShopTarget healedTarget = target.withTokens(healed.getAccessToken(),
                            healed.getRefreshToken());
                    return executeCore(request, healedTarget, dataConverter, true);
                }
                log.warn("Shopee token refresh failed for scopeId={}: {} {}",
                        target.getScopeId(), tr.getError(), tr.getMessage());
            } else {
                // ---- capability B: store-reload self-heal (no endpoint call,
                // not gated by autoRefreshTokens) ----
                ShopeeTokenPair stored = loadNewerTokensFromStore(target);
                if (stored != null) {
                    applyStoredTokens(target, stored);
                    log.info("Shopee token reloaded from store for scopeId={} after {} - retrying",
                            target.getScopeId(), response.getError());
                    ShopTarget healed = target.withTokens(stored.getAccessToken(),
                            stored.getRefreshToken());
                    return executeCore(request, healed, dataConverter, true);
                }
            }
        }

        // transparent API-key reload on partner-key errors (rotation
        // self-heal): the provider is consulted at most once per call, and
        // the retry only happens when it handed back a different key
        if (!response.isSuccess()
                && apiPartnerKeyProvider != null
                && !retried
                && ApiConstants.isPartnerKeyError(response.getError())) {
            if (reloadApiPartnerKey()) {
                log.info("Shopee API partner key reloaded after {} - retrying",
                        response.getError());
                return executeCore(request, target, dataConverter, true);
            }
        }

        if (!response.isSuccess()) {
            log.warn("Shopee API error: path={} partnerId={} host={} error={} message={} "
                            + "requestId={} latencyMs={}",
                    request.getApiPath(), partnerId, host, response.getError(),
                    response.getMessage(), response.getRequestId(), System.currentTimeMillis() - startMs);
        } else {
            log.debug("Shopee API ok: path={} latencyMs={}",
                    request.getApiPath(), System.currentTimeMillis() - startMs);
        }
        return response;
    }

    // ------------------------------------------------------------------
    // multi-instance token coordination helpers
    // ------------------------------------------------------------------

    /**
     * Returns the pair stored for this shop only when it differs from what we
     * currently hold (i.e. another instance already refreshed). Never throws:
     * a store problem degrades to "no self-heal available".
     */
    private ShopeeTokenPair loadNewerTokensFromStore(ShopTarget target) {
        if (shopeeTokenStore == null || target.getScopeId() == null) {
            return null;
        }
        ShopeeTokenPair stored;
        try {
            stored = shopeeTokenStore.load(target.getScopeId());
        } catch (Exception e) {
            log.warn("TokenStore load failed during self-heal for shopId={}",
                    target.getScopeId(), e);
            return null;
        }
        if (stored == null || stored.getAccessToken() == null) {
            return null;
        }
        if (Objects.equals(stored.getAccessToken(), target.getAccessToken())
                && Objects.equals(stored.getRefreshToken(), target.getRefreshToken())) {
            return null; // store is in sync with our memory: nothing newer to heal with
        }
        return stored;
    }

    /**
     * Waits (check-then-sleep) until the store holds a pair different from
     * what we currently hold - the signal that another instance finished
     * refreshing. Returns immediately for an already-updated store, and
     * returns null when there is no store, when the shop vanished, or when
     * {@code timeoutMs} passes. Package-visible overload for tests.
     */
    ShopeeTokenPair waitForStoreChange(ShopTarget target) {
        return waitForStoreChange(target, lockWaitMs, lockPollIntervalMs);
    }

    ShopeeTokenPair waitForStoreChange(ShopTarget target, long timeoutMs, long intervalMs) {
        if (shopeeTokenStore == null || target.getScopeId() == null) {
            return null;
        }
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (true) {
            ShopeeTokenPair stored = loadNewerTokensFromStore(target);
            if (stored != null) {
                return stored;
            }
            long remaining = deadline - System.currentTimeMillis();
            if (remaining <= 0) {
                return null;
            }
            try {
                Thread.sleep(Math.min(intervalMs, remaining));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
    }

    /** In-place registry update (no-op for credential-only clients). */
    private void applyStoredTokens(ShopTarget target, ShopeeTokenPair stored) {
        if (registry != null && target.getScopeId() != null) {
            registry.updateTokens(target.getScopeId(),
                    stored.getAccessToken(), stored.getRefreshToken());
        }
    }

    private boolean tryAcquireRefreshLock(long scopeId) {
        try {
            return refreshCoordinator.tryBeginRefresh(scopeId);
        } catch (Exception e) {
            log.warn("TokenRefreshCoordinator.tryBeginRefresh failed for shopId={}; degrading "
                    + "to an unlocked refresh", scopeId, e);
            return false;
        }
    }

    private void safeEndRefresh(long scopeId) {
        try {
            refreshCoordinator.endRefresh(scopeId);
        } catch (Exception e) {
            log.warn("TokenRefreshCoordinator.endRefresh failed for shopId={} (the lock TTL "
                    + "will expire it)", scopeId, e);
        }
    }

    /** Signed request ready for sending: URL (common params + signature), body, headers. */
    private static final class SignedRequest {
        String url;
        byte[] body;
        Map<String, String> headers;
    }

    private static String[] pair(String key, String value) {
        return new String[] { key, value };
    }

    private SignedRequest buildSignedRequest(ShopeeApiRequest request, ShopTarget target) {
        long timestamp = request.getTimestamp() != null ? request.getTimestamp() : clock.getAsLong();
        String accessToken = target.getAccessToken();
        String sign = signer.sign(request.getApiType(), request.getApiPath(), partnerId,
                timestamp, accessToken, request.getScopeId());

        List<String[]> query = new ArrayList<String[]>();
        query.add(pair(ApiConstants.PARAM_PARTNER_ID, String.valueOf(partnerId)));
        if (request.getApiType() == ApiType.SHOP && request.getScopeId() != null) {
            query.add(pair(ApiConstants.PARAM_SHOP_ID, String.valueOf(request.getScopeId())));
        } else if (request.getApiType() == ApiType.MERCHANT && request.getScopeId() != null) {
            query.add(pair(ApiConstants.PARAM_MERCHANT_ID, String.valueOf(request.getScopeId())));
        } else if (request.getApiType() == ApiType.USER && request.getScopeId() != null) {
            query.add(pair(ApiConstants.PARAM_USER_ID, String.valueOf(request.getScopeId())));
        } else if (request.getApiType() == ApiType.PRINCIPAL && request.getScopeId() != null) {
            query.add(pair(ApiConstants.PARAM_PRINCIPAL_ID, String.valueOf(request.getScopeId())));
        }
        query.add(pair(ApiConstants.PARAM_TIMESTAMP, String.valueOf(timestamp)));
        if (accessToken != null && !accessToken.isEmpty()) {
            query.add(pair(ApiConstants.PARAM_ACCESS_TOKEN, accessToken));
        }
        if (request.getMethod() == HttpMethod.GET) {
            for (Map.Entry<String, String> e : request.getQueryParams().entrySet()) {
                query.add(pair(e.getKey(), e.getValue()));
            }
            for (Map.Entry<String, List<String>> e : request.getQueryParamsMulti().entrySet()) {
                if (e.getValue() == null) {
                    continue;
                }
                for (String value : e.getValue()) {
                    query.add(pair(e.getKey(), value));
                }
            }
        }
        query.add(pair(ApiConstants.PARAM_SIGN, sign));

        String host = target.getHost() != null ? target.getHost() : defaultHost;
        SignedRequest signed = new SignedRequest();
        signed.url = UrlUtils.buildUrl(host, request.getApiPath(), query);
        signed.headers = new LinkedHashMap<String, String>();

        signed.body = null;
        if (request.getMethod() == HttpMethod.POST) {
            if (request.getMultipart() != null) {
                String boundary = "shopee-sdk-" + timestamp;
                signed.body = buildMultipart(request.getMultipart(), boundary);
                signed.headers.put("Content-Type", "multipart/form-data; boundary=" + boundary);
            } else {
                if (request.getPayload() == null) {
                    throw new ShopeeApiException("invalid_request",
                            "POST request requires a payload: " + request.getApiPath());
                }
                signed.body = jsonMapper.writeAsBytes(request.getPayload());
                signed.headers.put("Content-Type", "application/json;charset=UTF-8");
            }
        }
        return signed;
    }

    private HttpResponse doHttp(ShopeeApiRequest request, ShopTarget target) {
        String host = target.getHost() != null ? target.getHost() : defaultHost;
        SignedRequest signed = buildSignedRequest(request, target);
        try {
            return httpExecutor.send(request.getMethod().name(), signed.url, signed.headers,
                    signed.body);
        } catch (java.io.IOException e) {
            throw new ShopeeApiException("network_error",
                    "Request to " + host + request.getApiPath() + " failed: " + e.getMessage(),
                    null, e);
        }
    }

    private <T> ShopeeApiResponse<T> parseEnvelope(String body, Class<T> dataType, String dataField) {
        return parseEnvelope(body, node -> jsonMapper.convertValue(node, dataType), dataField);
    }

    private <T> ShopeeApiResponse<T> parseEnvelope(
            String body, java.util.function.Function<JsonNode, T> dataConverter, String dataField) {
        if (body == null || body.trim().isEmpty()) {
            return null;
        }
        JsonNode root = jsonMapper.readTree(body);
        if (root == null || !root.isObject()) {
            return null;
        }
        ShopeeApiResponse<T> response = new ShopeeApiResponse<T>();
        response.setRawBody(body);

        // Most endpoints report the error as a string ("" = ok). The FBS invoice
        // endpoints use an int instead, where 0 means success.
        JsonNode errorNode = root.get(ApiConstants.RSP_ERROR);
        if (errorNode == null || errorNode.isNull()
                || (errorNode.isNumber() && errorNode.asLong() == 0L)) {
            response.setError("");
        } else {
            response.setError(errorNode.asText(""));
        }
        String message = root.path(ApiConstants.RSP_MESSAGE).asText("");
        if (message.isEmpty()) {
            message = root.path("msg").asText("");
        }
        if (message.isEmpty()) {
            message = root.path("error_msg").asText("");
        }
        response.setMessage(message);
        response.setRequestId(root.path(ApiConstants.RSP_REQUEST_ID).asText(null));
        if (root.has(ApiConstants.RSP_WARNING)) {
            response.setWarning(root.get(ApiConstants.RSP_WARNING).asText(null));
        }
        String field = dataField != null && !dataField.isEmpty()
                ? dataField : ApiConstants.RSP_RESPONSE;
        // "*": the payload is the whole envelope object (flat endpoints such
        // as v2.shop.get_shop_info, which carry the fields at the top level)
        JsonNode dataNode = "*".equals(field) ? root : root.get(field);
        if (dataNode != null && !dataNode.isNull()) {
            response.setData(dataConverter.apply(dataNode));
        }
        return response;
    }

    // ------------------------------------------------------------------
    // multipart/form-data assembly
    // ------------------------------------------------------------------

    private static final Charset UTF8 = Charset.forName("UTF-8");

    private static byte[] buildMultipart(MultipartForm form, String boundary) {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            for (Map.Entry<String, String> e : form.getFields().entrySet()) {
                String value = e.getValue() == null ? "" : e.getValue();
                writePart(out, boundary, e.getKey(), null, null, value.getBytes(UTF8));
            }
            writePart(out, boundary, form.getFileFieldName(), form.getFileName(),
                    form.getFileContentType(), form.getFileBytes());
            out.write(("--" + boundary + "--\r\n").getBytes(UTF8));
            return out.toByteArray();
        } catch (IOException e) {
            // writing to a ByteArrayOutputStream cannot fail
            throw new ShopeeApiException("multipart_assembly_error",
                    "Failed to assemble multipart body: " + e.getMessage(), e);
        }
    }

    private static void writePart(OutputStream out, String boundary, String name, String fileName,
                                  String contentType, byte[] content) throws IOException {
        out.write(("--" + boundary + "\r\n").getBytes(UTF8));
        StringBuilder disposition = new StringBuilder("form-data; name=\"").append(name).append('"');
        if (fileName != null) {
            disposition.append("; filename=\"").append(fileName).append('"');
        }
        out.write(("Content-Disposition: " + disposition + "\r\n").getBytes(UTF8));
        if (contentType != null && !contentType.isEmpty()) {
            out.write(("Content-Type: " + contentType + "\r\n").getBytes(UTF8));
        }
        out.write("\r\n".getBytes(UTF8));
        out.write(content);
        out.write("\r\n".getBytes(UTF8));
    }

    private static String truncate(String s) {
        if (s == null) {
            return "";
        }
        return s.length() > 512 ? s.substring(0, 512) + "..." : s;
    }
}
