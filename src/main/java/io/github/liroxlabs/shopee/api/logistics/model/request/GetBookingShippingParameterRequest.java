package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_booking_shipping_parameter}
 * ({@code GET /api/v2/logistics/get_booking_shipping_parameter}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingParameterRequest {

    /** Shopee's unique identifier for the booking. */
    private String bookingSn;

    private GetBookingShippingParameterRequest(Builder b) {
        this.bookingSn = b.bookingSn;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (bookingSn != null) {
            m.put("booking_sn", bookingSn);
        }
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (bookingSn == null || bookingSn.isEmpty()) {
            throw new IllegalArgumentException("bookingSn is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String bookingSn;

        public Builder bookingSn(String bookingSn) {
            this.bookingSn = bookingSn;
            return this;
        }

        public GetBookingShippingParameterRequest build() {
            GetBookingShippingParameterRequest request = new GetBookingShippingParameterRequest(this);
            request.validate();
            return request;
        }
    }
}