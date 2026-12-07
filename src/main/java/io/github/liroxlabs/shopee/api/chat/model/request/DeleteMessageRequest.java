package io.github.liroxlabs.shopee.api.chat.model.request;

import java.util.Arrays;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.delete_message}
 * ({@code POST /api/v2/sellerchat/delete_message}).
 *
 * <p>Recall rules are region dependent (e.g. 10 minutes in BR/ID/PH/SG,
 * 3 minutes in TH, disabled in TW/VN).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteMessageRequest {

    /** The id of the message to recall. */
    private String messageId;

    /** Message type: text, sticker, image, item or order. */
    private String messageType;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    private Integer businessType = 0;

    /** Required when {@code businessType} is not 0. */
    private Long conversationId;

    private static final List<String> TYPES =
            Arrays.asList("text", "sticker", "image", "item", "order");

    private DeleteMessageRequest(Builder b) {
        this.messageId = b.messageId;
        this.messageType = b.messageType;
        this.businessType = b.businessType;
        this.conversationId = b.conversationId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing or
     *         the message type is unknown
     */
    public void validate() {
        if (messageId == null || messageId.isEmpty()) {
            throw new IllegalArgumentException("messageId is required");
        }
        if (messageType == null || !TYPES.contains(messageType)) {
            throw new IllegalArgumentException(
                    "messageType must be one of text/sticker/image/item/order");
        }
        if (businessType != null && businessType != 0 && conversationId == null) {
            throw new IllegalArgumentException(
                    "conversationId is required when businessType is not 0");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String messageId;
        private String messageType;
        private Integer businessType = 0;
        private Long conversationId;

        public Builder messageId(String messageId) {
            this.messageId = messageId;
            return this;
        }

        public Builder messageType(String messageType) {
            this.messageType = messageType;
            return this;
        }

        public Builder businessType(Integer businessType) {
            this.businessType = businessType;
            return this;
        }

        public Builder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        public DeleteMessageRequest build() {
            DeleteMessageRequest request = new DeleteMessageRequest(this);
            request.validate();
            return request;
        }
    }
}