package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.video.get_video_detail_audience_distribution}: the
 * audience distribution (age, gender, location, identity, activity,
 * content, shopping) of one posted video.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailAudienceDistributionRequest {

    /** The unique identifier of the posted Shopee Video. Required. */
    private String postId;

    private GetVideoDetailAudienceDistributionRequest(String postId) {
        this.postId = postId;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("post_id", postId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (postId == null || postId.isEmpty()) {
            throw new IllegalArgumentException("postId is required");
        }
    }
}