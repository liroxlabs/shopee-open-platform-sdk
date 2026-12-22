package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.List;

/**
 * Request of {@code v2.sellerchat.delete_message}
 * ({@code POST /api/v2/sellerchat/delete_message}).
 *
 * <p>Recall rules are region dependent (e.g. 10 minutes in BR/ID/PH/SG,
 * 3 minutes in TH, disabled in TW/VN).
 */
@Builder(builderClassName = "Builder")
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
    @Builder.Default
    private Integer businessType = 0;

    /** Required when {@code businessType} is not 0. */
    private Long conversationId;

    private static final List<String> TYPES =
            Arrays.asList("text", "sticker", "image", "item", "order");

    private DeleteMessageRequest(
            String messageId,
            String messageType,
            Integer businessType,
            Long conversationId) {
        this.messageId = messageId;
        this.messageType = messageType;
        this.businessType = businessType;
        this.conversationId = conversationId;
        validate();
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
}