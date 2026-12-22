package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ams.get_product_performance}: the AMS performance
 * of one product over a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ProductPerformanceResult {

    /** The performance rows of the product. */
    private List<PerformanceEntry> list;

    /** Total number of items that match the condition. */
    private Long totalCount;

    /** Whether there is another page. */
    private Boolean hasMore;

    /**
     * Effective query date range; invalid input ranges are shifted
     * automatically.
     */
    private String fetchedDateRange;

    /** One performance row of the product. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PerformanceEntry {

        /** The item id. */
        private Long itemId;

        /** The item name. */
        private String itemName;

        /** Total value of the product sold via affiliate marketing. */
        private String sales;

        /** Total number of the product sold via affiliate marketing. */
        private Long itemsSold;

        /** Total number of orders including the product. */
        private Long orders;

        /** Total clicks on the product links of the period. */
        private Long clicks;

        /** Estimated payout of the product. */
        private String estCommission;

        /** Return on investment (GMV / Estimated Commission). */
        private String roi;

        /** Total number of buyers who purchased the product. */
        private Long totalBuyers;

        /** Total number of new buyers who purchased the product. */
        private Long newBuyers;
    }
}