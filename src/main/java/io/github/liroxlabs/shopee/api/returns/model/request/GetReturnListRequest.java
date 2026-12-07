package io.github.liroxlabs.shopee.api.returns.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.get_return_list}
 * ({@code GET /api/v2/returns/get_return_list}).
 */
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

    private GetReturnListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.createTimeFrom = b.createTimeFrom;
        this.createTimeTo = b.createTimeTo;
        this.updateTimeFrom = b.updateTimeFrom;
        this.updateTimeTo = b.updateTimeTo;
        this.status = b.status;
        this.negotiationStatus = b.negotiationStatus;
        this.sellerProofStatus = b.sellerProofStatus;
        this.sellerCompensationStatus = b.sellerCompensationStatus;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long pageNo;
        private Long pageSize;
        private Long createTimeFrom;
        private Long createTimeTo;
        private Long updateTimeFrom;
        private Long updateTimeTo;
        private String status;
        private String negotiationStatus;
        private String sellerProofStatus;
        private String sellerCompensationStatus;

        public Builder pageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder createTimeFrom(Long createTimeFrom) {
            this.createTimeFrom = createTimeFrom;
            return this;
        }

        public Builder createTimeTo(Long createTimeTo) {
            this.createTimeTo = createTimeTo;
            return this;
        }

        public Builder updateTimeFrom(Long updateTimeFrom) {
            this.updateTimeFrom = updateTimeFrom;
            return this;
        }

        public Builder updateTimeTo(Long updateTimeTo) {
            this.updateTimeTo = updateTimeTo;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Builder negotiationStatus(String negotiationStatus) {
            this.negotiationStatus = negotiationStatus;
            return this;
        }

        public Builder sellerProofStatus(String sellerProofStatus) {
            this.sellerProofStatus = sellerProofStatus;
            return this;
        }

        public Builder sellerCompensationStatus(String sellerCompensationStatus) {
            this.sellerCompensationStatus = sellerCompensationStatus;
            return this;
        }

        public GetReturnListRequest build() {
            GetReturnListRequest request = new GetReturnListRequest(this);
            request.validate();
            return request;
        }
    }
}