package io.github.liroxlabs.shopee.api.push.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.push.get_lost_push_message}
 * ({@code GET /api/v2/push/get_lost_push_message}).
 *
 * <p>Returns the earliest 100 lost push messages (lost within 3 days) that
 * have not been confirmed as consumed yet.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetLostPushMessageResult {

    /** The lost push messages of this page (up to 100). */
    private List<PushMessageEntry> pushMessageList;

    /** Whether more lost push messages are pending. */
    private Boolean hasNextPage;

    /** End entry of the data returned in this call; pass it back to
     * {@code v2.push.confirm_consumed_lost_push_message}. */
    private Long lastMessageId;

    /** One lost push message. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PushMessageEntry {

        /** Shop the message belongs to (0 for partner-level pushes). */
        private Long shopId;

        /** Shopee's unique identifier for a push notification. */
        private Integer code;

        /** Timestamp that indicates the message was lost. */
        private Long timestamp;

        /** Main push message data (a JSON string). */
        private String data;
    }
}