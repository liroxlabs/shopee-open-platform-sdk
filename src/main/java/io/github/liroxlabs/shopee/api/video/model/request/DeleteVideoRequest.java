package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.delete_video}: deletes uploaded videos.
 *
 * <p>Pass <b>exactly one</b> of the two lists: {@code videoUploadIdList}
 * for videos in draft status, {@code postIdList} for videos already posted
 * to Shopee Video.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteVideoRequest {

    /** The video_upload_ids to delete (draft status). */
    private List<String> videoUploadIdList;

    /** The post_ids to delete (posted videos). */
    private List<String> postIdList;

    private DeleteVideoRequest(Builder b) {
        this.videoUploadIdList = b.videoUploadIdList;
        this.postIdList = b.postIdList;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<String> videoUploadIdList;
        private List<String> postIdList;

        public Builder videoUploadIdList(List<String> videoUploadIdList) {
            this.videoUploadIdList = videoUploadIdList;
            return this;
        }

        public Builder postIdList(List<String> postIdList) {
            this.postIdList = postIdList;
            return this;
        }

        public DeleteVideoRequest build() {
            DeleteVideoRequest request = new DeleteVideoRequest(this);
            request.validate();
            return request;
        }
    }
}