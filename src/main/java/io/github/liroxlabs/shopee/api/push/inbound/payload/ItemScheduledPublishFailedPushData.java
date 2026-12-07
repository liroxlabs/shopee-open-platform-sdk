package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Inbound push payload for {@code item_scheduled_publish_failed_push}
 * (mechanism code {@code 27}, Product Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/30">push-mechanism/30</a>.
 * Notifies that a scheduled item publish failed.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ItemScheduledPublishFailedPushData {

    public ItemScheduledPublishFailedPushData() {
    }

    /** Shop id. */
    private Long shopId;

    /** Item id whose scheduled publish failed. */
    private Long itemId;

    /** The scheduled publish time that failed, in epoch seconds. */
    private Long scheduledPublishTime;
}