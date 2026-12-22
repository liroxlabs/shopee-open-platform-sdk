package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.video.post_video}: posts uploaded videos (drafts)
 * to Shopee Video.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PostVideoRequest {

    /** Maximum videos per call. */
    public static final int MAX_ENTRIES = 5;

    /**
     * The video_upload_ids to post (from v2.media.get_video_upload_result,
     * up to 5). Required.
     */
    private List<String> videoUploadIdList;

    private PostVideoRequest(List<String> videoUploadIdList) {
        this.videoUploadIdList = videoUploadIdList;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("video_upload_id_list", videoUploadIdList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadIdList == null || videoUploadIdList.isEmpty()) {
            throw new IllegalArgumentException("videoUploadIdList must contain at least one id");
        }
        if (videoUploadIdList.size() > MAX_ENTRIES) {
            throw new IllegalArgumentException("videoUploadIdList supports at most "
                    + MAX_ENTRIES + " entries: " + videoUploadIdList.size());
        }
        for (String id : videoUploadIdList) {
            if (id == null || id.isEmpty()) {
                throw new IllegalArgumentException(
                        "videoUploadIdList must not contain empty ids");
            }
        }
    }
}