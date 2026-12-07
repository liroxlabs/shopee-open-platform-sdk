package io.github.liroxlabs.shopee.api.brandportal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.principal.get_principal_sales_performance_detail}:
 * the summary and per-region sales performance of a principal.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPrincipalSalesPerformanceDetailResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-region detail records. */
    private List<RegionDetailEntry> details;

    public GetPrincipalSalesPerformanceDetailResult() {
    }

    /** Aggregated summary metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SummaryEntry {

        /** The currency code of all monetary metrics (USD in the summary). */
        private String currency;

        /** The total order value (paid and unpaid). */
        private Double sales;

        /** The number of placed orders, including unpaid orders. */
        private Long orders;

        /** The number of units associated with the placed orders. */
        private Long unitsSold;

        /** Average basket size = Sales / Orders. */
        private Double averageBasketSize;

        /** Items per order = Units Sold / Orders. */
        private Double itemsPerOrder;

        /** Average selling price = Sales / Units Sold. */
        private Double averageSellingPrice;

        /** The total number of item card clicks. */
        private Long productClicks;

        /** The number of visits to the product page. */
        private Long productViews;

        /** The number of unique visitors of the shop/product pages. */
        private Long uniqueVisitors;

        /** Item conversion rate = Units Sold / Product Views. */
        private Double itemConversionRate;

        /** Order conversion rate = Orders / Product Clicks. */
        private Double orderConversionRate;

        public SummaryEntry() {
        }
    }

    /** A per-region detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class RegionDetailEntry {

        /** The region code. */
        private String region;

        /** The currency code of all monetary metrics. */
        private String currency;

        /** The total order value (paid and unpaid). */
        private Double sales;

        /** The number of placed orders, including unpaid orders. */
        private Long orders;

        /** The number of units associated with the placed orders. */
        private Long unitsSold;

        /** Average basket size = Sales / Orders. */
        private Double averageBasketSize;

        /** Items per order = Units Sold / Orders. */
        private Double itemsPerOrder;

        /** Average selling price = Sales / Units Sold. */
        private Double averageSellingPrice;

        /** The total number of item card clicks. */
        private Long productClicks;

        /** The number of visits to the product page. */
        private Long productViews;

        /** The number of unique visitors of the shop/product pages. */
        private Long uniqueVisitors;

        /** Item conversion rate = Units Sold / Product Views. */
        private Double itemConversionRate;

        /** Order conversion rate = Orders / Product Clicks. */
        private Double orderConversionRate;

        public RegionDetailEntry() {
        }
    }
}