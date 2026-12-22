package io.github.liroxlabs.shopee.api.addondeal.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.add_on_deal.add_add_on_deal}
 * ({@code POST /api/v2/add_on_deal/add_add_on_deal}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddAddOnDealRequest {

    /** add on discount. */
    public static final int PROMOTION_TYPE_ADD_ON_DISCOUNT = 0;

    /** gift with mini spend. */
    public static final int PROMOTION_TYPE_GIFT_WITH_MINI_SPEND = 1;

    private String addOnDealName;

    private Long startTime;

    private Long endTime;

    /** 0 = add on discount, 1 = gift with mini spend. */
    private Integer promotionType;

    /** The minimum purchase amount for gift with mini spend. */
    private Double purchaseMinSpend;

    /** Number of gifts that buyers can get (1..50). */
    private Integer perGiftNum;

    /** Max add-on products a customer can purchase per order (1..100). */
    private Integer promotionPurchaseLimit;

    private AddAddOnDealRequest(
            String addOnDealName,
            Long startTime,
            Long endTime,
            Integer promotionType,
            Double purchaseMinSpend,
            Integer perGiftNum,
            Integer promotionPurchaseLimit) {
        this.addOnDealName = addOnDealName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.promotionType = promotionType;
        this.purchaseMinSpend = purchaseMinSpend;
        this.perGiftNum = perGiftNum;
        this.promotionPurchaseLimit = promotionPurchaseLimit;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("add_on_deal_name", addOnDealName);
        m.put("start_time", startTime);
        m.put("end_time", endTime);
        m.put("promotion_type", promotionType);
        m.put("purchase_min_spend", purchaseMinSpend);
        m.put("per_gift_num", perGiftNum);
        m.put("promotion_purchase_limit", promotionPurchaseLimit);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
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
        if (promotionType == null
                || (promotionType != PROMOTION_TYPE_ADD_ON_DISCOUNT
                        && promotionType != PROMOTION_TYPE_GIFT_WITH_MINI_SPEND)) {
            throw new IllegalArgumentException("promotionType is required (0 or 1)");
        }
        if (purchaseMinSpend == null || purchaseMinSpend < 0D) {
            throw new IllegalArgumentException("purchaseMinSpend is required");
        }
        if (perGiftNum == null || perGiftNum < 1 || perGiftNum > 50) {
            throw new IllegalArgumentException("perGiftNum is required (1..50)");
        }
        if (promotionPurchaseLimit == null
                || promotionPurchaseLimit < 1 || promotionPurchaseLimit > 100) {
            throw new IllegalArgumentException(
                    "promotionPurchaseLimit is required (1..100)");
        }
    }
}