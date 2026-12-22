package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.livestream.unban_user_comment}: unbans a user so
 * they can post comments in a livestream session again.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnbanUserCommentRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The user id to unban. Required. */
    private Long unbanUserId;

    private UnbanUserCommentRequest(Long sessionId, Long unbanUserId) {
        this.sessionId = sessionId;
        this.unbanUserId = unbanUserId;
        validate();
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
}