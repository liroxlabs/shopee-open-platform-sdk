package io.github.liroxlabs.shopee.api.toppicks.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.top_picks.delete_top_picks}: deletes a top picks
 * collection of the shop.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteTopPicksRequest {

    /** The collection id to delete. Required. */
    private Integer topPicksId;

    private DeleteTopPicksRequest(Integer topPicksId) {
        this.topPicksId = topPicksId;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("top_picks_id", topPicksId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (topPicksId == null) {
            throw new IllegalArgumentException("topPicksId is required");
        }
    }
}