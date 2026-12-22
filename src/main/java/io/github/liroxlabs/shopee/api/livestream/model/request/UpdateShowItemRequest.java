package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.livestream.update_show_item}: shows a specific
 * item in a livestream session.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateShowItemRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The item id to show. Required. */
    private Long itemId;

    /** The shop id of the item. Required. */
    private Long shopId;

    private UpdateShowItemRequest(Long sessionId, Long itemId, Long shopId) {
        this.sessionId = sessionId;
        this.itemId = itemId;
        this.shopId = shopId;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        m.put("item_id", itemId);
        m.put("shop_id", shopId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (shopId == null) {
            throw new IllegalArgumentException("shopId is required");
        }
    }
}