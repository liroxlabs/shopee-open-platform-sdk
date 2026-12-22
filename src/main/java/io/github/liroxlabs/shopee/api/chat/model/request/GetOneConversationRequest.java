package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.sellerchat.get_one_conversation}
 * ({@code GET /api/v2/sellerchat/get_one_conversation}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOneConversationRequest {

    /** The conversation to fetch. */
    private Long conversationId;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    @Builder.Default
    private Integer businessType = 0;

    private GetOneConversationRequest(Long conversationId, Integer businessType) {
        this.conversationId = conversationId;
        this.businessType = businessType;
        validate();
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
}