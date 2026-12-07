package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.unread_conversation}
 * ({@code POST /api/v2/sellerchat/unread_conversation}): mark a
 * conversation as unread.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnreadConversationRequest {

    /** The conversation to mark as unread. */
    private Long conversationId;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    private Integer businessType = 0;

    private UnreadConversationRequest(Builder b) {
        this.conversationId = b.conversationId;
        this.businessType = b.businessType;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long conversationId;
        private Integer businessType = 0;

        public Builder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        public Builder businessType(Integer businessType) {
            this.businessType = businessType;
            return this;
        }

        public UnreadConversationRequest build() {
            UnreadConversationRequest request = new UnreadConversationRequest(this);
            request.validate();
            return request;
        }
    }
}