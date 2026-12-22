package io.github.liroxlabs.shopee.api.returns.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.returns.get_shipping_carrier}
 * ({@code GET /api/v2/returns/get_shipping_carrier}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingCarrierResult {

    /**
     * Whether uploading the shipping proof is mandatory for the seller
     * to confirm "Arrange Pickup".
     */
    private Boolean isShippingProofMandatory;

    /** Whether the seller already uploaded the shipping proof. */
    private Boolean hasUploadedSellerArrangeProof;

    /** The request parameters needed to upload the shipping proof. */
    private List<ShippingProofTemplateEntry> shippingProofTemplate;

    /** The reverse logistics carriers available to the seller. */
    private List<ReverseLogisticsCarrierEntry> reverseLogisticsCarrierList;

    /** One shipping-proof requirement template. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShippingProofTemplateEntry {

        /** Whether the tracking number is mandatory. */
        private Boolean isTrackingNumberRequired;

        /** Whether the shipping image file(s) are mandatory. */
        private Boolean isShippingImageFileMandatory;
    }

    /** One available reverse logistics carrier. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ReverseLogisticsCarrierEntry {

        /** The id of the non-integrated reverse logistics channel. */
        private Long reverseLogisticsCarrierId;

        /** The carrier name. */
        private String reverseLogisticsCarrierName;
    }
}