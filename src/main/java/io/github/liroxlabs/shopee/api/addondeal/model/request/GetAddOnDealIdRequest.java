package io.github.liroxlabs.shopee.api.addondeal.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.add_on_deal.get_add_on_deal},
 * {@code get_add_on_deal_main_item} and {@code get_add_on_deal_sub_item}
 * (all {@code GET /api/v2/add_on_deal/...}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAddOnDealIdRequest {

    private Long addOnDealId;

    private GetAddOnDealIdRequest(Long addOnDealId) {
        this.addOnDealId = addOnDealId;
        validate();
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
}