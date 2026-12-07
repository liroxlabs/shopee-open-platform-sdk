package io.github.liroxlabs.shopee.api.discount.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.discount.get_sip_discounts}
 * ({@code GET /api/v2/discount/get_sip_discounts}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSipDiscountsRequest {

    /** The region of the SIP affiliate shop to filter by. */
    private String region;

    private GetSipDiscountsRequest(Builder b) {
        this.region = b.region;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String region;

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public GetSipDiscountsRequest build() {
            GetSipDiscountsRequest request = new GetSipDiscountsRequest(this);
            request.validate();
            return request;
        }
    }
}