package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.video.get_cover_list}: the cover image urls
 * (one per frame) of an uploaded video.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCoverListRequest {

    /**
     * The ID of the uploaded video (from
     * v2.media.get_video_upload_result). Required.
     */
    private String videoUploadId;

    private GetCoverListRequest(String videoUploadId) {
        this.videoUploadId = videoUploadId;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("video_upload_id", videoUploadId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadId == null || videoUploadId.isEmpty()) {
            throw new IllegalArgumentException("videoUploadId is required");
        }
    }
}