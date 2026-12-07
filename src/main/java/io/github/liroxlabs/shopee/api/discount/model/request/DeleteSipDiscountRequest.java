package io.github.liroxlabs.shopee.api.discount.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.discount.delete_sip_discount}
 * ({@code POST /api/v2/discount/delete_sip_discount}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteSipDiscountRequest {

    /** The region of the SIP affiliate shop whose discount is deleted. */
    private String region;

    private DeleteSipDiscountRequest(Builder b) {
        this.region = b.region;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String region;

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public DeleteSipDiscountRequest build() {
            DeleteSipDiscountRequest request = new DeleteSipDiscountRequest(this);
            request.validate();
            return request;
        }
    }
}