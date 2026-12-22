package io.github.liroxlabs.shopee.api.addondeal.model.request;

import io.github.liroxlabs.shopee.api.addondeal.model.common.SubItemEntry;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.add_on_deal.update_add_on_deal_sub_item}
 * ({@code POST /api/v2/add_on_deal/update_add_on_deal_sub_item}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateAddOnDealSubItemRequest {

    private Long addOnDealId;
    private List<SubItemEntry> subItemList;

    private UpdateAddOnDealSubItemRequest(Long addOnDealId, List<SubItemEntry> subItemList) {
        this.addOnDealId = addOnDealId;
        this.subItemList = subItemList;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("add_on_deal_id", addOnDealId);
        m.put("sub_item_list", subItemList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (addOnDealId == null || addOnDealId < 1L) {
            throw new IllegalArgumentException("addOnDealId is required");
        }
        if (subItemList == null || subItemList.isEmpty()) {
            throw new IllegalArgumentException("subItemList is required");
        }
        for (SubItemEntry item : subItemList) {
            if (item.getItemId() == null || item.getItemId() <= 0L) {
                throw new IllegalArgumentException("subItemList[].itemId is required");
            }
            if (item.getModelId() == null || item.getModelId() < 0L) {
                throw new IllegalArgumentException("subItemList[].modelId is required");
            }
            if (item.getStatus() == null
                    || (item.getStatus() != 1 && item.getStatus() != 2)) {
                throw new IllegalArgumentException(
                        "subItemList[].status is required (1 = enable, 2 = disable)");
            }
            if (item.getSubItemInputPrice() == null
                    || item.getSubItemInputPrice() <= 0D) {
                throw new IllegalArgumentException(
                        "subItemList[].subItemInputPrice is required");
            }
            if (item.getSubItemLimit() == null || item.getSubItemLimit() <= 0) {
                throw new IllegalArgumentException("subItemList[].subItemLimit is required");
            }
        }
    }

    /** One sub item updated in the add on deal. */
}
