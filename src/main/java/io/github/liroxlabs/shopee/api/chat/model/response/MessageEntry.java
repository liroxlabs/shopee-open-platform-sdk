package io.github.liroxlabs.shopee.api.chat.model.response;

import io.github.liroxlabs.shopee.api.chat.model.common.SourceContentEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One message of {@code v2.sellerchat.get_message}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MessageEntry {

    /** Unique ID of the message. */
    private String messageId;

    /**
     * The type of the message (text, sticker, image, item, order,
     * voucher, video, ...).
     */
    private String messageType;

    /** Sender user id. */
    private Long fromId;

    /** Sender shop id. */
    private Long fromShopId;

    /** Recipient user id. */
    private Long toId;

    /** Recipient shop id. */
    private Long toShopId;

    /** Unique ID of the conversation. */
    private String conversationId;

    /** Creation time of the message. */
    private Long createdTimestamp;

    /** Region of the recipient. */
    private String region;

    /** Message status (normal, auto_reply, blocked, ...). */
    private String status;

    /** Sender side (new_webchat, ios, android, openapi, ...). */
    private String source;

    /** Message option (meaningless). */
    private Integer messageOption;

    /** The specific message content. */
    private MessageContentEntry content;

    /** Additional details about the message's origin. */
    private SourceContentEntry sourceContent;

    /** The message quoted earlier in this conversation. */
    private QuotedMsgEntry quotedMsg;

    /** Origin details (order / item). */

    /** A quoted message (simplified shape). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class QuotedMsgEntry {

        private String messageId;

        private String messageType;

        private Long fromId;

        private Long fromShopId;

        private Long toId;

        private Long toShopId;

        private String conversationId;

        private Long createdTimestamp;

        private String region;

        private String status;

        private String source;

        /** Quoted message content (same shape as {@link MessageContentEntry}). */
        private MessageContentEntry content;
    }
}
