package io.github.liroxlabs.shopee.api.returns.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.returns.get_return_dispute_reason}
 * ({@code GET /api/v2/returns/get_return_dispute_reason}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetReturnDisputeReasonResult {

    /** The dispute reasons and their associated evidence. */
    private List<DisputeReasonEntry> disputeReasonList;

    /** One dispute reason with its evidence requirements. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DisputeReasonEntry {

        /**
         * The dispute reason id (Data Definition - DisputeReason).
         * Note: the doc sample returns an int (e.g. 50) although the
         * parameter tree says string; the sample wins.
         */
        private Integer disputeReason;

        /** The importance of uploading the required proof. */
        private String disputeRequirement;

        /** The URLs of the sample evidence to upload. */
        private List<SampleEvidenceEntry> sampleEvidence;

        /** The associated evidence modules for this dispute reason. */
        private List<EvidenceModuleEntry> evidenceModuleList;

        /** One sample evidence. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class SampleEvidenceEntry {

            /** The type of the sample evidence (1: Image). */
            private Integer type;

            /** The link of the sample evidence. */
            private String url;

            /** The link of the sample evidence thumbnail. */
            private String thumbnail;
        }

        /** One evidence module. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class EvidenceModuleEntry {

            /** The index of the evidence module. */
            private Integer moduleIndex;

            /** The specific requirement of the evidence module. */
            private String requirement;

            /** Whether the evidence module is mandatory. */
            private Boolean isRequired;
        }
    }
}