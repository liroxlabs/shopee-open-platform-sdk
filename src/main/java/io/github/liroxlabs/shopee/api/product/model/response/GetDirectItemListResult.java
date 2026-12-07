package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_direct_item_list}: the direct-shop items
 * that each main-shop item is distributed to.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDirectItemListResult {

    private List<MainItemEntry> list;

    /** One main item with its direct-shop items. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MainItemEntry {

        /** Item id of the main shop. */
        private Long mainItemId;

        private List<DirectItemEntry> directItemList;

        /** One direct-shop item. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class DirectItemEntry {

            /** Id of the direct shop. */
            private Long directShopId;

            /** Item id of the direct shop. */
            private Long directItemId;
        }
    }
}