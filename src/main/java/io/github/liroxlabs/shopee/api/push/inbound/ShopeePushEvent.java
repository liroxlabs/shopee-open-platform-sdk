package io.github.liroxlabs.shopee.api.push.inbound;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * A parsed inbound push envelope for a single push topic.
 *
 * <p>Shopee POSTs to the app's callback URL an envelope of the form
 * <pre>{@code
 * {
 *   "data": { ...topic specific payload... },
 *   "shop_id": 727720655,
 *   "code": 3,
 *   "timestamp": 1660123127
 * }
 * }</pre>
 * The {@code code} identifies the mechanism (see {@link ShopeePushTopic}); the
 * topic specific fields live under {@code data}. Shop authorisation pushes
 * carry {@code partner_id} instead of {@code shop_id}; a few topics carry a
 * couple of extra envelope fields (e.g. {@code update_time},
 * {@code supplier_id}) which are deliberately ignored.
 *
 * @param <T> the strongly typed payload class of {@link ShopeePushTopic#getDataClass()}
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopeePushEvent<T> {

    /** The topic this envelope was routed to. */
    private ShopeePushTopic topic;

    /** The strongly typed topic payload (the {@code data} node). */
    private T data;

    /** Mechanism code echoed from the envelope (equals {@link ShopeePushTopic#getCode()}). */
    private Integer code;

    /** {@code shop_id} when present; shop authorisation pushes use {@link #partnerId} instead. */
    private Long shopId;

    /** {@code partner_id} when present (shop authorisation / cancellation pushes). */
    private Long partnerId;

    /** {@code timestamp} from the envelope, in epoch seconds. */
    private Long timestamp;

    /** The raw request body the envelope was parsed from. */
    private String rawBody;
}