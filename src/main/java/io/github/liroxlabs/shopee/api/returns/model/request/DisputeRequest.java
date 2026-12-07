package io.github.liroxlabs.shopee.api.returns.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.dispute}
 * ({@code POST /api/v2/returns/dispute}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DisputeRequest {

    /** The serial number of the return. */
    private String returnSn;

    /** The operator's email address. */
    private String email;

    /**
     * The dispute reason id (see
     * {@code v2.returns.get_return_dispute_reason}).
     */
    private Integer disputeReasonId;

    /**
     * Evidence modules to submit. Mandatory for all dispute reasons
     * except "Did not receive the returned item".
     */
    private List<DisputeImageModuleEntry> imageList;

    /** The content of the dispute reason. */
    private String disputeTextReason;

    private DisputeRequest(Builder b) {
        this.returnSn = b.returnSn;
        this.email = b.email;
        this.disputeReasonId = b.disputeReasonId;
        this.imageList = b.imageList;
        this.disputeTextReason = b.disputeTextReason;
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
        if (returnSn == null || returnSn.isEmpty()) {
            throw new IllegalArgumentException("returnSn is required");
        }
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("email is required");
        }
        if (disputeReasonId == null) {
            throw new IllegalArgumentException("disputeReasonId is required");
        }
        if (imageList == null || imageList.isEmpty()) {
            throw new IllegalArgumentException("imageList is required");
        }
        if (disputeTextReason == null || disputeTextReason.isEmpty()) {
            throw new IllegalArgumentException("disputeTextReason is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String returnSn;
        private String email;
        private Integer disputeReasonId;
        private List<DisputeImageModuleEntry> imageList;
        private String disputeTextReason;

        public Builder returnSn(String returnSn) {
            this.returnSn = returnSn;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder disputeReasonId(Integer disputeReasonId) {
            this.disputeReasonId = disputeReasonId;
            return this;
        }

        public Builder imageList(List<DisputeImageModuleEntry> imageList) {
            this.imageList = imageList;
            return this;
        }

        public Builder disputeTextReason(String disputeTextReason) {
            this.disputeTextReason = disputeTextReason;
            return this;
        }

        public DisputeRequest build() {
            DisputeRequest request = new DisputeRequest(this);
            request.validate();
            return request;
        }
    }

    /** One evidence module (from get_return_dispute_reason). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DisputeImageModuleEntry {

        /** The module_index of the evidence module. */
        private Integer moduleIndex;

        /** The requirement content of the evidence module. */
        private String requirement;

        /** The image URLs of the module (prefer convert_image output). */
        private List<String> imageUrl;

        public DisputeImageModuleEntry() {
        }

        public DisputeImageModuleEntry(Integer moduleIndex, String requirement,
                                       List<String> imageUrl) {
            this.moduleIndex = moduleIndex;
            this.requirement = requirement;
            this.imageUrl = imageUrl;
        }
    }
}