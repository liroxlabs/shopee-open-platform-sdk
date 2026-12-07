package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.get_item_set_item_list}: the items of
 * one item set (paged).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemSetItemListRequest {

    /** The identifier of the item set. Required. */
    private Long itemSetId;

    /** Starting entry of the page (default 0). Required. */
    private Integer offset;

    /** Page size (1-100). Required. */
    private Integer pageSize;

    private GetItemSetItemListRequest(Builder b) {
        this.itemSetId = b.itemSetId;
        this.offset = b.offset;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("item_set_id", String.valueOf(itemSetId));
        m.put("offset", String.valueOf(offset));
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (itemSetId == null) {
            throw new IllegalArgumentException("itemSetId is required");
        }
        LivestreamValidate.offset("offset", offset);
        LivestreamValidate.pageSize("pageSize", pageSize);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long itemSetId;
        private Integer offset;
        private Integer pageSize;

        public Builder itemSetId(Long itemSetId) {
            this.itemSetId = itemSetId;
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

        public GetItemSetItemListRequest build() {
            GetItemSetItemListRequest request = new GetItemSetItemListRequest(this);
            request.validate();
            return request;
        }
    }
}