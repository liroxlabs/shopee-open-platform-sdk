package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.pin_conversation}
 * ({@code POST /api/v2/sellerchat/pin_conversation}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PinConversationRequest {

    /** The conversation to pin. */
    private Long conversationId;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    @Builder.Default
    private Integer businessType = 0;

    private PinConversationRequest(Long conversationId, Integer businessType) {
        this.conversationId = conversationId;
        this.businessType = businessType;
        validate();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the conversation id is missing
     */
    public void validate() {
        if (conversationId == null) {
            throw new IllegalArgumentException("conversationId is required");
        }
    }
}