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
 * Request of {@code v2.video.delete_video}: deletes uploaded videos.
 *
 * <p>Pass <b>exactly one</b> of the two lists: {@code videoUploadIdList}
 * for videos in draft status, {@code postIdList} for videos already posted
 * to Shopee Video.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteVideoRequest {

    /** The video_upload_ids to delete (draft status). */
    private List<String> videoUploadIdList;

    /** The post_ids to delete (posted videos). */
    private List<String> postIdList;

    private DeleteVideoRequest(List<String> videoUploadIdList, List<String> postIdList) {
        this.videoUploadIdList = videoUploadIdList;
        this.postIdList = postIdList;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        if (videoUploadIdList != null) {
            m.put("video_upload_id_list", videoUploadIdList);
        }
        if (postIdList != null) {
            m.put("post_id_list", postIdList);
        }
        return m;
    }

    /** @throws IllegalArgumentException when neither or both lists are set */
    public void validate() {
        boolean hasUploadIds = videoUploadIdList != null && !videoUploadIdList.isEmpty();
        boolean hasPostIds = postIdList != null && !postIdList.isEmpty();
        if (!hasUploadIds && !hasPostIds) {
            throw new IllegalArgumentException(
                    "pass videoUploadIdList or postIdList (one of them)");
        }
        if (hasUploadIds && hasPostIds) {
            throw new IllegalArgumentException(
                    "pass only one of videoUploadIdList and postIdList");
        }
    }
}