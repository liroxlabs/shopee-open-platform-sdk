package io.github.liroxlabs.shopee.api.brandportal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.principal.get_shop_sales_performance_detail}:
 * the summary and per-shop sales performance of a principal's shops.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopSalesPerformanceDetailResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-shop detail records. */
    private List<ShopDetailEntry> details;

    public GetShopSalesPerformanceDetailResult() {
    }

    /** Aggregated summary metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SummaryEntry {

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

        /** The total flash sale order value. */
        private Double flashSaleSales;

        /** The number of flash sale placed orders. */
        private Long flashSaleOrders;

        /** The number of flash sale units sold. */
        private Long flashSaleUnitsSold;

        /** The total value of placed orders using vouchers. */
        private Double voucherSales;

        /** The number of unique buyers who applied vouchers. */
        private Long voucherBuyers;

        /** Voucher usage rate = Redeemed / Claimed. */
        private Double voucherUsageRate;

        /** Voucher cost to income ratio (Voucher Cost / Gross Sales). */
        private Double voucherCir;

        /** The total cost of vouchers applied at checkout. */
        private Double voucherCost;

        public SummaryEntry() {
        }
    }

    /** A per-shop detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopDetailEntry {

        /** The shop identifier. */
        private Long shopId;

        /** The shop name. */
        private String shopName;

        /** The shop region code. */
        private String shopRegionCode;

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

        /** Average daily ATP% of top 80% GMV SKUs. */
        private Double atpTopSkusL1d;

        /** Average ATP% of top 80% GMV SKUs over a rolling 30-day period. */
        private Double atpTopSkusL30d;

        /** Average daily ATP% of all GMV SKUs. */
        private Double atpLiveSkusL1d;

        /** Average ATP% of all GMV SKUs over a rolling 30-day period. */
        private Double atpLiveSkusL30d;

        /** The total flash sale order value. */
        private Double flashSaleSales;

        /** The number of flash sale placed orders. */
        private Long flashSaleOrders;

        /** The number of flash sale units sold. */
        private Long flashSaleUnitsSold;

        /** The total value of placed orders using vouchers. */
        private Double voucherSales;

        /** The number of unique buyers who applied vouchers. */
        private Long voucherBuyers;

        /** Voucher usage rate = Redeemed / Claimed. */
        private Double voucherUsageRate;

        /** Voucher cost to income ratio (Voucher Cost / Gross Sales). */
        private Double voucherCir;

        /** The total cost of vouchers applied at checkout. */
        private Double voucherCost;

        public ShopDetailEntry() {
        }
    }
}