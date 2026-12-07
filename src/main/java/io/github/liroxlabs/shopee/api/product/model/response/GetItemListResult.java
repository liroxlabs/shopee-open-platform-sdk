package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_item_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemListResult {

    private List<ItemEntry> item;

    /** Total number of items matching the filter. */
    private Long totalCount;

    /** Whether more pages follow. */
    private Boolean hasNextPage;

    /** Use as the next request {@code offset} when {@code hasNextPage}. */
    private Long nextOffset;

    /** One item entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        private Long itemId;

        private ItemStatus itemStatus;

        /** Unix seconds. */
        private Long updateTime;

        private ItemTag tag;

        /** Item tag flags. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ItemTag {
            private Boolean kit;
        }
    }
}