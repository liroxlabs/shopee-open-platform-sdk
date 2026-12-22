package io.github.liroxlabs.shopee.core.auth;

import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.auth.model.ShopeeTokenResult;
import io.github.liroxlabs.shopee.core.constants.ApiConstants;
import io.github.liroxlabs.shopee.core.http.HttpResponse;
import io.github.liroxlabs.shopee.core.http.UrlUtils;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Authorization flow of the Shopee Open Platform v2:
 *
 * <ol>
 *   <li>{@link #buildShopAuthUrl(String)} - let the shop owner open the URL and
 *       authorize your partner</li>
 *   <li>Shopee redirects back to your {@code redirect} URL with a one-time
 *       {@code code} (valid 10 minutes)</li>
 *   <li>{@link #exchangeShopToken(String, long)} - trade the code for
 *       access token + refresh token</li>
 *   <li>{@link #refreshShopToken(long, String)} - renew the access token</li>
 * </ol>
 *
 * <p>Get an instance from {@code ShopeeClient.auth()}.
 * @author lizhibao
 */
public final class ShopeeAuthClient {

    private final ShopeeClient client;

    public ShopeeAuthClient(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // authorization URL
    // ------------------------------------------------------------------

    /** Builds the shop authorization URL for a shop owner to visit (client default host). */
    public String buildShopAuthUrl(String redirectUrl) {
        return buildShopAuthUrl(redirectUrl, null);
    }

    /** Builds the shop authorization URL pinned to the given gateway host. */
    public String buildShopAuthUrl(String redirectUrl, String host) {
        if (redirectUrl == null || redirectUrl.isEmpty()) {
            throw new IllegalArgumentException("redirectUrl is required");
        }
        long ts = client.currentEpochSecond();
        String sign = client.signer().sign(ApiType.PUBLIC, ApiConstants.PATH_AUTH_PARTNER,
                client.partnerId(), ts, null, null);
        Map<String, String> query = new LinkedHashMap<String, String>();
        query.put(ApiConstants.PARAM_PARTNER_ID, String.valueOf(client.partnerId()));
        query.put(ApiConstants.PARAM_TIMESTAMP, String.valueOf(ts));
        query.put(ApiConstants.PARAM_SIGN, sign);
        query.put(ApiConstants.PARAM_REDIRECT, redirectUrl);
        return UrlUtils.buildUrl(host != null ? host : client.host(),
                ApiConstants.PATH_AUTH_PARTNER, query);
    }

    // ------------------------------------------------------------------
    // token exchange (code -> tokens)
    // ------------------------------------------------------------------

    /** Exchanges the one-time authorization code for tokens (shop level). */
    public ShopeeTokenResult exchangeShopToken(String code, long shopId) {
        return exchangeShopToken(code, shopId, null);
    }

    public ShopeeTokenResult exchangeShopToken(String code, long shopId, String host) {
        checkCode(code);
        Map<String, Object> body = new LinkedHashMap<String, Object>();
        body.put(ApiConstants.PARAM_PARTNER_ID, client.partnerId());
        body.put(ApiConstants.PARAM_SHOP_ID, shopId);
        body.put("code", code);
        return doAuthRequest(ApiConstants.PATH_AUTH_TOKEN_GET, body, host);
    }

    /** Exchanges the one-time authorization code for tokens (main account level). */
    public ShopeeTokenResult exchangeAccountToken(String code, long mainAccountId) {
        return exchangeAccountToken(code, mainAccountId, null);
    }

    public ShopeeTokenResult exchangeAccountToken(String code, long mainAccountId, String host) {
        checkCode(code);
        Map<String, Object> body = new LinkedHashMap<String, Object>();
        body.put(ApiConstants.PARAM_PARTNER_ID, client.partnerId());
        body.put("main_account_id", mainAccountId);
        body.put("code", code);
        return doAuthRequest(ApiConstants.PATH_AUTH_TOKEN_GET, body, host);
    }

    // ------------------------------------------------------------------
    // token refresh
    // ------------------------------------------------------------------

    /** Refreshes the access token of a shop. */
    public ShopeeTokenResult refreshShopToken(long shopId, String refreshToken) {
        return refreshShopToken(shopId, refreshToken, null);
    }

    public ShopeeTokenResult refreshShopToken(long shopId, String refreshToken, String host) {
        checkRefreshToken(refreshToken);
        Map<String, Object> body = new LinkedHashMap<String, Object>();
        body.put(ApiConstants.PARAM_PARTNER_ID, client.partnerId());
        body.put(ApiConstants.PARAM_SHOP_ID, shopId);
        body.put("refresh_token", refreshToken);
        return doAuthRequest(ApiConstants.PATH_AUTH_ACCESS_TOKEN_GET, body, host);
    }

    /** Refreshes the access token of a merchant (main account). */
    public ShopeeTokenResult refreshMerchantToken(long merchantId, String refreshToken) {
        return refreshMerchantToken(merchantId, refreshToken, null);
    }

    public ShopeeTokenResult refreshMerchantToken(long merchantId, String refreshToken, String host) {
        checkRefreshToken(refreshToken);
        Map<String, Object> body = new LinkedHashMap<String, Object>();
        body.put(ApiConstants.PARAM_PARTNER_ID, client.partnerId());
        body.put(ApiConstants.PARAM_MERCHANT_ID, merchantId);
        body.put("refresh_token", refreshToken);
        return doAuthRequest(ApiConstants.PATH_AUTH_ACCESS_TOKEN_GET, body, host);
    }

    /**
     * Generic refresh used by the client's transparent auto-refresh path;
     * also usable directly for advanced token management.
     */
    public ShopeeTokenResult refreshAccessToken(ApiType apiType, Long scopeId,
                                                String refreshToken, String host) {
        if (scopeId == null) {
            throw new IllegalArgumentException("scopeId is required to refresh a token");
        }
        checkRefreshToken(refreshToken);
        Map<String, Object> body = new LinkedHashMap<String, Object>();
        body.put(ApiConstants.PARAM_PARTNER_ID, client.partnerId());
        body.put(apiType == ApiType.MERCHANT
                ? ApiConstants.PARAM_MERCHANT_ID : ApiConstants.PARAM_SHOP_ID, scopeId);
        body.put("refresh_token", refreshToken);
        return doAuthRequest(ApiConstants.PATH_AUTH_ACCESS_TOKEN_GET, body, host);
    }

    // ------------------------------------------------------------------
    // internals
    // ------------------------------------------------------------------

    private ShopeeTokenResult doAuthRequest(String path, Map<String, Object> body, String host) {
        ShopeeApiRequest request = ShopeeApiRequest.post(path, ApiType.PUBLIC, null, body);
        if (host != null) {
            request = request.withHost(host);
        }
        HttpResponse http = client.executeRaw(request);
        String text = http.getBody();
        if (text == null || text.trim().isEmpty()) {
            throw new ShopeeApiException("empty_response",
                    "Empty response from " + path, null, http.getStatus());
        }
        ShopeeTokenResult result;
        try {
            result = client.json().readValue(text, ShopeeTokenResult.class);
        } catch (ShopeeApiException e) {
            throw new ShopeeApiException("http_error." + http.getStatus(),
                    truncate(text), null, http.getStatus());
        }
        if (http.getStatus() >= 400 && !result.isSuccess()) {
            throw new ShopeeApiException(
                    result.getError() == null || result.getError().isEmpty()
                            ? "http_error." + http.getStatus() : result.getError(),
                    result.getMessage() != null ? result.getMessage() : truncate(text),
                    result.getRequestId(), http.getStatus());
        }
        return result;
    }

    private static void checkCode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("code is required");
        }
    }

    private static void checkRefreshToken(String refreshToken) {
        if (refreshToken == null || refreshToken.isEmpty()) {
            throw new IllegalArgumentException("refreshToken is required");
        }
    }

    private static String truncate(String s) {
        if (s == null) {
            return "";
        }
        return s.length() > 512 ? s.substring(0, 512) + "..." : s;
    }
}
