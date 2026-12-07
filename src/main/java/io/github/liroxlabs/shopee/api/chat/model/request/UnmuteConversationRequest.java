package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.unmute_conversation}
 * ({@code POST /api/v2/sellerchat/unmute_conversation}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnmuteConversationRequest {

    /** The conversation to unmute. */
    private Long conversationId;

    private UnmuteConversationRequest(Builder b) {
        this.conversationId = b.conversationId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long conversationId;

        public Builder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        public UnmuteConversationRequest build() {
            UnmuteConversationRequest request = new UnmuteConversationRequest(this);
            request.validate();
            return request;
        }
    }
}