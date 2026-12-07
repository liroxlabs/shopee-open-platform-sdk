package io.github.liroxlabs.shopee.api.video.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.video.get_video_detail_product_performance}: the
 * performance of the products linked to one posted video (paged).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailProductPerformanceResult {

    /** The products of the current page. */
    private List<ProductEntry> list;

    /** The total count of products matching the condition. */
    private Long totalCount;

    /** Whether more pages exist. */
    private Boolean hasMore;

    public GetVideoDetailProductPerformanceResult() {
    }

    /** The performance of one product. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ProductEntry {

        /**
         * Shopee's unique identifier for the shop (the official sample
         * returns it as a string).
         */
        private String shopId;

        /**
         * Shopee's unique identifier for an item (the official sample
         * returns it as a string).
         */
        private String itemId;

        /** The name of the item. */
        private String itemName;

        /** The cover image url of the item. */
        private String itemCoverImageUrl;

        /** The description of the item. */
        private String itemDescription;

        /** The like count of the video. */
        private Long likes;

        /** The comment count of the video. */
        private Long comments;

        /** The number of product orders from the video. */
        private Long placedOrders;

        /** The value of product sales from the video. */
        private Double placedSales;

        /** The number of buyers of the product in the video. */
        private Long uniqueBuyers;

        /** The number of products sold from the video. */
        private Long soldItems;

        /** The number of product clicks from the video. */
        private Long productClicks;

        /** Product clicks divided by video views. */
        private Double productClickRate;

        /** Products sold divided by views. */
        private Double conversionRate;

        /** Product sales divided by product orders. */
        private Double salesPerOrder;

        /** Product sales divided by buyers. */
        private Double salesPerBuyer;

        public ProductEntry() {
        }
    }
}