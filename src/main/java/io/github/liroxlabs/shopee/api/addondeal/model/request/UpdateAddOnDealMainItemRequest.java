package io.github.liroxlabs.shopee.api.addondeal.model.request;

import io.github.liroxlabs.shopee.api.addondeal.model.common.MainItemEntry;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.add_on_deal.update_add_on_deal_main_item}
 * ({@code POST /api/v2/add_on_deal/update_add_on_deal_main_item}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateAddOnDealMainItemRequest {

    private Long addOnDealId;
    private List<MainItemEntry> mainItemList;

    private UpdateAddOnDealMainItemRequest(Long addOnDealId, List<MainItemEntry> mainItemList) {
        this.addOnDealId = addOnDealId;
        this.mainItemList = mainItemList;
        validate();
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
        for (MainItemEntry item : mainItemList) {
            if (item.getItemId() == null || item.getItemId() <= 0L) {
                throw new IllegalArgumentException("mainItemList[].itemId is required");
            }
            if (item.getStatus() == null
                    || (item.getStatus() != 1 && item.getStatus() != 2)) {
                throw new IllegalArgumentException(
                        "mainItemList[].status is required (1 = enable, 2 = disable)");
            }
        }
    }

    /** One main item updated in the add on deal. */
}
