package io.github.liroxlabs.shopee.api.discount.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.discount.set_sip_discount}
 * ({@code POST /api/v2/discount/set_sip_discount}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetSipDiscountRequest {

    /** The region of the SIP affiliate shop. */
    private String region;

    /** The overall market discount rate (in percent) for the region. */
    private Integer sipDiscountRate;

    private SetSipDiscountRequest(String region, Integer sipDiscountRate) {
        this.region = region;
        this.sipDiscountRate = sipDiscountRate;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("region", region);
        m.put("sip_discount_rate", sipDiscountRate);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (region == null || region.trim().isEmpty()) {
            throw new IllegalArgumentException("region is required");
        }
        if (sipDiscountRate == null || sipDiscountRate < 1 || sipDiscountRate > 100) {
            throw new IllegalArgumentException(
                    "sipDiscountRate is required (1..100)");
        }
    }
}