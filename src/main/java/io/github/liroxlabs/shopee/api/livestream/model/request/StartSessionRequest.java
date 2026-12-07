package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.start_session}: starts a livestream
 * session on the given stream domain.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class StartSessionRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The identifier of the stream domain. Required. */
    private Long domainId;

    /** Whether the stream is an AI stream. */
    private Boolean aiStream;

    private StartSessionRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.domainId = b.domainId;
        this.aiStream = b.aiStream;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        m.put("domain_id", domainId);
        if (aiStream != null) {
            m.put("ai_stream", aiStream);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        if (domainId == null) {
            throw new IllegalArgumentException("domainId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private Long domainId;
        private Boolean aiStream;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder domainId(Long domainId) {
            this.domainId = domainId;
            return this;
        }

        public Builder aiStream(Boolean aiStream) {
            this.aiStream = aiStream;
            return this;
        }

        public StartSessionRequest build() {
            StartSessionRequest request = new StartSessionRequest(this);
            request.validate();
            return request;
        }
    }
}