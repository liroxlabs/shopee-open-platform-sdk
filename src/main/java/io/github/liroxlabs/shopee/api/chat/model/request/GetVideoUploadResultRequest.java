package io.github.liroxlabs.shopee.api.chat.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.get_video_upload_result}
 * ({@code GET /api/v2/sellerchat/get_video_upload_result}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoUploadResultRequest {

    /** The vid returned by {@code v2.sellerchat.upload_video}. */
    private String vid;

    private GetVideoUploadResultRequest(Builder b) {
        this.vid = b.vid;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String vid;

        public Builder vid(String vid) {
            this.vid = vid;
            return this;
        }

        public GetVideoUploadResultRequest build() {
            GetVideoUploadResultRequest request = new GetVideoUploadResultRequest(this);
            request.validate();
            return request;
        }
    }
}