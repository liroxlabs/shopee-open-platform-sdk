package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.delete_item_list}: removes items from
 * the shopping bag of a livestream session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteItemListRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The list of items to delete. Required. */
    private List<LivestreamItemEntry> itemList;

    private DeleteItemListRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.itemList = b.itemList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        m.put("item_list", itemList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        LivestreamValidate.itemList("itemList", itemList);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private List<LivestreamItemEntry> itemList;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder itemList(List<LivestreamItemEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public DeleteItemListRequest build() {
            DeleteItemListRequest request = new DeleteItemListRequest(this);
            request.validate();
            return request;
        }
    }
}