package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.order.get_booking_detail}
 * ({@code GET /api/v2/order/get_booking_detail}).
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code booking_sn_list} required, at most 50 comma separated ids</li>
 * </ul>
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetBookingDetailRequest {

    private final String bookingSnList;
    private final String responseOptionalFields;

    private GetBookingDetailRequest(final String bookingSnList, final String responseOptionalFields) {
        this.bookingSnList = bookingSnList;
        this.responseOptionalFields = responseOptionalFields;
        validate();
    }

    /** Serializes non-null fields to snake_case query parameters. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("booking_sn_list", bookingSnList);
        if (responseOptionalFields != null && !responseOptionalFields.isEmpty()) {
            m.put("response_optional_fields", responseOptionalFields);
        }
        return m;
    }

    /** Validates the required fields. */
    public void validate() {
        IdListParam.validate("bookingSnList", bookingSnList, 50);
    }
}