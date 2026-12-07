package io.github.liroxlabs.shopee.api.addondeal.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.add_on_deal.update_add_on_deal}
 * ({@code POST /api/v2/add_on_deal/update_add_on_deal}).
 */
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

    private UpdateAddOnDealRequest(Builder b) {
        this.addOnDealId = b.addOnDealId;
        this.addOnDealName = b.addOnDealName;
        this.startTime = b.startTime;
        this.endTime = b.endTime;
        this.purchaseMinSpend = b.purchaseMinSpend;
        this.perGiftNum = b.perGiftNum;
        this.promotionPurchaseLimit = b.promotionPurchaseLimit;
        this.subItemPriority = b.subItemPriority;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long addOnDealId;
        private String addOnDealName;
        private Long startTime;
        private Long endTime;
        private Double purchaseMinSpend;
        private Integer perGiftNum;
        private Integer promotionPurchaseLimit;
        private List<Long> subItemPriority;

        public Builder addOnDealId(Long addOnDealId) {
            this.addOnDealId = addOnDealId;
            return this;
        }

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

        public Builder subItemPriority(List<Long> subItemPriority) {
            this.subItemPriority = subItemPriority;
            return this;
        }

        public UpdateAddOnDealRequest build() {
            UpdateAddOnDealRequest request = new UpdateAddOnDealRequest(this);
            request.validate();
            return request;
        }
    }
}