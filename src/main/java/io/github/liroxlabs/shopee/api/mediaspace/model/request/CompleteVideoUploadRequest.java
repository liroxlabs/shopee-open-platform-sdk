package io.github.liroxlabs.shopee.api.mediaspace.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.media_space.complete_video_upload}
 * ({@code POST /api/v2/media_space/complete_video_upload}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CompleteVideoUploadRequest {

    /** The upload session id from {@code init_video_upload}. */
    private String videoUploadId;

    /** All uploaded part sequence numbers. */
    private List<Long> partSeqList;

    /** Upload performance report. */
    private ReportDataEntry reportData;

    private CompleteVideoUploadRequest(Builder b) {
        this.videoUploadId = b.videoUploadId;
        this.partSeqList = b.partSeqList;
        this.reportData = b.reportData;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("video_upload_id", videoUploadId);
        m.put("part_seq_list", partSeqList);
        if (reportData != null) {
            m.put("report_data", reportData.toPayload());
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadId == null || videoUploadId.trim().isEmpty()) {
            throw new IllegalArgumentException("videoUploadId is required");
        }
        if (partSeqList == null || partSeqList.isEmpty()) {
            throw new IllegalArgumentException("partSeqList is required");
        }
        for (Long seq : partSeqList) {
            if (seq == null || seq < 0L) {
                throw new IllegalArgumentException(
                        "partSeqList entries must be sequences >= 0");
            }
        }
        if (reportData != null) {
            reportData.validate();
        }
    }

    /** The upload performance report. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ReportDataEntry {

        /**
         * Time used for uploading the video via {@code upload_video_part},
         * in milliseconds.
         */
        private Long uploadCost;

        public Map<String, Object> toPayload() {
            Map<String, Object> m = new HashMap<String, Object>();
            if (uploadCost != null) {
                m.put("upload_cost", uploadCost);
            }
            return m;
        }

        /** @throws IllegalArgumentException when required fields are missing */
        public void validate() {
            if (uploadCost == null || uploadCost < 0L) {
                throw new IllegalArgumentException(
                        "reportData.uploadCost is required (milliseconds >= 0)");
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String videoUploadId;
        private List<Long> partSeqList;
        private ReportDataEntry reportData;

        public Builder videoUploadId(String videoUploadId) {
            this.videoUploadId = videoUploadId;
            return this;
        }

        public Builder partSeqList(List<Long> partSeqList) {
            this.partSeqList = partSeqList;
            return this;
        }

        public Builder reportData(ReportDataEntry reportData) {
            this.reportData = reportData;
            return this;
        }

        public CompleteVideoUploadRequest build() {
            CompleteVideoUploadRequest request = new CompleteVideoUploadRequest(this);
            request.validate();
            return request;
        }
    }
}