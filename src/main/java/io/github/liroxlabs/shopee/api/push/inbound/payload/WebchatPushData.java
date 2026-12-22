package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code webchat_push} (mechanism code {@code 10},
 * Webchat Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/10">push-mechanism/10</a>.
 * Carries a webchat message event. The payload is deeply nested:
 * {@code content} is the conversation message and its {@code content} node is
 * the message body (text / image / video / item …).
 *
 * <p>Field type notes (doc inconsistencies, tolerated):
 * <ul>
 *   <li>{@code sub_account_name} is typed string in the docs but the sample
 *       shows the numeric 0 — kept as String (0 is coerced to "0");</li>
 *   <li>{@code quoted_msg} may arrive as a single object or an array —
 *       ACCEPT_SINGLE_VALUE_AS_ARRAY covers both;</li>
 *   <li>{@code quoted_msg.message_id} is typed int64 in the docs but the sample
 *       shows an empty string — kept as String so both forms parse.</li>
 * </ul>
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class WebchatPushData {

    /** Message type, e.g. "text". */
    private String type;

    /** Region, e.g. "sg". */
    private String region;

    /** The conversation message. */
    private Content content;

    /** Conversation message envelope. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Content {

        public Content() {
        }

        /** Sender user id. */
        private String userId;

        /** Conversation id. */
        private String conversationId;

        /** Message type, e.g. "text", "image", "item". */
        private String type;

        /** Message timestamp in epoch seconds. */
        private Long timestamp;

        /** Message id. */
        private Long msgId;

        /** Business id. */
        private Long bizId;

        /** Message id (string form). */
        private String messageId;

        /** Shop id. */
        private Long shopId;

        /** Request id. */
        private String requestId;

        /** Sender user name. */
        private String fromUserName;

        /** Sender id. */
        private Long fromId;

        /** Receiver id. */
        private Long toId;

        /** Receiver user name. */
        private String toUserName;

        /** Message type, e.g. "text". */
        private String messageType;

        /** The message body. */
        private MessageContent content;

        /** Creation timestamp in epoch seconds. */
        private Long createdTimestamp;

        /** Region, e.g. "sg". */
        private String region;

        /** Whether the conversation is inside a chatbot session. */
        private Boolean inChatbotSession;

        /** Source of the conversation (item / order). */
        private SourceContent sourceContent;

        /** Sub account id that received the message. */
        private Long subAccountId;

        /** Sub account name (docs type string; sample shows numeric 0). */
        private String subAccountName;

        /** Quoted message(s) when the message quotes another one. */
        private List<QuotedMsg> quotedMsg;

        /** Business type. */
        private Integer businessType;

        /** Destination shop id. */
        private Long toShopId;

        /** Source shop id (0 when not a shop-to-shop chat). */
        private Long fromShopId;

        /** Message status, e.g. "unread", "read". */
        private String status;
    }

    /** Message body (text / media / item reference). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MessageContent {

        public MessageContent() {
        }

        /** Text body. */
        private String text;

        /** Machine translation of the text when available. */
        private Translation translation;

        /** Mid translation of the text when available. */
        private Translation mid;

        /** Link body. */
        private String url;

        /** Thumbnail url (image / video messages). */
        private String thumbUrl;

        /** Thumbnail height in pixels. */
        private Long thumbHeight;

        /** Thumbnail width in pixels. */
        private Long thumbWidth;

        /** File server id (image / video messages). */
        private Long fileServerId;

        /** Video url. */
        private String videoUrl;

        /** Video duration in seconds. */
        private Long durationSeconds;

        /** Shop id of the referenced shop. */
        private Long shopId;

        /** Item id of the referenced item. */
        private Long itemId;

        /** Pass-through data agreed between the app and the platform. */
        private String passThroughData;

        /** Nested message texts when the payload bundles several messages. */
        private List<String> messages;

        /** Whether the shop chatbot already replied. */
        private Boolean shopeeChatbotReplied;
    }

    /** Machine translation block (used for both {@code translation} and {@code mid}). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Translation {

        public Translation() {
        }

        /** Translated text. */
        private String text;

        /** Translation source. */
        private String source;

        /** Target language code. */
        private String targetLanguage;

        /** Source language code. */
        private String sourceLanguage;
    }

    /** Item / order the conversation refers to. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SourceContent {

        public SourceContent() {
        }

        /** Item id. */
        private Long itemId;

        /** Order number. */
        private String orderSn;
    }

    /** A quoted earlier message. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class QuotedMsg {

        public QuotedMsg() {
        }

        /** Quoted message id (docs type int64; sample shows empty string — String keeps both). */
        private String messageId;
    }
}