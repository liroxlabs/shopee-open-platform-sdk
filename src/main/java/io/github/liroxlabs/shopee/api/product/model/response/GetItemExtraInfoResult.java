package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_item_extra_info}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemExtraInfoResult {

    private List<ItemExtraEntry> itemList;

    /** Extra info of one item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemExtraEntry {

        private Long itemId;

        /** Sales volume of the item. */
        private Integer sale;

        /** Page view of the item. */
        private Integer views;

        /** Collection number of the item. */
        private Integer likes;

        /** Rating star score of the item. */
        private Double ratingStar;

        /** Number of comments of the item. */
        private Integer commentCount;
    }
}