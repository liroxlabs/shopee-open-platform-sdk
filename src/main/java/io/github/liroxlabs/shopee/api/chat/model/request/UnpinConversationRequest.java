package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.unpin_conversation}
 * ({@code POST /api/v2/sellerchat/unpin_conversation}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnpinConversationRequest {

    /** The conversation to unpin. */
    private Long conversationId;

    private UnpinConversationRequest(Long conversationId) {
        this.conversationId = conversationId;
        validate();
    }

    /** JSON payload of the request. */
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