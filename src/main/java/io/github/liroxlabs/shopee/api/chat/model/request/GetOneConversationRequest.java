package io.github.liroxlabs.shopee.api.chat.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.get_one_conversation}
 * ({@code GET /api/v2/sellerchat/get_one_conversation}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOneConversationRequest {

    /** The conversation to fetch. */
    private Long conversationId;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    private Integer businessType = 0;

    private GetOneConversationRequest(Builder b) {
        this.conversationId = b.conversationId;
        this.businessType = b.businessType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters (nulls omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (conversationId != null) {
            m.put("conversation_id", String.valueOf(conversationId));
        }
        if (businessType != null) {
            m.put("business_type", String.valueOf(businessType));
        }
        return m;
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

        public GetOneConversationRequest build() {
            GetOneConversationRequest request = new GetOneConversationRequest(this);
            request.validate();
            return request;
        }
    }
}