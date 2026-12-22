package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.get_global_item_list}: the global
 * items updated within the requested time range.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalItemListResult {

    /** Global item entries with their update time. */
    private List<ItemUpdateEntry> globalItemList;

    /** Total global item count. */
    private Integer totalCount;

    /** Whether there is a next page. */
    private Boolean hasNextPage;

    /** Offset token for the next request. */
    private String offset;

    /** One global item with its update time. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemUpdateEntry {

        /** Id of global item. */
        private Long globalItemId;

        /** Last update time (seconds). */
        private Long updateTime;

        public ItemUpdateEntry() {
        }
    }
}