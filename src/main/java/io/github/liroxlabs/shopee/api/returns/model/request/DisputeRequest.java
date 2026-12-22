package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.returns.dispute}
 * ({@code POST /api/v2/returns/dispute}).
 */
@Builder(builderClassName = "Builder")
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

    private DisputeRequest(
            String returnSn,
            String email,
            Integer disputeReasonId,
            List<DisputeImageModuleEntry> imageList,
            String disputeTextReason) {
        this.returnSn = returnSn;
        this.email = email;
        this.disputeReasonId = disputeReasonId;
        this.imageList = imageList;
        this.disputeTextReason = disputeTextReason;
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