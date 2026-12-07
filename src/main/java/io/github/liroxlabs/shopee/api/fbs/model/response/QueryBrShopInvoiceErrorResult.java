package io.github.liroxlabs.shopee.api.fbs.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.fbs.query_br_shop_invoice_error}: the failed FBS
 * invoice requests of the shop (BR).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryBrShopInvoiceErrorResult {

    /** The total amount of matching data. */
    private Long total;

    /** The failed invoice requests. */
    private List<InvoiceErrorEntry> list;

    public QueryBrShopInvoiceErrorResult() {
    }

    /** One failed invoice request. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class InvoiceErrorEntry {

        /** The shop id. */
        private Long shopId;

        /**
         * The business request type: 1-Inbound, 2-Return From Warehouse,
         * 3-Sales order invoice, 4-Move Transfer, 5-IA.
         */
        private Integer bizRequestType;

        /** The business FBS request order id. */
        private String bizRequestId;

        /** The invoice issuance failed reason. */
        private String failReason;

        /** The fail type: 1-sku tax info error, 2-seller tax info error. */
        private Integer failType;

        /**
         * The expiration time of the failed invoice; after it the request
         * order is cancelled.
         */
        private Long invoiceDeadlineTime;

        /** The shop SKUs of the failed invoice. */
        private List<ShopSkuEntry> shopSkuList;

        /** The invoice id. */
        private String invoiceId;

        /**
         * A reminder: if the issue is not solved, the shop or item will
         * be blocked.
         */
        private String reminderDesc;

        public InvoiceErrorEntry() {
        }
    }

    /** One shop SKU of a failed invoice. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopSkuEntry {

        /** The item id. */
        private Long shopItemId;

        /** The model id. */
        private Long shopModelId;

        /** The item name. */
        private String shopItemName;

        /** The model name. */
        private String shopModelName;

        /** The invoice issuance failed reason. */
        private String failReason;

        public ShopSkuEntry() {
        }
    }
}