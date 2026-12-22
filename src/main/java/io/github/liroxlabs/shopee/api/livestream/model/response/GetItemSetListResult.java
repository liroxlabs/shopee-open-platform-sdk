package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.livestream.get_item_set_list}: the item sets of a
 * user (paged).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemSetListResult {

    /** Whether more item sets exist beyond this page. */
    private Boolean more;

    /** The offset for the next page when {@link #more} is true. */
    private Long nextOffset;

    /** The item sets of the current page. */
    private List<ItemSetEntry> list;

    /** One item set. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemSetEntry {

        /** The identifier of the item set. */
        private Long itemSetId;

        /** The name of the item set. */
        private String itemSetName;

        /** The number of items in this item set. */
        private Long itemCount;

        public ItemSetEntry() {
        }
    }
}