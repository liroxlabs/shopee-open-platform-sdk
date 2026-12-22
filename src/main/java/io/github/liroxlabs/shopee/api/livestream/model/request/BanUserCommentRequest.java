package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.livestream.ban_user_comment}: bans a user from
 * posting comments in a livestream session.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BanUserCommentRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The user id that will be banned from posting comments. Required. */
    private Long banUserId;

    private BanUserCommentRequest(Long sessionId, Long banUserId) {
        this.sessionId = sessionId;
        this.banUserId = banUserId;
        validate();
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
}