package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.order.download_invoice_doc}
 * ({@code GET /api/v2/order/download_invoice_doc}).
 * PH and BR local sellers only: downloads the invoice document uploaded for
 * the order. The successful answer is the binary file itself, not the JSON
 * envelope - see {@code ShopeeOrderApi.downloadInvoiceDoc(...)}.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class DownloadInvoiceDocRequest {

    private final String orderSn;

    private DownloadInvoiceDocRequest(final String orderSn) {
        this.orderSn = orderSn;
        validate();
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
}