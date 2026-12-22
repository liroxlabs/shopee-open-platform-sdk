package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.read_conversation}
 * ({@code POST /api/v2/sellerchat/read_conversation}).
 */
@Builder(builderClassName = "Builder")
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
    @Builder.Default
    private Integer businessType = 0;

    private ReadConversationRequest(Long conversationId, String lastReadMessageId, Integer businessType) {
        this.conversationId = conversationId;
        this.lastReadMessageId = lastReadMessageId;
        this.businessType = businessType;
        validate();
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
}