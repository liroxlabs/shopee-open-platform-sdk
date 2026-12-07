package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.end_session}: ends a livestream session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EndSessionRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    private EndSessionRequest(Builder b) {
        this.sessionId = b.sessionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public EndSessionRequest build() {
            EndSessionRequest request = new EndSessionRequest(this);
            request.validate();
            return request;
        }
    }
}