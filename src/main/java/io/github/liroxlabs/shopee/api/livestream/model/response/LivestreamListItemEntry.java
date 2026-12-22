package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * An item of the livestream item lists (shared by
 * {@code v2.livestream.get_item_set_item_list},
 * {@code v2.livestream.get_like_item_list} and
 * {@code v2.livestream.get_recent_item_list}).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class LivestreamListItemEntry {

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

}