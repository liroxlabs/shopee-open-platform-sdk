package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared product entry linked with a Shopee Video (responses of
 * {@code v2.video.get_video_detail} and {@code v2.video.get_video_list}).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class VideoItemEntry {

    /** Shopee's unique identifier for the shop of the item. */
    private Long shopId;

    /** Shopee's unique identifier for an item. */
    private Long itemId;

    /** The name of the item. */
    private String itemName;

    /** The name of the item displayed on the Shopee Video (max 255 characters). */
    private String customItemName;

    /** The cover image url of the item. */
    private String itemCoverImageUrl;

    /** The min price of the item. */
    private Double minPrice;

    /** The max price of the item. */
    private Double maxPrice;

    /** The stock of the item. */
    private Long stock;

}