package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.shop.get_shop_notification}.
 *
 * <p>The envelope of this endpoint carries {@code cursor} + {@code data}
 * at the top level (no error/message/response wrapper); the whole body is
 * the payload.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopNotificationResult {

    /** Last notification id returned in the page (cursor for the next call). */
    private Long cursor;

    /** The notification of this page. */
    private NotificationEntry data;

    /** One shop notification. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NotificationEntry {

        /** Create time of the notification. */
        private Long createTime;

        /** Content of the notification. */
        private String content;

        /** Title of the notification. */
        private String title;

        /** Optional URL attached to the notification (seller center). */
        private String url;
    }
}