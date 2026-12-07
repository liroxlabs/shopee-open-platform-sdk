package io.github.liroxlabs.shopee.api.addondeal.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.add_on_deal.add_add_on_deal}
 * ({@code POST /api/v2/add_on_deal/add_add_on_deal}).
 */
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

    private AddAddOnDealRequest(Builder b) {
        this.addOnDealName = b.addOnDealName;
        this.startTime = b.startTime;
        this.endTime = b.endTime;
        this.promotionType = b.promotionType;
        this.purchaseMinSpend = b.purchaseMinSpend;
        this.perGiftNum = b.perGiftNum;
        this.promotionPurchaseLimit = b.promotionPurchaseLimit;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String addOnDealName;
        private Long startTime;
        private Long endTime;
        private Integer promotionType;
        private Double purchaseMinSpend;
        private Integer perGiftNum;
        private Integer promotionPurchaseLimit;

        public Builder addOnDealName(String addOnDealName) {
            this.addOnDealName = addOnDealName;
            return this;
        }

        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        public Builder promotionType(Integer promotionType) {
            this.promotionType = promotionType;
            return this;
        }

        public Builder purchaseMinSpend(Double purchaseMinSpend) {
            this.purchaseMinSpend = purchaseMinSpend;
            return this;
        }

        public Builder perGiftNum(Integer perGiftNum) {
            this.perGiftNum = perGiftNum;
            return this;
        }

        public Builder promotionPurchaseLimit(Integer promotionPurchaseLimit) {
            this.promotionPurchaseLimit = promotionPurchaseLimit;
            return this;
        }

        public AddAddOnDealRequest build() {
            AddAddOnDealRequest request = new AddAddOnDealRequest(this);
            request.validate();
            return request;
        }
    }
}