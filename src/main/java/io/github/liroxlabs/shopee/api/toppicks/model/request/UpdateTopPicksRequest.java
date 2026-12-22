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
 * Request of {@code v2.top_picks.update_top_picks}: updates a top picks
 * collection of the shop.
 *
 * <p>Only {@code topPicksId} is required; the provided fields are updated.
 * Passing {@code itemIdList} covers the old item list.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateTopPicksRequest {

    /** The collection id to update. Required. */
    private Integer topPicksId;

    /** The new collection name (optional). */
    private String name;

    /** The new item id list, covering the old one (optional). */
    private List<Integer> itemIdList;

    /**
     * The new activation state (optional). When true, other collections of
     * the shop are closed and this one is opened.
     */
    private Boolean isActivated;

    private UpdateTopPicksRequest(
            Integer topPicksId,
            String name,
            List<Integer> itemIdList,
            Boolean isActivated) {
        this.topPicksId = topPicksId;
        this.name = name;
        this.itemIdList = itemIdList;
        this.isActivated = isActivated;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("top_picks_id", topPicksId);
        if (name != null) {
            m.put("name", name);
        }
        if (itemIdList != null) {
            m.put("item_id_list", itemIdList);
        }
        if (isActivated != null) {
            m.put("is_activated", isActivated);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (topPicksId == null) {
            throw new IllegalArgumentException("topPicksId is required");
        }
        if (name != null && name.isEmpty()) {
            throw new IllegalArgumentException("name must not be empty when provided");
        }
        if (itemIdList != null && itemIdList.isEmpty()) {
            throw new IllegalArgumentException("itemIdList must not be empty when provided");
        }
    }
}