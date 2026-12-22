package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.sellerchat.get_video_upload_result}
 * ({@code GET /api/v2/sellerchat/get_video_upload_result}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoUploadResultRequest {

    /** The vid returned by {@code v2.sellerchat.upload_video}. */
    private String vid;

    private GetVideoUploadResultRequest(String vid) {
        this.vid = vid;
        validate();
    }

    /** Query parameters. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (vid != null) {
            m.put("vid", vid);
        }
        return m;
    }

    /**
     * @throws IllegalArgumentException when the vid is missing
     */
    public void validate() {
        if (vid == null || vid.isEmpty()) {
            throw new IllegalArgumentException("vid is required");
        }
    }
}