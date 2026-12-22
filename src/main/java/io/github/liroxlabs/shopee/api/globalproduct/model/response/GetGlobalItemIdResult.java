package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.get_global_item_id}: the mapping
 * between shop item ids and global item ids.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalItemIdResult {

    /** Item id to global item id mapping. */
    private List<ItemIdMapEntry> itemIdMap;

    /** One item id mapping. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemIdMapEntry {

        /** Id of shop item. */
        private Long itemId;

        /** Id of global item. */
        private Long globalItemId;

        public ItemIdMapEntry() {
        }
    }
}