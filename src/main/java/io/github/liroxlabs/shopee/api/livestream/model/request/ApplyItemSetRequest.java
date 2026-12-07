package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.apply_item_set}: applies one or more
 * item sets to the shopping bag of a livestream session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ApplyItemSetRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** List of item set ids to apply. Required. */
    private List<Long> itemSetIds;

    private ApplyItemSetRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.itemSetIds = b.itemSetIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        m.put("item_set_ids", itemSetIds);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        if (itemSetIds == null || itemSetIds.isEmpty()) {
            throw new IllegalArgumentException(
                    "itemSetIds must contain at least one id");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private List<Long> itemSetIds;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder itemSetIds(List<Long> itemSetIds) {
            this.itemSetIds = itemSetIds;
            return this;
        }

        public ApplyItemSetRequest build() {
            ApplyItemSetRequest request = new ApplyItemSetRequest(this);
            request.validate();
            return request;
        }
    }
}