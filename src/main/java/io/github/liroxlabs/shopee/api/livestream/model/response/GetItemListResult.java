package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.livestream.get_item_list}: the items of the
 * shopping bag of a session (paged).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemListResult {

    /** Whether more items exist beyond this page. */
    private Boolean more;

    /** The offset for the next page when {@link #more} is true. */
    private Long nextOffset;

    /** The items of the current page. */
    private List<BagItemEntry> list;

    /** An item of the shopping bag, including its position in the bag. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BagItemEntry {

        /** The order of the item in the shopping bag (starts from 1). */
        private Long itemNo;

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

        /** The affiliate information of the item. */
        private LivestreamAffiliateInfoEntry affiliateInfo;

        public BagItemEntry() {
        }
    }
}