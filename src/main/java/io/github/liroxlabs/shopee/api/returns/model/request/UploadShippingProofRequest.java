package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.returns.upload_shipping_proof}
 * ({@code POST /api/v2/returns/upload_shipping_proof}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadShippingProofRequest {

    /** The serial number of the return. */
    private String returnSn;

    /** Unique ID of the non-integrated reverse logistics channel used by the seller. */
    private Long reverseLogisticsCarrierId;

    /** The non-integrated reverse logistics channel name used by the seller. */
    private String reverseLogisticsCarrierName;

    /**
     * The tracking number used in seller arrange (required when
     * is_tracking_number_required in get_shipping_carrier).
     */
    private String trackingNumber;

    /**
     * The shipping proof images (max 3; required when
     * is_shipping_image_file_mandatory in get_shipping_carrier).
     */
    private List<ImageIdEntry> imageIdList;

    /** Optional remarks. */
    private String remarks;

    private UploadShippingProofRequest(
            String returnSn,
            Long reverseLogisticsCarrierId,
            String reverseLogisticsCarrierName,
            String trackingNumber,
            List<ImageIdEntry> imageIdList,
            String remarks) {
        this.returnSn = returnSn;
        this.reverseLogisticsCarrierId = reverseLogisticsCarrierId;
        this.reverseLogisticsCarrierName = reverseLogisticsCarrierName;
        this.trackingNumber = trackingNumber;
        this.imageIdList = imageIdList;
        this.remarks = remarks;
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
        if (returnSn == null || returnSn.isEmpty()) {
            throw new IllegalArgumentException("returnSn is required");
        }
        if (reverseLogisticsCarrierId == null) {
            throw new IllegalArgumentException("reverseLogisticsCarrierId is required");
        }
        if (reverseLogisticsCarrierName == null || reverseLogisticsCarrierName.isEmpty()) {
            throw new IllegalArgumentException("reverseLogisticsCarrierName is required");
        }
        if (trackingNumber == null) {
            throw new IllegalArgumentException("trackingNumber is required");
        }
        if (imageIdList == null) {
            throw new IllegalArgumentException("imageIdList is required");
        }
        if (imageIdList.size() > 3) {
            throw new IllegalArgumentException("imageIdList supports at most 3 entries");
        }
        if (remarks == null) {
            throw new IllegalArgumentException("remarks is required");
        }
    }

    /** One shipping proof image id. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ImageIdEntry {

        /** The unique image id. */
        private String imageId;

        public ImageIdEntry() {
        }

        public ImageIdEntry(String imageId) {
            this.imageId = imageId;
        }
    }
}