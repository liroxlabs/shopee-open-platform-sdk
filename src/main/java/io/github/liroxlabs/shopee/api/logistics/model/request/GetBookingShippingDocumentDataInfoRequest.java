package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.get_booking_shipping_document_data_info}
 * ({@code POST /api/v2/logistics/get_booking_shipping_document_data_info}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingDocumentDataInfoRequest {

    /** Shopee's unique identifier for the booking. */
    private String bookingSn;

    /** The recipient address fields to render as images. */
    private List<RecipientAddressInfoEntry> recipientAddressInfo;

    private GetBookingShippingDocumentDataInfoRequest(
            String bookingSn,
            List<RecipientAddressInfoEntry> recipientAddressInfo) {
        this.bookingSn = bookingSn;
        this.recipientAddressInfo = recipientAddressInfo;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (bookingSn == null || bookingSn.isEmpty()) {
            throw new IllegalArgumentException("bookingSn is required");
        }
        if (recipientAddressInfo == null || recipientAddressInfo.isEmpty()) {
            throw new IllegalArgumentException("recipientAddressInfo is required");
        }
        for (RecipientAddressInfoEntry e : recipientAddressInfo) {
            if (e == null) {
                throw new IllegalArgumentException("recipientAddressInfo[] entry is required");
            }
            e.validate();
        }
    }
}