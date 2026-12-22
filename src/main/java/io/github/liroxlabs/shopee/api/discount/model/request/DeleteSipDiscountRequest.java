package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.delete_sip_discount}
 * ({@code POST /api/v2/discount/delete_sip_discount}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteSipDiscountRequest {

    /** The region of the SIP affiliate shop whose discount is deleted. */
    private String region;

    private DeleteSipDiscountRequest(String region) {
        this.region = region;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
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