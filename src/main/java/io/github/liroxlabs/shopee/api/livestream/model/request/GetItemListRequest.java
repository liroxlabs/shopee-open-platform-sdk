package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.get_item_list}: the items of the
 * shopping bag of a livestream session (paged).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemListRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** Starting entry of the page (default 0). Required. */
    private Integer offset;

    /** Page size (1-100). Required. */
    private Integer pageSize;

    private GetItemListRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.offset = b.offset;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("session_id", String.valueOf(sessionId));
        m.put("offset", String.valueOf(offset));
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        LivestreamValidate.offset("offset", offset);
        LivestreamValidate.pageSize("pageSize", pageSize);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private Integer offset;
        private Integer pageSize;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder offset(Integer offset) {
            this.offset = offset;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetItemListRequest build() {
            GetItemListRequest request = new GetItemListRequest(this);
            request.validate();
            return request;
        }
    }
}