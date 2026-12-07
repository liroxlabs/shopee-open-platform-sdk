package io.github.liroxlabs.shopee.api.addondeal.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.add_on_deal.delete_add_on_deal_sub_item}
 * ({@code POST /api/v2/add_on_deal/delete_add_on_deal_sub_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteAddOnDealSubItemRequest {

    private Long addOnDealId;
    private List<SubItemRefEntry> subItemList;

    private DeleteAddOnDealSubItemRequest(Builder b) {
        this.addOnDealId = b.addOnDealId;
        this.subItemList = b.subItemList;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long addOnDealId;
        private List<SubItemRefEntry> subItemList;

        public Builder addOnDealId(Long addOnDealId) {
            this.addOnDealId = addOnDealId;
            return this;
        }

        public Builder subItemList(List<SubItemRefEntry> subItemList) {
            this.subItemList = subItemList;
            return this;
        }

        public DeleteAddOnDealSubItemRequest build() {
            DeleteAddOnDealSubItemRequest request = new DeleteAddOnDealSubItemRequest(this);
            request.validate();
            return request;
        }
    }
}