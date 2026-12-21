package io.github.liroxlabs.shopee.api.push.inbound;

import java.time.Duration;
import java.util.function.LongSupplier;

import com.fasterxml.jackson.databind.JsonNode;
import io.github.liroxlabs.shopee.core.json.JsonMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Inbound push receiver: verifies the {@code Authorization} signature, parses
 * the envelope, resolves the mechanism by its {@code code} and converts the
 * {@code data} node into the strongly typed payload of the topic.
 *
 * <p><b>Key:</b> push signatures are verified with the <b>push partner key</b>
 * ({@code shopee.push-partner-key}), not the API key. Since 2025-02 the push
 * mechanism has its own Live key (Console &gt; Push Mechanism &gt; Set Push);
 * apps that enabled Live Push before that still receive signatures made with
 * their original API key until the push key is reset. Hand the receiver the
 * value of {@code ShopeeProperties.pushPartnerKey()} or the equivalent config
 * entry.
 *
 * <p>The SDK intentionally does NOT listen on a port. Your host application
 * owns the HTTP endpoint and only needs to forward the raw body, the request
 * URL and the Authorization header:
 *
 * <pre>{@code
 * String pushPartnerKey = ShopeeProperties.parse(props).pushPartnerKey();
 * PushReceiver receiver = new PushReceiver(pushPartnerKey);
 *
 * // e.g. Spring:
 * @PostMapping("/shopee/push/callback")
 * public void onPush(HttpServletRequest req) throws IOException {
 *     String body = StreamUtils.copyToString(req.getInputStream(), StandardCharsets.UTF_8);
 *     PushResult<Object> result =
 *             receiver.handle(req.getRequestURL().toString(), body, req.getHeader("Authorization"));
 *     if (result.isAccepted()) {
 *         // dispatch on result.getTopic() / result.getData()
 *     } else {
 *         log.warn("push rejected: {} body={}", result.getRejectReason(), result.getRawBody());
 *     }
 * }
 * }</pre>
 *
 * <h3>Push key rotation (grace window)</h3>
 * <p>Resetting the push key in the Console takes effect on the chosen date:
 * pushes created afterwards are signed with the new key, while pushes already
 * queued keep the old signature - the platform therefore expects applications
 * to accept <b>both keys for at least one day</b> after a reset.
 * {@link #updatePushPartnerKey(String)} implements exactly that: the new key
 * becomes current, the previous key stays accepted for a grace window
 * (default {@value #DEFAULT_GRACE_PERIOD} hours) and then expires
 * automatically. Wire it to your config source:
 *
 * <pre>{@code
 * // config-listener style (e.g. Nacos):
 * receiver.updatePushPartnerKey(newKey);                       // old key kept 24h
 * receiver.updatePushPartnerKey(newKey, Duration.ofDays(2));   // custom window
 *
 * // polling / self-heal style, with a PushPartnerKeyProvider attached:
 * receiver.setPushPartnerKeyProvider(() -> configService.currentPushKey());
 * // reloadPushPartnerKey() pulls on demand, and a failed verification
 * // self-heals once (the platform may already sign with the new key while
 * // this instance still holds the old one)
 * }</pre>
 *
 * <h3>Platform semantics (per push mechanism documentation)</h3>
 * <ul>
 *   <li>the callback URL must accept POST and read the {@code Authorization} header
 *       (see {@link PushVerifier});</li>
 *   <li>Shopee expects a response within 3 seconds and retries up to 3 times
 *       (at 300s / 1800s / 10800s) — always return fast, do the heavy work
 *       asynchronously;</li>
 *   <li>no ordering guarantee between pushes and duplicates are possible —
 *       deduplicate on the business keys of the payload;</li>
 *   <li>a push only notifies that something changed; fetch the fresh state
 *       through the corresponding query API.</li>
 * </ul>
 */
public class PushReceiver {

    /** Grace window kept for the previous key after
     *  {@link #updatePushPartnerKey(String)}. The platform requires
     *  dual-key acceptance for at least one day after a push key reset, so
     *  the default is 24 hours. */
    public static final Duration DEFAULT_GRACE_PERIOD = Duration.ofHours(24);

    private static final Logger log = LoggerFactory.getLogger(PushReceiver.class);

    /** Current push key; volatile so a rotation is visible to in-flight
     *  verifications. */
    private volatile String pushPartnerKey;
    /** Previous key, accepted until {@link #graceExpiresAtSec} (null = none). */
    private volatile String gracePushPartnerKey;
    /** Unix seconds at which the grace key stops being accepted (0 = none). */
    private volatile long graceExpiresAtSec;
    /** Optional rotation source; consulted on verification failure and on
     *  explicit reloads - never on the success path. */
    private volatile PushPartnerKeyProvider keyProvider;
    private final JsonMapper jsonMapper;
    private final LongSupplier nowSeconds;

    /**
     * @param pushPartnerKey the app's push partner key used to verify push
     *                       signatures; must not be empty. See
     *                       {@code ShopeeProperties.pushPartnerKey()}
     */
    public PushReceiver(String pushPartnerKey) {
        this(pushPartnerKey, new JsonMapper());
    }

    /**
     * @param pushPartnerKey the app's push partner key used to verify push
     *                       signatures; must not be empty
     * @param jsonMapper mapper to parse the envelope; null uses a default {@link JsonMapper}
     */
    public PushReceiver(String pushPartnerKey, JsonMapper jsonMapper) {
        this(pushPartnerKey, jsonMapper, systemClock());
    }

    /** Test seam: injectable clock (unix seconds) for grace-window expiry. */
    PushReceiver(String pushPartnerKey, JsonMapper jsonMapper, LongSupplier nowSeconds) {
        if (pushPartnerKey == null || pushPartnerKey.isEmpty()) {
            throw new IllegalArgumentException("pushPartnerKey must not be empty");
        }
        this.pushPartnerKey = pushPartnerKey;
        this.jsonMapper = jsonMapper == null ? new JsonMapper() : jsonMapper;
        this.nowSeconds = nowSeconds;
    }

    private static LongSupplier systemClock() {
        return new LongSupplier() {
            @Override
            public long getAsLong() {
                return System.currentTimeMillis() / 1000L;
            }
        };
    }

    /**
     * Process one inbound push request.
     *
     * @param callbackUrl   the exact request URL the push was delivered to
     *                      (scheme://host:port/path), as used in the signature
     * @param rawBody       the raw request body, exactly as received (do not
     *                      re-serialise; the signature covers these exact bytes)
     * @param authorization the value of the HTTP {@code Authorization} header,
     *                      may be null
     * @param <T>           the expected payload type; inferred from the call site,
     *                      e.g. {@code PushResult<OrderStatusPushData> r = receiver.handle(...)}
     * @return the processing outcome, never null
     */
    @SuppressWarnings("unchecked")
    public <T> PushResult<T> handle(String callbackUrl, String rawBody, String authorization) {
        String body = rawBody == null ? "" : rawBody;

        if (!verifySignature(callbackUrl, body, authorization)) {
            // self-heal: after a Console rotation this instance may still hold
            // the old key while the platform already signs with the new one -
            // pull the configured key once and re-verify
            if (keyProvider == null || !reloadPushPartnerKey()
                    || !verifySignature(callbackUrl, body, authorization)) {
                return PushResult.rejected("invalid_signature", body);
            }
            log.info("Push signature verified after push partner key self-heal reload");
        }

        JsonNode root = jsonMapper.readTree(body);
        if (root == null || !root.isObject()) {
            return PushResult.rejected("malformed_json", body);
        }

        JsonNode codeNode = root.get("code");
        if (codeNode == null || codeNode.isNull()) {
            return PushResult.rejected("missing_code", body);
        }
        if (!codeNode.canConvertToInt()) {
            return PushResult.rejected("invalid_code", body);
        }

        int code = codeNode.asInt();
        PushTopic topic = PushTopic.fromCode(code);
        if (topic == null) {
            return PushResult.rejected("unknown_topic_code=" + code, body);
        }

        JsonNode dataNode = root.get("data");
        Object data;
        try {
            data = (dataNode == null || dataNode.isNull())
                    ? null
                    : jsonMapper.convertValue(dataNode, topic.getDataClass());
        } catch (RuntimeException e) {
            return PushResult.rejected("parse_error: " + e.getMessage(), body);
        }

        PushEvent<T> event = new PushEvent<T>();
        event.setTopic(topic);
        event.setData((T) data);
        event.setCode(code);
        event.setShopId(longOrNull(root.get("shop_id")));
        event.setPartnerId(longOrNull(root.get("partner_id")));
        event.setTimestamp(longOrNull(root.get("timestamp")));
        event.setRawBody(body);
        return PushResult.accepted(event, body);
    }

    /** Expose the current push key (identify the key; never display it). */
    public String getPushPartnerKey() {
        return pushPartnerKey;
    }

    // ------------------------------------------------------------------
    // push key rotation
    // ------------------------------------------------------------------

    /**
     * Rotates to a new push key, keeping the previous one for
     * {@link #DEFAULT_GRACE_PERIOD} (24h): the platform requires dual-key
     * acceptance for at least one day after a push key reset, because queued
     * pushes keep the old signature. Rotating to the current key is a no-op
     * (idempotent config pushes).
     *
     * @param newKey the new push key; must not be null/empty
     * @throws IllegalArgumentException when the key is null/empty
     */
    public void updatePushPartnerKey(String newKey) {
        updatePushPartnerKey(newKey, DEFAULT_GRACE_PERIOD);
    }

    /**
     * Rotates to a new push key with an explicit grace window for the previous
     * key. A zero/negative window drops the old key immediately - only safe
     * when no push signed with it can still arrive.
     *
     * @param newKey      the new push key; must not be null/empty
     * @param gracePeriod how long the previous key stays accepted; null uses
     *                    {@link #DEFAULT_GRACE_PERIOD}
     * @throws IllegalArgumentException when the key is null/empty
     */
    public void updatePushPartnerKey(String newKey, Duration gracePeriod) {
        if (newKey == null || newKey.isEmpty()) {
            throw new IllegalArgumentException("pushPartnerKey must not be empty");
        }
        if (newKey.equals(this.pushPartnerKey)) {
            return; // idempotent: same key pushed again
        }
        String old = this.pushPartnerKey;
        Duration grace = gracePeriod == null ? DEFAULT_GRACE_PERIOD : gracePeriod;
        if (grace.isZero() || grace.isNegative()) {
            this.gracePushPartnerKey = null;
            this.graceExpiresAtSec = 0L;
        } else {
            this.gracePushPartnerKey = old;
            this.graceExpiresAtSec = nowSeconds.getAsLong() + grace.getSeconds();
        }
        this.pushPartnerKey = newKey;
        log.info("Push partner key updated; previous key accepted until the grace "
                + "window ends (graceSeconds={})", grace.getSeconds());
    }

    /**
     * Re-reads the key from the configured {@link PushPartnerKeyProvider} and
     * rotates to it (same grace semantics as
     * {@link #updatePushPartnerKey(String)}) when it differs. Also invoked
     * automatically once per failing verification. A provider failure or an
     * empty/null result keeps the current key.
     *
     * @return true when the key changed
     */
    public boolean reloadPushPartnerKey() {
        PushPartnerKeyProvider provider = this.keyProvider;
        if (provider == null) {
            return false;
        }
        String latest;
        try {
            latest = provider.currentPushPartnerKey();
        } catch (RuntimeException e) {
            log.warn("PushPartnerKeyProvider failed; keeping the current push key", e);
            return false;
        }
        if (latest == null || latest.isEmpty()) {
            log.warn("PushPartnerKeyProvider returned no key; keeping the current push key");
            return false;
        }
        if (latest.equals(this.pushPartnerKey)) {
            return false;
        }
        updatePushPartnerKey(latest);
        log.info("Push partner key reloaded from provider");
        return true;
    }

    /**
     * Attaches the rotation source consulted on verification failure and on
     * {@link #reloadPushPartnerKey()}. Set it before traffic starts; the
     * provider must be cheap and thread-safe (it runs inside the push
     * response window).
     */
    public void setPushPartnerKeyProvider(PushPartnerKeyProvider keyProvider) {
        this.keyProvider = keyProvider;
    }

    /**
     * Drops the grace key immediately - e.g. once you know no push signed
     * with the previous key can arrive anymore (after the platform's minimum
     * dual-key window). The current key is untouched.
     */
    public void clearGracePushPartnerKey() {
        this.gracePushPartnerKey = null;
        this.graceExpiresAtSec = 0L;
    }

    /** Current key, then the unexpired grace key; false when neither matches. */
    private boolean verifySignature(String callbackUrl, String body, String authorization) {
        String current = this.pushPartnerKey;
        if (PushVerifier.verify(callbackUrl, body, current, authorization)) {
            return true;
        }
        String grace = this.gracePushPartnerKey;
        long expires = this.graceExpiresAtSec;
        return grace != null
                && expires > nowSeconds.getAsLong()
                && PushVerifier.verify(callbackUrl, body, grace, authorization);
    }

    private static Long longOrNull(JsonNode node) {
        if (node == null || node.isNull()) {
            return null;
        }
        return node.canConvertToLong() ? node.asLong() : null;
    }
}
