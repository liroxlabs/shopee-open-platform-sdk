package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.get_shipping_document_data_info}
 * ({@code POST /api/v2/logistics/get_shipping_document_data_info}).
 *
 * <p>Query the recipient address as an image plus the raw shipping
 * document info (used for self-designed waybills).
 */
@Builder(builderClassName = "Builder")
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

    private GetShippingDocumentDataInfoRequest(
            String orderSn,
            String packageNumber,
            List<RecipientAddressInfoEntry> recipientAddressInfo) {
        this.orderSn = orderSn;
        this.packageNumber = packageNumber;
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
}