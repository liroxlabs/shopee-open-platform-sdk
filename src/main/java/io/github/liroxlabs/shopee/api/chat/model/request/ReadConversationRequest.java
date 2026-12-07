package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.read_conversation}
 * ({@code POST /api/v2/sellerchat/read_conversation}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReadConversationRequest {

    /** The conversation to mark as read. */
    private Long conversationId;

    /**
     * The last read message id; the passed id is treated as the newest
     * read message.
     */
    private String lastReadMessageId;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    private Integer businessType = 0;

    private ReadConversationRequest(Builder b) {
        this.conversationId = b.conversationId;
        this.lastReadMessageId = b.lastReadMessageId;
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
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (conversationId == null) {
            throw new IllegalArgumentException("conversationId is required");
        }
        if (lastReadMessageId == null || lastReadMessageId.isEmpty()) {
            throw new IllegalArgumentException("lastReadMessageId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long conversationId;
        private String lastReadMessageId;
        private Integer businessType = 0;

        public Builder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        public Builder lastReadMessageId(String lastReadMessageId) {
            this.lastReadMessageId = lastReadMessageId;
            return this;
        }

        public Builder businessType(Integer businessType) {
            this.businessType = businessType;
            return this;
        }

        public ReadConversationRequest build() {
            ReadConversationRequest request = new ReadConversationRequest(this);
            request.validate();
            return request;
        }
    }
}