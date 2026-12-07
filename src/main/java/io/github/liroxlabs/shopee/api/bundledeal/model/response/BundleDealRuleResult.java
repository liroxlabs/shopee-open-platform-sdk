package io.github.liroxlabs.shopee.api.bundledeal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The bundle deal rule (pricing model), shared by
 * {@code v2.bundle_deal.get_bundle_deal}, {@code get_bundle_deal_list}
 * and {@code update_bundle_deal}.
 *
 * <p>{@code additional_tiers} is a list on the wire for the list/update
 * endpoints and a single object for {@code get_bundle_deal}; the mapper
 * coerces the single object into a one-element list.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BundleDealRuleResult {

    /** 1 = fix price, 2 = discount percentage, 3 = discount value. */
    private Integer ruleType;

    private Double discountValue;

    private Double fixPrice;

    private Integer discountPercentage;

    /** The quantity of items the buyer must combine purchase. */
    private Integer minAmount;

    /** The additional tiers of the tiered discount (0..2). */
    private List<BundleDealTierEntry> additionalTiers;

    /** One additional tier. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BundleDealTierEntry {

        private Integer minAmount;

        private Double fixPrice;

        private Double discountValue;

        private Integer discountPercentage;
    }
}