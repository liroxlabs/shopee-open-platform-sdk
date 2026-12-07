package io.github.liroxlabs.shopee.api.chat.model.request;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.get_message}
 * ({@code GET /api/v2/sellerchat/get_message}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMessageRequest {

    /** The conversation to fetch messages from. */
    private Long conversationId;

    /**
     * Message id used as the start offset (fetch older messages); omit
     * to start from the latest.
     */
    private String offset;

    /** Page size; default 25, maximum 60. */
    private Integer pageSize = 25;

    /** Optional list of specific message ids to fetch. */
    private List<Long> messageIdList;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    private Integer businessType = 0;

    private GetMessageRequest(Builder b) {
        this.conversationId = b.conversationId;
        this.offset = b.offset;
        this.pageSize = b.pageSize;
        this.messageIdList = b.messageIdList;
        this.businessType = b.businessType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Single-value query parameters (nulls omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (conversationId != null) {
            m.put("conversation_id", String.valueOf(conversationId));
        }
        if (offset != null) {
            m.put("offset", offset);
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (businessType != null) {
            m.put("business_type", String.valueOf(businessType));
        }
        return m;
    }

    /** Multi-value query parameters for {@code message_id_list} (empty when unset). */
    public Map<String, List<String>> toQueryParamsMulti() {
        Map<String, List<String>> m = new LinkedHashMap<String, List<String>>();
        if (messageIdList != null && !messageIdList.isEmpty()) {
            List<String> v = new ArrayList<String>();
            for (Long id : messageIdList) {
                v.add(String.valueOf(id));
            }
            m.put("message_id_list", v);
        }
        return m;
    }

    /**
     * @throws IllegalArgumentException when the conversation id is
     *         missing or the page size is out of range
     */
    public void validate() {
        if (conversationId == null) {
            throw new IllegalArgumentException("conversationId is required");
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 60)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 60");
        }
        if (offset != null && !offset.isEmpty()
                && !offset.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("offset must be a numeric message id");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long conversationId;
        private String offset;
        private Integer pageSize = 25;
        private List<Long> messageIdList;
        private Integer businessType = 0;

        public Builder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        public Builder offset(String offset) {
            this.offset = offset;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder messageIdList(List<Long> messageIdList) {
            this.messageIdList = messageIdList;
            return this;
        }

        public Builder businessType(Integer businessType) {
            this.businessType = businessType;
            return this;
        }

        public GetMessageRequest build() {
            GetMessageRequest request = new GetMessageRequest(this);
            request.validate();
            return request;
        }
    }
}