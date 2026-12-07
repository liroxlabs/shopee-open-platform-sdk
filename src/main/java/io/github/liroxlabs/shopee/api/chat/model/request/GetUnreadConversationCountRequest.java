package io.github.liroxlabs.shopee.api.chat.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.get_unread_conversation_count}
 * ({@code GET /api/v2/sellerchat/get_unread_conversation_count}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetUnreadConversationCountRequest {

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    private Integer businessType = 0;

    private GetUnreadConversationCountRequest(Builder b) {
        this.businessType = b.businessType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters (nulls omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (businessType != null) {
            m.put("business_type", String.valueOf(businessType));
        }
        return m;
    }

    /** Always valid (only an optional enum with a default). */
    public void validate() {
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer businessType = 0;

        public Builder businessType(Integer businessType) {
            this.businessType = businessType;
            return this;
        }

        public GetUnreadConversationCountRequest build() {
            GetUnreadConversationCountRequest request =
                    new GetUnreadConversationCountRequest(this);
            request.validate();
            return request;
        }
    }
}