package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.post_comment}: posts a comment to a
 * livestream session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PostCommentRequest {

    /** Maximum comment length. */
    public static final int MAX_CONTENT_LENGTH = 150;

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The content of the comment (max 150 characters). Required. */
    private String content;

    private PostCommentRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.content = b.content;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        m.put("content", content);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        if (content == null || content.isEmpty()
                || content.length() > MAX_CONTENT_LENGTH) {
            throw new IllegalArgumentException("content is required (max "
                    + MAX_CONTENT_LENGTH + " characters): "
                    + (content == null ? null : content.length()));
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private String content;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder content(String content) {
            this.content = content;
            return this;
        }

        public PostCommentRequest build() {
            PostCommentRequest request = new PostCommentRequest(this);
            request.validate();
            return request;
        }
    }
}