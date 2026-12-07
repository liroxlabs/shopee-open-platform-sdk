package io.github.liroxlabs.shopee.api.video.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.video.get_prodcut_performance_list} (sic - the
 * official endpoint name): the product performance list of a period.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductPerformanceListResult {

    /** The total count of products matching the condition. */
    private Integer totalCount;

    /** Whether more pages exist. */
    private Boolean hasMore;

    /** The products of the current page. */
    private List<ProductEntry> list;

    public GetProductPerformanceListResult() {
    }

    /** The performance of one product. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ProductEntry {

        /** Shopee's unique identifier for the shop. */
        private Long shopId;

        /** Shopee's unique identifier for an item. */
        private Long itemId;

        /** The name of the item. */
        private String itemName;

        /** The cover image url of the item. */
        private String itemCoverImageUrl;

        /** The description of the item. */
        private String itemDescription;

        /** The number of placed orders for the item. */
        private Long placedOrders;

        /** The number of confirmed orders for the item. */
        private Long confirmedOrders;

        /** The placed value of orders for the item. */
        private Double placedSales;

        /** The confirmed value of orders for the item. */
        private Double confirmedSales;

        /** The number of unique buyers who placed an order for the item. */
        private Long placedUniqueBuyers;

        /** The number of unique buyers who confirmed an order for the item. */
        private Long confirmedUniqueBuyers;

        /** The data date range. */
        private String fetchedDateRange;

        public ProductEntry() {
        }
    }
}