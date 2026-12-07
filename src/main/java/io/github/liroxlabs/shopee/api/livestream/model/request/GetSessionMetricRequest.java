package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.get_session_metric}: the aggregated
 * metrics of a livestream session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSessionMetricRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    private GetSessionMetricRequest(Builder b) {
        this.sessionId = b.sessionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("session_id", String.valueOf(sessionId));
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

        public GetSessionMetricRequest build() {
            GetSessionMetricRequest request = new GetSessionMetricRequest(this);
            request.validate();
            return request;
        }
    }
}