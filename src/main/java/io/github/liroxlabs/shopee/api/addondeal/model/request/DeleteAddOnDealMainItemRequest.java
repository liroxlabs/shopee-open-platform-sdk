package io.github.liroxlabs.shopee.api.addondeal.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.add_on_deal.delete_add_on_deal_main_item}
 * ({@code POST /api/v2/add_on_deal/delete_add_on_deal_main_item}).
 *
 * <p>The request {@code main_item_list} is a plain list of item ids.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteAddOnDealMainItemRequest {

    private Long addOnDealId;

    /** The item ids of the main items to delete. */
    private List<Long> mainItemList;

    private DeleteAddOnDealMainItemRequest(Builder b) {
        this.addOnDealId = b.addOnDealId;
        this.mainItemList = b.mainItemList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("add_on_deal_id", addOnDealId);
        m.put("main_item_list", mainItemList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (addOnDealId == null || addOnDealId < 1L) {
            throw new IllegalArgumentException("addOnDealId is required");
        }
        if (mainItemList == null || mainItemList.isEmpty()) {
            throw new IllegalArgumentException("mainItemList is required");
        }
        for (Long itemId : mainItemList) {
            if (itemId == null || itemId <= 0L) {
                throw new IllegalArgumentException("mainItemList entries must be item ids > 0");
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long addOnDealId;
        private List<Long> mainItemList;

        public Builder addOnDealId(Long addOnDealId) {
            this.addOnDealId = addOnDealId;
            return this;
        }

        public Builder mainItemList(List<Long> mainItemList) {
            this.mainItemList = mainItemList;
            return this;
        }

        public DeleteAddOnDealMainItemRequest build() {
            DeleteAddOnDealMainItemRequest request = new DeleteAddOnDealMainItemRequest(this);
            request.validate();
            return request;
        }
    }
}