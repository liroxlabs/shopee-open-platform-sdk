package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code fbs_sellable_stock}
 * (mechanism code {@code 36}, Fulfillment by Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/36">push-mechanism/36</a>.
 * Reports sellable stock changes in FBS warehouses. The doc sample is
 * truncated in the source documentation; fields follow the Push Parameters
 * table (test fixtures are synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FbsSellableStockPushData {

    /** Changed stock entries (batched). */
    private List<SellableStock> list;

    /** One changed stock entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SellableStock {

        public SellableStock() {
        }

        /** MT SKU id. */
        private String mtSkuId;

        /** Warehouse id. */
        private String whsId;

        /** Shop id. */
        private Long shopId;

        /** Warehouse region, e.g. "BR". */
        private String whsRegion;

        /** Current sellable quantity in the warehouse. */
        private Long whsSellableQty;

        /** Change time in epoch seconds. */
        private Long updateTime;
    }
}