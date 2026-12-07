package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.ban_user_comment}: bans a user from
 * posting comments in a livestream session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BanUserCommentRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The user id that will be banned from posting comments. Required. */
    private Long banUserId;

    private BanUserCommentRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.banUserId = b.banUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        m.put("ban_user_id", banUserId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        if (banUserId == null) {
            throw new IllegalArgumentException("banUserId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private Long banUserId;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder banUserId(Long banUserId) {
            this.banUserId = banUserId;
            return this;
        }

        public BanUserCommentRequest build() {
            BanUserCommentRequest request = new BanUserCommentRequest(this);
            request.validate();
            return request;
        }
    }
}