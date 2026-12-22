package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.get_sip_discounts}
 * ({@code GET /api/v2/discount/get_sip_discounts}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSipDiscountsRequest {

    /** The region of the SIP affiliate shop to filter by. */
    private String region;

    private GetSipDiscountsRequest(String region) {
        this.region = region;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("region", region);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (region == null || region.trim().isEmpty()) {
            throw new IllegalArgumentException("region is required");
        }
    }
}