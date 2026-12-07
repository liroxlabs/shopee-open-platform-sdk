package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.get_create_product_ad_budget_suggestion}: the
 * suggested budget range for a not-yet-created product ad.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCreateProductAdBudgetSuggestionResult {

    /** The suggested budget data. */
    private BudgetEntry budget;

    /** Budget suggestion data. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class BudgetEntry {

        /** Recommended suggested budget. */
        private Double recommendedBudget;

        /** Minimum suggested budget. */
        private Double minBudget;

        /** Maximum suggested budget. */
        private Double maxBudget;
    }
}