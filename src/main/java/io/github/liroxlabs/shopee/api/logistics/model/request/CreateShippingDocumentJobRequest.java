package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.create_shipping_document_job}
 * ({@code POST /api/v2/logistics/create_shipping_document_job}).
 *
 * <p>Exactly one of {@code unpackagedSkuRequests}, {@code packageList}
 * or {@code bookingSn} may be populated (max 600 labels total).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateShippingDocumentJobRequest {

    private static final long MAX_TOTAL = 600;

    /** The shipping document type, e.g. NORMAL_AIR_WAYBILL. */
    private String shippingDocumentType;

    /** Unpackaged SKUs to generate labels for (mutually exclusive). */
    private List<UnpackagedSkuRequestEntry> unpackagedSkuRequests;

    /** Package numbers to generate labels for (mutually exclusive). */
    private List<String> packageList;

    /** Booking SNs to generate labels for (mutually exclusive). */
    private List<String> bookingSn;

    private CreateShippingDocumentJobRequest(
            String shippingDocumentType,
            List<UnpackagedSkuRequestEntry> unpackagedSkuRequests,
            List<String> packageList,
            List<String> bookingSn) {
        this.shippingDocumentType = shippingDocumentType;
        this.unpackagedSkuRequests = unpackagedSkuRequests;
        this.packageList = packageList;
        this.bookingSn = bookingSn;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the document type is missing
     *         or the exclusive list constraint is violated
     */
    public void validate() {
        if (shippingDocumentType == null || shippingDocumentType.isEmpty()) {
            throw new IllegalArgumentException("shippingDocumentType is required");
        }
        int provided = 0;
        if (unpackagedSkuRequests != null && !unpackagedSkuRequests.isEmpty()) {
            provided++;
            long total = 0;
            for (UnpackagedSkuRequestEntry e : unpackagedSkuRequests) {
                if (e == null || e.getUnpackagedSkuId() == null || e.getUnpackagedSkuId().isEmpty()
                        || e.getQuantity() == null || e.getQuantity() < 1) {
                    throw new IllegalArgumentException(
                            "unpackagedSkuRequests[].unpackagedSkuId/quantity are required");
                }
                total += e.getQuantity();
            }
            if (total > MAX_TOTAL) {
                throw new IllegalArgumentException("total label quantity must not exceed 600");
            }
        }
        if (packageList != null && !packageList.isEmpty()) {
            provided++;
            if (packageList.size() > MAX_TOTAL) {
                throw new IllegalArgumentException("packageList must not exceed 600 entries");
            }
        }
        if (bookingSn != null && !bookingSn.isEmpty()) {
            provided++;
            if (bookingSn.size() > MAX_TOTAL) {
                throw new IllegalArgumentException("bookingSn must not exceed 600 entries");
            }
        }
        if (provided != 1) {
            throw new IllegalArgumentException(
                    "exactly one of unpackagedSkuRequests/packageList/bookingSn must be provided");
        }
    }
}