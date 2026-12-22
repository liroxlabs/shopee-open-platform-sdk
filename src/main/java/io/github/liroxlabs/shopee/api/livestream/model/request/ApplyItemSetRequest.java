package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.livestream.apply_item_set}: applies one or more
 * item sets to the shopping bag of a livestream session.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ApplyItemSetRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** List of item set ids to apply. Required. */
    private List<Long> itemSetIds;

    private ApplyItemSetRequest(Long sessionId, List<Long> itemSetIds) {
        this.sessionId = sessionId;
        this.itemSetIds = itemSetIds;
        validate();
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
}