package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.delete_show_item}: deletes the item
 * currently shown in a livestream session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteShowItemRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    private DeleteShowItemRequest(Builder b) {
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

        public DeleteShowItemRequest build() {
            DeleteShowItemRequest request = new DeleteShowItemRequest(this);
            request.validate();
            return request;
        }
    }
}