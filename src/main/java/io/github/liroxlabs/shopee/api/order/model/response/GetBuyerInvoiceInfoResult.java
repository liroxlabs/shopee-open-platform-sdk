package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;

/**
 * Payload of {@code v2.order.get_buyer_invoice_info}.
 *
 * <p>This endpoint returns its payload at the <b>top level</b> of the
 * envelope (field {@code invoice_info_list}), and the payload <i>is</i> the
 * list itself - so this class directly extends
 * {@link ArrayList java.util.ArrayList} of {@link BuyerInvoiceInfo}
 * (one entry per requested order). The facade applies the corresponding
 * {@code dataField} automatically.
 */
@ToString
@EqualsAndHashCode
public class GetBuyerInvoiceInfoResult extends ArrayList<GetBuyerInvoiceInfoResult.BuyerInvoiceInfo> {

    public GetBuyerInvoiceInfoResult() {
        super();
    }

    // ------------------------------------------------------------------
    // entry types
    // ------------------------------------------------------------------

    /** The invoice info submitted by the buyer for one order. */
    @lombok.Getter
    @lombok.Setter
    @ToString
    @EqualsAndHashCode
    public static class BuyerInvoiceInfo {

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** The invoice type, e.g. "personal". */
        private String invoiceType;

        /** The invoice detail submitted by the buyer. */
        private InvoiceDetail invoiceDetail;

        /**
         * Whether the buyer requested the invoice
         * (Boolean on purpose: wire field {@code is_requested}).
         */
        private Boolean isRequested;

        /** Order-level error reported by the API (empty when ok). */
        private String error;
    }

    /** The invoice detail submitted by the buyer. */
    @lombok.Getter
    @lombok.Setter
    @ToString
    @EqualsAndHashCode
    public static class InvoiceDetail {

        /** The invoice receiver name. */
        private String name;

        /** The invoice receiver email. */
        private String email;

        /** The full invoice address. */
        private String address;

        /** The invoice receiver phone number. */
        private String phoneNumber;

        /** The tax id of the invoice receiver. */
        private String taxId;

        /** The breakdown of the invoice address. */
        private AddressBreakdown addressBreakdown;
    }

    /** The address breakdown of the invoice detail. */
    @lombok.Getter
    @lombok.Setter
    @ToString
    @EqualsAndHashCode
    public static class AddressBreakdown {

        /** The country/region of the address. */
        private String region;

        /** The state/province of the address. */
        private String state;

        /** The city of the address. */
        private String city;

        /** The district of the address. */
        private String district;

        /** The town of the address. */
        private String town;

        /** The postal code of the address. */
        private String postcode;

        /** The street-level address. */
        private String detailedAddress;

        /** Additional address info. */
        private String additionalInfo;

        /** The full address. */
        private String fullAddress;
    }
}