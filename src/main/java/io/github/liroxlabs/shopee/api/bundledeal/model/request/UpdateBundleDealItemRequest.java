package io.github.liroxlabs.shopee.api.bundledeal.model.request;

import io.github.liroxlabs.shopee.api.bundledeal.model.common.ItemEntry;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.bundle_deal.update_bundle_deal_item}
 * ({@code POST /api/v2/bundle_deal/update_bundle_deal_item}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateBundleDealItemRequest {

    private Long bundleDealId;
    private List<ItemEntry> itemList;

    private UpdateBundleDealItemRequest(Long bundleDealId, List<ItemEntry> itemList) {
        this.bundleDealId = bundleDealId;
        this.itemList = itemList;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("bundle_deal_id", bundleDealId);
        m.put("item_list", itemList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (bundleDealId == null || bundleDealId < 1L) {
            throw new IllegalArgumentException("bundleDealId is required");
        }
        if (itemList == null || itemList.isEmpty()) {
            throw new IllegalArgumentException("itemList is required");
        }
        for (ItemEntry item : itemList) {
            if (item.getItemId() == null || item.getItemId() <= 0L) {
                throw new IllegalArgumentException("itemList[].itemId is required");
            }
            if (item.getStatus() == null
                    || (item.getStatus() != 0 && item.getStatus() != 1)) {
                throw new IllegalArgumentException(
                        "itemList[].status is required (1 = enable, 0 = disable)");
            }
        }
    }

    /** One item updated in the bundle deal. */
}
