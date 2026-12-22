package io.github.liroxlabs.shopee.api.toppicks.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.top_picks.add_top_picks}: creates a top picks
 * collection for the shop.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddTopPicksRequest {

    /** The title of the top picks collection. Required. */
    private String name;

    /** The item ids of the collection. Required. */
    private List<Long> itemIdList;

    /**
     * Whether the collection is activated. When true, other collections of
     * the shop are closed and this one is opened. Required.
     */
    private Boolean isActivated;

    private AddTopPicksRequest(String name, List<Long> itemIdList, Boolean isActivated) {
        this.name = name;
        this.itemIdList = itemIdList;
        this.isActivated = isActivated;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("name", name);
        m.put("item_id_list", itemIdList);
        m.put("is_activated", isActivated);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
        if (itemIdList == null || itemIdList.isEmpty()) {
            throw new IllegalArgumentException("itemIdList is required and must not be empty");
        }
        if (isActivated == null) {
            throw new IllegalArgumentException("isActivated is required");
        }
    }
}