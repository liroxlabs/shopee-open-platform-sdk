package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.livestream.post_comment}: posts a comment to a
 * livestream session.
 */
@Builder(builderClassName = "Builder")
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

    private PostCommentRequest(Long sessionId, String content) {
        this.sessionId = sessionId;
        this.content = content;
        validate();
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
}