package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.update_show_item}: shows a specific
 * item in a livestream session.
 */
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

    private UpdateShowItemRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.itemId = b.itemId;
        this.shopId = b.shopId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private Long itemId;
        private Long shopId;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder shopId(Long shopId) {
            this.shopId = shopId;
            return this;
        }

        public UpdateShowItemRequest build() {
            UpdateShowItemRequest request = new UpdateShowItemRequest(this);
            request.validate();
            return request;
        }
    }
}