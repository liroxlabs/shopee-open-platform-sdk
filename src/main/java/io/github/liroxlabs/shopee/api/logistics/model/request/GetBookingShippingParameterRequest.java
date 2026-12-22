package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.logistics.get_booking_shipping_parameter}
 * ({@code GET /api/v2/logistics/get_booking_shipping_parameter}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingParameterRequest {

    /** Shopee's unique identifier for the booking. */
    private String bookingSn;

    private GetBookingShippingParameterRequest(String bookingSn) {
        this.bookingSn = bookingSn;
        validate();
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
}