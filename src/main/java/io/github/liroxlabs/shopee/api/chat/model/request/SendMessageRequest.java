package io.github.liroxlabs.shopee.api.chat.model.request;

import java.util.Arrays;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.chat.model.common.SourceContentEntry;

/**
 * Request of {@code v2.sellerchat.send_message}
 * ({@code POST /api/v2/sellerchat/send_message}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SendMessageRequest {

    /** User id of the message recipient. */
    private Long toId;

    /**
     * Message type: text, sticker, image, item, order, voucher or video.
     */
    private String messageType;

    /** The message content. */
    private MessageContentRequest content;

    /**
     * Required when {@code businessType} is not 0 (the conversation to
     * send into).
     */
    private Long conversationId;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    private Integer businessType = 0;

    /**
     * Origin of the first message of a conversation (order / item);
     * must be passed when sending the conversation's first message.
     */
    private SourceContentEntry sourceContent;

    private static final List<String> TYPES = Arrays.asList("text", "sticker", "image",
            "item", "order", "voucher", "video");

    private SendMessageRequest(Builder b) {
        this.toId = b.toId;
        this.messageType = b.messageType;
        this.content = b.content;
        this.conversationId = b.conversationId;
        this.businessType = b.businessType;
        this.sourceContent = b.sourceContent;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing,
     *         the message type is unknown or the content does not match
     *         the message type
     */
    public void validate() {
        if (toId == null) {
            throw new IllegalArgumentException("toId is required");
        }
        if (messageType == null || !TYPES.contains(messageType)) {
            throw new IllegalArgumentException(
                    "messageType must be one of text/sticker/image/item/order/voucher/video");
        }
        if (content == null) {
            throw new IllegalArgumentException("content is required");
        }
        content.validateFor(messageType);
        if (businessType != null && businessType != 0 && conversationId == null) {
            throw new IllegalArgumentException(
                    "conversationId is required when businessType is not 0");
        }
    }

    /** The {@code content} object of a send_message request. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MessageContentRequest {

        /** Text (message type = text). */
        private String text;

        /** Sticker id (message type = sticker). */
        private String stickerId;

        /** Sticker package id (message type = sticker). */
        private String stickerPackageId;

        /** Image url (message type = image). */
        private String url;

        /** Item id (message type = item). */
        private Long itemId;

        /** Order serial number (message type = order). */
        private String orderSn;

        /** Voucher id (message type = voucher). */
        private Long voucherId;

        /** Video url (message type = video). */
        private String videoUrl;

        /**
         * Validates the content against the requested message type.
         *
         * @throws IllegalArgumentException when the type-specific field is
         *         missing
         */
        public void validateFor(String messageType) {
            switch (messageType) {
                case "text":
                    if (text == null || text.isEmpty()) {
                        throw new IllegalArgumentException("content.text is required for text messages");
                    }
                    break;
                case "sticker":
                    if (stickerId == null || stickerId.isEmpty()) {
                        throw new IllegalArgumentException(
                                "content.stickerId is required for sticker messages");
                    }
                    break;
                case "image":
                    if (url == null || url.isEmpty()) {
                        throw new IllegalArgumentException("content.url is required for image messages");
                    }
                    break;
                case "item":
                    if (itemId == null) {
                        throw new IllegalArgumentException("content.itemId is required for item messages");
                    }
                    break;
                case "order":
                    if (orderSn == null || orderSn.isEmpty()) {
                        throw new IllegalArgumentException("content.orderSn is required for order messages");
                    }
                    break;
                case "voucher":
                    if (voucherId == null) {
                        throw new IllegalArgumentException(
                                "content.voucherId is required for voucher messages");
                    }
                    break;
                case "video":
                    if (videoUrl == null || videoUrl.isEmpty()) {
                        throw new IllegalArgumentException("content.videoUrl is required for video messages");
                    }
                    break;
                default:
                    break;
            }
        }
    }

    /** Origin details for the first message of a conversation. */

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long toId;
        private String messageType;
        private MessageContentRequest content;
        private Long conversationId;
        private Integer businessType = 0;
        private SourceContentEntry sourceContent;

        public Builder toId(Long toId) {
            this.toId = toId;
            return this;
        }

        public Builder messageType(String messageType) {
            this.messageType = messageType;
            return this;
        }

        public Builder content(MessageContentRequest content) {
            this.content = content;
            return this;
        }

        public Builder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        public Builder businessType(Integer businessType) {
            this.businessType = businessType;
            return this;
        }

        public Builder sourceContent(SourceContentEntry sourceContent) {
            this.sourceContent = sourceContent;
            return this;
        }

        public SendMessageRequest build() {
            SendMessageRequest request = new SendMessageRequest(this);
            request.validate();
            return request;
        }
    }
}
