package io.github.liroxlabs.shopee.api.toppicks.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.top_picks.delete_top_picks}: deletes a top picks
 * collection of the shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteTopPicksRequest {

    /** The collection id to delete. Required. */
    private Integer topPicksId;

    private DeleteTopPicksRequest(Builder b) {
        this.topPicksId = b.topPicksId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer topPicksId;

        public Builder topPicksId(Integer topPicksId) {
            this.topPicksId = topPicksId;
            return this;
        }

        public DeleteTopPicksRequest build() {
            DeleteTopPicksRequest request = new DeleteTopPicksRequest(this);
            request.validate();
            return request;
        }
    }
}