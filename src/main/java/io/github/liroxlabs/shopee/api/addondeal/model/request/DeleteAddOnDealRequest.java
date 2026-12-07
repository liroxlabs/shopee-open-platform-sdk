package io.github.liroxlabs.shopee.api.addondeal.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.add_on_deal.delete_add_on_deal}
 * ({@code POST /api/v2/add_on_deal/delete_add_on_deal}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteAddOnDealRequest {

    private Long addOnDealId;

    private DeleteAddOnDealRequest(Builder b) {
        this.addOnDealId = b.addOnDealId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("add_on_deal_id", addOnDealId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (addOnDealId == null || addOnDealId < 1L) {
            throw new IllegalArgumentException("addOnDealId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long addOnDealId;

        public Builder addOnDealId(Long addOnDealId) {
            this.addOnDealId = addOnDealId;
            return this;
        }

        public DeleteAddOnDealRequest build() {
            DeleteAddOnDealRequest request = new DeleteAddOnDealRequest(this);
            request.validate();
            return request;
        }
    }
}