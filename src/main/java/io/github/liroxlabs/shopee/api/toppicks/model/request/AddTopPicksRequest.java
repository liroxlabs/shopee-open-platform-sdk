package io.github.liroxlabs.shopee.api.toppicks.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.top_picks.add_top_picks}: creates a top picks
 * collection for the shop.
 */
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

    private AddTopPicksRequest(Builder b) {
        this.name = b.name;
        this.itemIdList = b.itemIdList;
        this.isActivated = b.isActivated;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String name;
        private List<Long> itemIdList;
        private Boolean isActivated;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public Builder isActivated(Boolean isActivated) {
            this.isActivated = isActivated;
            return this;
        }

        public AddTopPicksRequest build() {
            AddTopPicksRequest request = new AddTopPicksRequest(this);
            request.validate();
            return request;
        }
    }
}