package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_booking_shipping_document_data_info}
 * ({@code POST /api/v2/logistics/get_booking_shipping_document_data_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingDocumentDataInfoRequest {

    /** Shopee's unique identifier for the booking. */
    private String bookingSn;

    /** The recipient address fields to render as images. */
    private List<RecipientAddressInfoEntry> recipientAddressInfo;

    private GetBookingShippingDocumentDataInfoRequest(Builder b) {
        this.bookingSn = b.bookingSn;
        this.recipientAddressInfo = b.recipientAddressInfo;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String bookingSn;
        private List<RecipientAddressInfoEntry> recipientAddressInfo;

        public Builder bookingSn(String bookingSn) {
            this.bookingSn = bookingSn;
            return this;
        }

        public Builder recipientAddressInfo(
                List<RecipientAddressInfoEntry> recipientAddressInfo) {
            this.recipientAddressInfo = recipientAddressInfo;
            return this;
        }

        public GetBookingShippingDocumentDataInfoRequest build() {
            GetBookingShippingDocumentDataInfoRequest request =
                    new GetBookingShippingDocumentDataInfoRequest(this);
            request.validate();
            return request;
        }
    }
}