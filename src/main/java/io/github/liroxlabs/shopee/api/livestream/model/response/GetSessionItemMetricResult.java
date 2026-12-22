package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.livestream.get_session_item_metric}: the
 * per-item metrics of a session (paged).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSessionItemMetricResult {

    /** Whether more entries exist beyond this page. */
    private Boolean more;

    /** The offset for the next page when {@link #more} is true. */
    private Integer nextOffset;

    /** The item metrics of the current page. */
    private List<ItemMetricEntry> list;

    /** The item + its metrics for one entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemMetricEntry {

        /** The item. */
        private ItemEntry item;

        /** The metrics of the item during the session. */
        private MetricEntry metric;

        public ItemMetricEntry() {
        }

        /** The item block (no affiliate info). */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ItemEntry {

            /** Shopee's unique identifier for the item. */
            private Long itemId;

            /** The shop id of the item. */
            private Long shopId;

            /** The name of the item in the local language. */
            private String name;

            /** The image url of the item. */
            private String imageUrl;

            /** The price information of the item. */
            private LivestreamPriceInfoEntry priceInfo;

            public ItemEntry() {
            }
        }

        /** The metric block. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class MetricEntry {

            /** Number of clicks on the item during the session. */
            private Long itemClicks;

            /** Number of "Add To Cart" clicks on the item. */
            private Long atc;

            /** Number of the item sold during the session. */
            private Long soldItems;

            public MetricEntry() {
            }
        }
    }
}