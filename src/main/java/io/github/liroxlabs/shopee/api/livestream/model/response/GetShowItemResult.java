package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.livestream.get_show_item}: the item currently
 * shown in a session.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShowItemResult {

    /** Whether there is a showing item. */
    private Boolean hasShowItem;

    /** The showing item (absent when {@link #hasShowItem} is false). */
    private ShowItemEntry item;

    /** The item currently shown (no affiliate info). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShowItemEntry {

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

        public ShowItemEntry() {
        }
    }
}