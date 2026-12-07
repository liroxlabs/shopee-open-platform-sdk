package io.github.liroxlabs.shopee.api.push.inbound;

import com.fasterxml.jackson.databind.JsonNode;
import io.github.liroxlabs.shopee.core.json.JsonMapper;

/**
 * Inbound push receiver: verifies the {@code Authorization} signature, parses
 * the envelope, resolves the mechanism by its {@code code} and converts the
 * {@code data} node into the strongly typed payload of the topic.
 *
 * <p>The SDK intentionally does NOT listen on a port. Your host application
 * owns the HTTP endpoint and only needs to forward the raw body, the request
 * URL and the Authorization header:
 *
 * <pre>{@code
 * PushReceiver receiver = new PushReceiver(partnerKey);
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

    private final String partnerKey;
    private final JsonMapper jsonMapper;

    /**
     * @param partnerKey the app's partner key used to verify push signatures; must not be empty
     */
    public PushReceiver(String partnerKey) {
        this(partnerKey, new JsonMapper());
    }

    /**
     * @param partnerKey the app's partner key used to verify push signatures; must not be empty
     * @param jsonMapper mapper to parse the envelope; null uses a default {@link JsonMapper}
     */
    public PushReceiver(String partnerKey, JsonMapper jsonMapper) {
        if (partnerKey == null || partnerKey.isEmpty()) {
            throw new IllegalArgumentException("partnerKey must not be empty");
        }
        this.partnerKey = partnerKey;
        this.jsonMapper = jsonMapper == null ? new JsonMapper() : jsonMapper;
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

        if (!PushVerifier.verify(callbackUrl, body, partnerKey, authorization)) {
            return PushResult.rejected("invalid_signature", body);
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

    /** Expose the configured partner key (e.g. for logging identity, never for display). */
    public String getPartnerKey() {
        return partnerKey;
    }

    private static Long longOrNull(JsonNode node) {
        if (node == null || node.isNull()) {
            return null;
        }
        return node.canConvertToLong() ? node.asLong() : null;
    }
}