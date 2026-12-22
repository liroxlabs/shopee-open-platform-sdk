package io.github.liroxlabs.shopee.api.bundledeal.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.bundle_deal.add_bundle_deal}
 * ({@code POST /api/v2/bundle_deal/add_bundle_deal}).
 *
 * <p>Rule types: {@code FIX_PRICE = 1}, {@code DISCOUNT_PERCENTAGE = 2},
 * {@code DISCOUNT_VALUE = 3}. Only the rule-specific price field is
 * required; the rest may stay {@code null}.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddBundleDealRequest {

    public static final int RULE_TYPE_FIX_PRICE = 1;

    public static final int RULE_TYPE_DISCOUNT_PERCENTAGE = 2;

    public static final int RULE_TYPE_DISCOUNT_VALUE = 3;

    /** A max of 2 additional tiers are allowed. */
    public static final int MAX_ADDITIONAL_TIERS = 2;

    private Integer ruleType;

    /** Required when ruleType = DISCOUNT_VALUE. */
    private Double discountValue;

    /** Required when ruleType = FIX_PRICE. */
    private Double fixPrice;

    /** Required when ruleType = DISCOUNT_PERCENTAGE. */
    private Integer discountPercentage;

    /** The quantity of items the buyer must combine purchase. */
    private Integer minAmount;

    private Long startTime;

    private Long endTime;

    /** Title of the bundle deal. */
    private String name;

    /** Max number of bundle deals a buyer can get. */
    private Integer purchaseLimit;

    /** Tiered discounts (max 2). */
    private List<AdditionalTierEntry> additionalTiers;

    private AddBundleDealRequest(
            Integer ruleType,
            Double discountValue,
            Double fixPrice,
            Integer discountPercentage,
            Integer minAmount,
            Long startTime,
            Long endTime,
            String name,
            Integer purchaseLimit,
            List<AdditionalTierEntry> additionalTiers) {
        this.ruleType = ruleType;
        this.discountValue = discountValue;
        this.fixPrice = fixPrice;
        this.discountPercentage = discountPercentage;
        this.minAmount = minAmount;
        this.startTime = startTime;
        this.endTime = endTime;
        this.name = name;
        this.purchaseLimit = purchaseLimit;
        this.additionalTiers = additionalTiers;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("rule_type", ruleType);
        if (discountValue != null) {
            m.put("discount_value", discountValue);
        }
        if (fixPrice != null) {
            m.put("fix_price", fixPrice);
        }
        if (discountPercentage != null) {
            m.put("discount_percentage", discountPercentage);
        }
        m.put("min_amount", minAmount);
        m.put("start_time", startTime);
        m.put("end_time", endTime);
        m.put("name", name);
        m.put("purchase_limit", purchaseLimit);
        if (additionalTiers != null) {
            m.put("additional_tiers", additionalTiers);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (ruleType == null
                || (ruleType < RULE_TYPE_FIX_PRICE
                        && ruleType > RULE_TYPE_DISCOUNT_VALUE)) {
            throw new IllegalArgumentException(
                    "ruleType is required (1 = fix price, 2 = discount percentage,"
                            + " 3 = discount value)");
        }
        if (ruleType == RULE_TYPE_DISCOUNT_VALUE
                && (discountValue == null || discountValue <= 0D)) {
            throw new IllegalArgumentException(
                    "discountValue is required when ruleType = 3");
        }
        if (ruleType == RULE_TYPE_FIX_PRICE
                && (fixPrice == null || fixPrice <= 0D)) {
            throw new IllegalArgumentException(
                    "fixPrice is required when ruleType = 1");
        }
        if (ruleType == RULE_TYPE_DISCOUNT_PERCENTAGE
                && (discountPercentage == null
                        || discountPercentage < 1 || discountPercentage > 100)) {
            throw new IllegalArgumentException(
                    "discountPercentage is required when ruleType = 2");
        }
        if (minAmount == null || minAmount < 1) {
            throw new IllegalArgumentException("minAmount is required");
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
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
        if (purchaseLimit == null || purchaseLimit < 1) {
            throw new IllegalArgumentException("purchaseLimit is required");
        }
        if (additionalTiers != null) {
            if (additionalTiers.size() > MAX_ADDITIONAL_TIERS) {
                throw new IllegalArgumentException(
                        "additionalTiers allows at most " + MAX_ADDITIONAL_TIERS
                                + " tiers");
            }
            for (AdditionalTierEntry tier : additionalTiers) {
                if (tier.getMinAmount() == null || tier.getMinAmount() < 1) {
                    throw new IllegalArgumentException(
                            "additionalTiers[].minAmount is required");
                }
                if (ruleType == RULE_TYPE_FIX_PRICE
                        && (tier.getFixPrice() == null
                                || tier.getFixPrice() <= 0D)) {
                    throw new IllegalArgumentException(
                            "additionalTiers[].fixPrice is required when ruleType = 1");
                }
                if (ruleType == RULE_TYPE_DISCOUNT_VALUE
                        && (tier.getDiscountValue() == null
                                || tier.getDiscountValue() <= 0D)) {
                    throw new IllegalArgumentException(
                            "additionalTiers[].discountValue is required when ruleType = 3");
                }
                if (ruleType == RULE_TYPE_DISCOUNT_PERCENTAGE
                        && (tier.getDiscountPercentage() == null
                                || tier.getDiscountPercentage() < 1
                                || tier.getDiscountPercentage() > 100)) {
                    throw new IllegalArgumentException(
                            "additionalTiers[].discountPercentage is required when"
                                    + " ruleType = 2");
                }
            }
        }
    }

    /** One additional tier of the tiered discount. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AdditionalTierEntry {

        private Integer minAmount;

        private Double fixPrice;

        private Double discountValue;

        private Integer discountPercentage;
    }
}