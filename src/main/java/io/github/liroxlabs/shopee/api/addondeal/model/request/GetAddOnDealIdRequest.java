package io.github.liroxlabs.shopee.api.addondeal.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.add_on_deal.get_add_on_deal},
 * {@code get_add_on_deal_main_item} and {@code get_add_on_deal_sub_item}
 * (all {@code GET /api/v2/add_on_deal/...}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAddOnDealIdRequest {

    private Long addOnDealId;

    private GetAddOnDealIdRequest(Builder b) {
        this.addOnDealId = b.addOnDealId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("add_on_deal_id", String.valueOf(addOnDealId));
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

        public GetAddOnDealIdRequest build() {
            GetAddOnDealIdRequest request = new GetAddOnDealIdRequest(this);
            request.validate();
            return request;
        }
    }
}