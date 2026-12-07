package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_shipping_document_data_info}
 * ({@code POST /api/v2/logistics/get_shipping_document_data_info}).
 *
 * <p>Query the recipient address as an image plus the raw shipping
 * document info (used for self-designed waybills).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingDocumentDataInfoRequest {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /**
     * Shopee's unique identifier for the package under an order. Do not
     * fill an empty string when there is no package number.
     */
    private String packageNumber;

    /** The recipient address fields to render as images. */
    private List<RecipientAddressInfoEntry> recipientAddressInfo;

    private GetShippingDocumentDataInfoRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.packageNumber = b.packageNumber;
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
        if (orderSn == null || orderSn.isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
        if (packageNumber == null) {
            throw new IllegalArgumentException("packageNumber is required");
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

        private String orderSn;
        private String packageNumber;
        private List<RecipientAddressInfoEntry> recipientAddressInfo;

        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public Builder packageNumber(String packageNumber) {
            this.packageNumber = packageNumber;
            return this;
        }

        public Builder recipientAddressInfo(
                List<RecipientAddressInfoEntry> recipientAddressInfo) {
            this.recipientAddressInfo = recipientAddressInfo;
            return this;
        }

        public GetShippingDocumentDataInfoRequest build() {
            GetShippingDocumentDataInfoRequest request = new GetShippingDocumentDataInfoRequest(this);
            request.validate();
            return request;
        }
    }
}