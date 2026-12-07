package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.get_item_set_list}: the item sets of a
 * user (paged, optionally filtered by name keyword).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemSetListRequest {

    /** Starting entry of the page (default 0). Required. */
    private Integer offset;

    /** Page size (1-100). Required. */
    private Integer pageSize;

    /** Search item sets by their name. */
    private String keyword;

    private GetItemSetListRequest(Builder b) {
        this.offset = b.offset;
        this.pageSize = b.pageSize;
        this.keyword = b.keyword;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("offset", String.valueOf(offset));
        m.put("page_size", String.valueOf(pageSize));
        if (keyword != null) {
            m.put("keyword", keyword);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        LivestreamValidate.offset("offset", offset);
        LivestreamValidate.pageSize("pageSize", pageSize);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer offset;
        private Integer pageSize;
        private String keyword;

        public Builder offset(Integer offset) {
            this.offset = offset;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder keyword(String keyword) {
            this.keyword = keyword;
            return this;
        }

        public GetItemSetListRequest build() {
            GetItemSetListRequest request = new GetItemSetListRequest(this);
            request.validate();
            return request;
        }
    }
}