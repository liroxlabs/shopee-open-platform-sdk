package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.download_invoice_doc}
 * ({@code GET /api/v2/order/download_invoice_doc}).
 * PH and BR local sellers only: downloads the invoice document uploaded for
 * the order. The successful answer is the binary file itself, not the JSON
 * envelope - see {@code ShopeeOrderApi.downloadInvoiceDoc(...)}.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class DownloadInvoiceDocRequest {

    private final String orderSn;

    private DownloadInvoiceDocRequest(Builder b) {
        this.orderSn = b.orderSn;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Serializes non-null fields to snake_case query parameters. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("order_sn", orderSn);
        return m;
    }

    /** Validates the required fields. */
    public void validate() {
        if (orderSn == null || orderSn.trim().isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
    }

    public static final class Builder {

        private String orderSn;

        /** Required: Shopee's unique identifier for an order. */
        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public DownloadInvoiceDocRequest build() {
            DownloadInvoiceDocRequest request = new DownloadInvoiceDocRequest(this);
            request.validate();
            return request;
        }
    }
}