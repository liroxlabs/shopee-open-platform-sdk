package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.livestream.start_session}: starts a livestream
 * session on the given stream domain.
 */
@Builder(builderClassName = "Builder")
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

    private StartSessionRequest(Long sessionId, Long domainId, Boolean aiStream) {
        this.sessionId = sessionId;
        this.domainId = domainId;
        this.aiStream = aiStream;
        validate();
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
}