package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.unban_user_comment}: unbans a user so
 * they can post comments in a livestream session again.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnbanUserCommentRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The user id to unban. Required. */
    private Long unbanUserId;

    private UnbanUserCommentRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.unbanUserId = b.unbanUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        m.put("unban_user_id", unbanUserId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        if (unbanUserId == null) {
            throw new IllegalArgumentException("unbanUserId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private Long unbanUserId;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder unbanUserId(Long unbanUserId) {
            this.unbanUserId = unbanUserId;
            return this;
        }

        public UnbanUserCommentRequest build() {
            UnbanUserCommentRequest request = new UnbanUserCommentRequest(this);
            request.validate();
            return request;
        }
    }
}