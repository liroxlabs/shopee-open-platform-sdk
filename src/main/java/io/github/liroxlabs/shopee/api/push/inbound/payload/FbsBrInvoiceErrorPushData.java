package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code fbs_br_invoice_error_push}
 * (mechanism code {@code 33}, Fulfillment by Shopee Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/38">push-mechanism/38</a>.
 * Reports FBS (Brazil) invoice errors per business request. The doc sample is
 * truncated in the source documentation; fields mirror the
 * {@code v2.fbr.get_shop_invoice_error} API parameters (test fixtures are
 * synthetic).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FbsBrInvoiceErrorPushData {

    /** Shop id. */
    private Long shopId;

    /** Business request type. */
    private Integer bizRequestType;

    /** Business request id. */
    private String bizRequestId;

    /** Failure reason text. */
    private String failReason;

    /** Failure type. */
    private Integer failType;

    /** Invoice deadline in epoch seconds. */
    private Long invoiceDeadlineTime;

    /** Invoice id. */
    private String invoiceId;

    /** SKUs involved in the error. */
    private List<ShopSku> shopSkuList;

    /** One shop SKU entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopSku {

        public ShopSku() {
        }

        /** Shop item id. */
        private Long shopItemId;

        /** Shop model id. */
        private Long shopModelId;

        /** Shop item name. */
        private String shopItemName;

        /** Shop model name. */
        private String shopModelName;

        /** Shop SKU id. */
        private String shopSkuId;
    }
}