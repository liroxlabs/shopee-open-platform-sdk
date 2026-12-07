package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.get_latest_comment_list}: the latest
 * comments of a livestream session (paged by offset).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetLatestCommentListRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** Starting entry of the page (default 0). */
    private Integer offset;

    private GetLatestCommentListRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.offset = b.offset;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("session_id", String.valueOf(sessionId));
        if (offset != null) {
            m.put("offset", String.valueOf(offset));
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        if (offset != null && offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0: " + offset);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private Integer offset;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder offset(Integer offset) {
            this.offset = offset;
            return this;
        }

        public GetLatestCommentListRequest build() {
            GetLatestCommentListRequest request = new GetLatestCommentListRequest(this);
            request.validate();
            return request;
        }
    }
}