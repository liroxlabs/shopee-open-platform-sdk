package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ams.get_affiliate_performance}: the AMS performance
 * of one affiliate over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AffiliatePerformanceResult {

    /** The performance rows of the affiliate. */
    private List<PerformanceEntry> list;

    /** Total number of affiliates that match the condition. */
    private Long totalCount;

    /** Whether there is another page. */
    private Boolean hasMore;

    /**
     * Effective query date range; invalid input ranges are shifted
     * automatically.
     */
    private String fetchedDateRange;

    /** One performance row of the affiliate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PerformanceEntry {

        /** The affiliate id. */
        private Long affiliateId;

        /** Display name of the affiliate. */
        private String affiliateName;

        /** Login / Shopee account username of the affiliate. */
        private String affiliateUsername;

        /** Total value sold through the affiliate's promotion. */
        private String sales;

        /** Total number of items sold through the affiliate's promotion. */
        private Long itemsSold;

        /** Total number of orders through the affiliate's promotion. */
        private Long orders;

        /** Total clicks on the product links of the period. */
        private Long clicks;

        /** Estimated payout through the affiliate's promotion. */
        private String estCommission;

        /** Return on investment (GMV / Estimated Commission). */
        private String roi;

        /** Total number of buyers who purchased via the affiliate. */
        private Long totalBuyers;

        /** Total number of new buyers who purchased via the affiliate. */
        private Long newBuyers;
    }
}