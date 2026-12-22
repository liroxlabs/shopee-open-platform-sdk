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
 * Request of {@code v2.add_on_deal.update_add_on_deal}
 * ({@code POST /api/v2/add_on_deal/update_add_on_deal}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateAddOnDealRequest {

    private Long addOnDealId;

    private String addOnDealName;

    /** The start time must be 1 hour later than the current time. */
    private Long startTime;

    private Long endTime;

    private Double purchaseMinSpend;

    /** Number of gifts that buyers can get. */
    private Integer perGiftNum;

    /** Max add-on products a customer can purchase per order (1..100). */
    private Integer promotionPurchaseLimit;

    /** The display order of sub items. */
    private List<Long> subItemPriority;

    private UpdateAddOnDealRequest(
            Long addOnDealId,
            String addOnDealName,
            Long startTime,
            Long endTime,
            Double purchaseMinSpend,
            Integer perGiftNum,
            Integer promotionPurchaseLimit,
            List<Long> subItemPriority) {
        this.addOnDealId = addOnDealId;
        this.addOnDealName = addOnDealName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.purchaseMinSpend = purchaseMinSpend;
        this.perGiftNum = perGiftNum;
        this.promotionPurchaseLimit = promotionPurchaseLimit;
        this.subItemPriority = subItemPriority;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("add_on_deal_id", addOnDealId);
        m.put("add_on_deal_name", addOnDealName);
        m.put("start_time", startTime);
        m.put("end_time", endTime);
        m.put("purchase_min_spend", purchaseMinSpend);
        m.put("per_gift_num", perGiftNum);
        m.put("promotion_purchase_limit", promotionPurchaseLimit);
        m.put("sub_item_priority", subItemPriority);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (addOnDealId == null || addOnDealId < 1L) {
            throw new IllegalArgumentException("addOnDealId is required");
        }
        if (addOnDealName == null
                || addOnDealName.length() < 1
                || addOnDealName.length() > 25) {
            throw new IllegalArgumentException("addOnDealName is required (1..25 chars)");
        }
        if (startTime == null || startTime <= 0L) {
            throw new IllegalArgumentException("startTime is required");
        }
        if (endTime == null || endTime <= 0L) {
            throw new IllegalArgumentException("endTime is required");
        }
        if (endTime <= startTime) {
            throw new IllegalArgumentException("endTime must be later than startTime");
        }
        if (purchaseMinSpend == null || purchaseMinSpend < 0D) {
            throw new IllegalArgumentException("purchaseMinSpend is required");
        }
        if (perGiftNum == null || perGiftNum < 0) {
            throw new IllegalArgumentException("perGiftNum is required");
        }
        if (promotionPurchaseLimit == null
                || promotionPurchaseLimit < 1 || promotionPurchaseLimit > 100) {
            throw new IllegalArgumentException(
                    "promotionPurchaseLimit is required (1..100)");
        }
        if (subItemPriority == null) {
            throw new IllegalArgumentException("subItemPriority is required");
        }
    }
}