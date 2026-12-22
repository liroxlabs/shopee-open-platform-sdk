package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.returns.get_return_list}
 * ({@code GET /api/v2/returns/get_return_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetReturnListRequest {

    /**
     * Starting entry of the page. Default 0.
     */
    private Long pageNo;

    /** Page size. */
    private Long pageSize;

    /** Lower bound of the return create-time range (timestamp). */
    private Long createTimeFrom;

    /** Upper bound of the return create-time range (timestamp). */
    private Long createTimeTo;

    /** Lower bound of the last-update time range (timestamp). */
    private Long updateTimeFrom;

    /** Upper bound of the last-update time range (timestamp). */
    private Long updateTimeTo;

    /** Return status filter (Data Definition - ReturnStatus). */
    private String status;

    /** Counter status filter (Data Definition - NegotiationStatus). */
    private String negotiationStatus;

    /** Proof status filter (Data Definition - SellerProofStatus). */
    private String sellerProofStatus;

    /**
     * Compensation status filter (Data Definition -
     * SellerCompensationStatus).
     */
    private String sellerCompensationStatus;

    private GetReturnListRequest(
            Long pageNo,
            Long pageSize,
            Long createTimeFrom,
            Long createTimeTo,
            Long updateTimeFrom,
            Long updateTimeTo,
            String status,
            String negotiationStatus,
            String sellerProofStatus,
            String sellerCompensationStatus) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.createTimeFrom = createTimeFrom;
        this.createTimeTo = createTimeTo;
        this.updateTimeFrom = updateTimeFrom;
        this.updateTimeTo = updateTimeTo;
        this.status = status;
        this.negotiationStatus = negotiationStatus;
        this.sellerProofStatus = sellerProofStatus;
        this.sellerCompensationStatus = sellerCompensationStatus;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (pageNo != null) {
            m.put("page_no", String.valueOf(pageNo));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (createTimeFrom != null) {
            m.put("create_time_from", String.valueOf(createTimeFrom));
        }
        if (createTimeTo != null) {
            m.put("create_time_to", String.valueOf(createTimeTo));
        }
        if (updateTimeFrom != null) {
            m.put("update_time_from", String.valueOf(updateTimeFrom));
        }
        if (updateTimeTo != null) {
            m.put("update_time_to", String.valueOf(updateTimeTo));
        }
        if (status != null) {
            m.put("status", status);
        }
        if (negotiationStatus != null) {
            m.put("negotiation_status", negotiationStatus);
        }
        if (sellerProofStatus != null) {
            m.put("seller_proof_status", sellerProofStatus);
        }
        if (sellerCompensationStatus != null) {
            m.put("seller_compensation_status", sellerCompensationStatus);
        }
        return m;
    }

    /**
     * @throws IllegalArgumentException when a required filter is missing
     */
    public void validate() {
        if (pageNo == null) {
            throw new IllegalArgumentException("pageNo is required");
        }
        if (pageSize == null) {
            throw new IllegalArgumentException("pageSize is required");
        }
        if (createTimeFrom == null) {
            throw new IllegalArgumentException("createTimeFrom is required");
        }
        if (createTimeTo == null) {
            throw new IllegalArgumentException("createTimeTo is required");
        }
        if (updateTimeFrom == null) {
            throw new IllegalArgumentException("updateTimeFrom is required");
        }
        if (updateTimeTo == null) {
            throw new IllegalArgumentException("updateTimeTo is required");
        }
        if (status == null || status.isEmpty()) {
            throw new IllegalArgumentException("status is required");
        }
        if (negotiationStatus == null || negotiationStatus.isEmpty()) {
            throw new IllegalArgumentException("negotiationStatus is required");
        }
        if (sellerProofStatus == null || sellerProofStatus.isEmpty()) {
            throw new IllegalArgumentException("sellerProofStatus is required");
        }
        if (sellerCompensationStatus == null || sellerCompensationStatus.isEmpty()) {
            throw new IllegalArgumentException("sellerCompensationStatus is required");
        }
    }
}