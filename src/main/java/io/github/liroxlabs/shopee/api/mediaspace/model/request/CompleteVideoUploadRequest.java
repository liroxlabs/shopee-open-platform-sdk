package io.github.liroxlabs.shopee.api.mediaspace.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.media_space.complete_video_upload}
 * ({@code POST /api/v2/media_space/complete_video_upload}).
 */
@Builder(builderClassName = "Builder")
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

    private CompleteVideoUploadRequest(
            String videoUploadId,
            List<Long> partSeqList,
            ReportDataEntry reportData) {
        this.videoUploadId = videoUploadId;
        this.partSeqList = partSeqList;
        this.reportData = reportData;
        validate();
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
}