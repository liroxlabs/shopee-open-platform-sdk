package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.split_order} (the {@code response} object).
 * The packages the order was split into.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SplitOrderResult {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /** The packages under this order after the split. */
    private List<SplitPackage> packageList;

    /** One package created by the split. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SplitPackage {

        /** Shopee's unique identifier for the package under the order. */
        private String packageNumber;

        /** The items under this package. */
        private List<SplitItem> itemList;
    }

    /** One item entry of a split package. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SplitItem {

        /** Shopee's unique identifier for the item. */
        private Long itemId;

        /** Shopee's unique identifier for the model. */
        private Long modelId;

        /** The identity of the order item. */
        private Integer orderItemId;

        /** The identity of the product promotion. */
        private Integer promotionGroupId;

        /** The number of identical items put in the package. */
        private Integer modelQuantity;
    }
}