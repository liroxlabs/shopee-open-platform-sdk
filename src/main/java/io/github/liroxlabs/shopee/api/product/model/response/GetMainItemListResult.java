package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_main_item_list}: the main-shop item that
 * each direct-shop item is derived from.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMainItemListResult {

    private List<MappingEntry> list;

    /** One mapping entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MappingEntry {

        /** Item id of the direct shop. */
        private Long directItemId;

        /** Id of the main shop. */
        private Long mainShopId;

        /** Item id of the main shop. */
        private Long mainItemId;
    }
}