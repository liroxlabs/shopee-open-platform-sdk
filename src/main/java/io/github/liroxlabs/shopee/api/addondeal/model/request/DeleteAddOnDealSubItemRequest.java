package io.github.liroxlabs.shopee.api.addondeal.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.add_on_deal.delete_add_on_deal_sub_item}
 * ({@code POST /api/v2/add_on_deal/delete_add_on_deal_sub_item}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteAddOnDealSubItemRequest {

    private Long addOnDealId;
    private List<SubItemRefEntry> subItemList;

    private DeleteAddOnDealSubItemRequest(Long addOnDealId, List<SubItemRefEntry> subItemList) {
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
        for (SubItemRefEntry item : subItemList) {
            if (item.getItemId() == null || item.getItemId() <= 0L) {
                throw new IllegalArgumentException("subItemList[].itemId is required");
            }
            if (item.getModelId() == null || item.getModelId() < 0L) {
                throw new IllegalArgumentException("subItemList[].modelId is required");
            }
        }
    }

    /** Reference of one sub item to delete. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SubItemRefEntry {

        private Long itemId;

        /** 0 when the item has no variation. */
        private Long modelId;
    }
}