package io.github.liroxlabs.shopee.api.discount.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.discount.set_sip_discount}
 * ({@code POST /api/v2/discount/set_sip_discount}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetSipDiscountRequest {

    /** The region of the SIP affiliate shop. */
    private String region;

    /** The overall market discount rate (in percent) for the region. */
    private Integer sipDiscountRate;

    private SetSipDiscountRequest(Builder b) {
        this.region = b.region;
        this.sipDiscountRate = b.sipDiscountRate;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String region;
        private Integer sipDiscountRate;

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public Builder sipDiscountRate(Integer sipDiscountRate) {
            this.sipDiscountRate = sipDiscountRate;
            return this;
        }

        public SetSipDiscountRequest build() {
            SetSipDiscountRequest request = new SetSipDiscountRequest(this);
            request.validate();
            return request;
        }
    }
}