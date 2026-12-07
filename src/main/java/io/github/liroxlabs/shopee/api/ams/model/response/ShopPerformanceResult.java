package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_shop_performance}: the shop-level AMS
 * performance summary of a date range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopPerformanceResult {

    /** Total value of affiliate marketing orders of the period. */
    private String sales;

    /** Total number of items sold via affiliate marketing. */
    private Long grossItemSold;

    /** Total number of affiliate marketing orders of the period. */
    private Long orders;

    /** Total clicks on the product links via affiliate marketing. */
    private Long clicks;

    /** Estimated total payout of the affiliate marketing orders. */
    private String estCommission;

    /**
     * Return on investment, equal to Sales divided by Est. Commission.
     */
    private String roi;

    /** Total number of buyers ordering through affiliate marketing. */
    private Long totalBuyers;

    /** Total number of new buyers ordering through affiliate marketing. */
    private Long newBuyers;

    /**
     * Effective query date range; invalid input ranges are shifted
     * automatically.
     */
    private String fetchedDateRange;
}