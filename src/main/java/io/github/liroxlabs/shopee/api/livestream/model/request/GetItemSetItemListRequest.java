package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.livestream.get_item_set_item_list}: the items of
 * one item set (paged).
 */
@Builder(builderClassName = "Builder")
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

    private GetItemSetItemListRequest(Long itemSetId, Integer offset, Integer pageSize) {
        this.itemSetId = itemSetId;
        this.offset = offset;
        this.pageSize = pageSize;
        validate();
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
}