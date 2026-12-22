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
 * Request of {@code v2.livestream.update_item_list}: updates the order of
 * the items in the shopping bag of a livestream session.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateItemListRequest {

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** The list of items in the desired order. Required. */
    private List<LivestreamItemEntry> itemList;

    private UpdateItemListRequest(Long sessionId, List<LivestreamItemEntry> itemList) {
        this.sessionId = sessionId;
        this.itemList = itemList;
        validate();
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
}