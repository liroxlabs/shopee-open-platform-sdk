package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_mart_item_mapping_by_id} and
 * {@code v2.product.get_mart_item_by_outlet_item_id}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMartItemMappingResult {

    private List<MartItemMappingEntry> itemMappingList;

    /** Mapping record between a Mart item and its outlet items. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MartItemMappingEntry {

        private Long martItemId;

        private Long outletItemId;

        private List<MartModelMappingEntry> modelMapping;
    }

    /** Mapping between a Mart model and an outlet model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MartModelMappingEntry {
        private Long martModelId;
        private Long outletModelId;
    }
}