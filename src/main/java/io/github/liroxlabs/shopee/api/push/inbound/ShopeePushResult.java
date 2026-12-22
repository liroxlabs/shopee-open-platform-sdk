package io.github.liroxlabs.shopee.api.push.inbound;

import lombok.Getter;
import lombok.ToString;

/**
 * Outcome of processing one inbound push request by {@link PushReceiver}.
 *
 * <p>When {@link #isAccepted()} is true, {@link #getEvent()} carries the fully
 * parsed {@link ShopeePushEvent}. Otherwise {@link #getRejectReason()} explains why
 * the request was dropped:
 * <ul>
 *   <li>{@code invalid_signature} — Authorization header missing or mismatched;</li>
 *   <li>{@code malformed_json} — body is not a JSON object;</li>
 *   <li>{@code missing_code} / {@code invalid_code} — {@code code} absent or not an integer;</li>
 *   <li>{@code unknown_topic_code=<code>} — code does not match a known mechanism;</li>
 *   <li>{@code parse_error: <detail>} — the {@code data} node does not fit the topic payload.</li>
 * </ul>
 *
 * <p>Rejected requests should be answered with a success HTTP status as well
 * (Shopee retries 3 times at 300s/1800s/10800s regardless of the HTTP code),
 * but must be logged/alerted because the signature or content was not valid.
 *
 * @param <T> the strongly typed payload class the result was expected to carry
 */
@Getter
@ToString
public final class ShopeePushResult<T> {

    @Getter
    private final boolean accepted;
    private final String rejectReason;
    private final ShopeePushEvent<T> event;
    private final String rawBody;

    private ShopeePushResult(boolean accepted, String rejectReason, ShopeePushEvent<T> event, String rawBody) {
        this.accepted = accepted;
        this.rejectReason = rejectReason;
        this.event = event;
        this.rawBody = rawBody;
    }

    /** Build an accepted result around a parsed event. */
    public static <T> ShopeePushResult<T> accepted(ShopeePushEvent<T> event, String rawBody) {
        return new ShopeePushResult<T>(true, null, event, rawBody);
    }

    /** Build a rejected result. */
    public static <T> ShopeePushResult<T> rejected(String reason, String rawBody) {
        return new ShopeePushResult<T>(false, reason, null, rawBody);
    }

    /** The topic this request routed to, or null when rejected. */
    public ShopeePushTopic getTopic() {
        return event == null ? null : event.getTopic();
    }

    /** The strongly typed payload ({@code data} node), or null when rejected or absent. */
    public T getData() {
        return event == null ? null : event.getData();
    }

    /** {@code shop_id} when present, else null. */
    public Long getShopId() {
        return event == null ? null : event.getShopId();
    }

    /** {@code partner_id} when present, else null. */
    public Long getPartnerId() {
        return event == null ? null : event.getPartnerId();
    }

    /** {@code timestamp} when present, else null. */
    public Long getTimestamp() {
        return event == null ? null : event.getTimestamp();
    }
}