package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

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
@Getter
@ToString
@EqualsAndHashCode
public final class GetBookingDetailRequest {

    private final String bookingSnList;
    private final String responseOptionalFields;

    private GetBookingDetailRequest(Builder b) {
        this.bookingSnList = b.bookingSnList;
        this.responseOptionalFields = b.responseOptionalFields;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String bookingSnList;
        private String responseOptionalFields;

        /**
         * Required: the set of booking_sn, English comma separated, max 50.
         * E.g. {@code "201214JAJXU6G7,201214JASXYXY6"}.
         */
        public Builder bookingSnList(String bookingSnList) {
            this.bookingSnList = bookingSnList;
            return this;
        }

        /**
         * Optional: response fields to include, English comma separated.
         * Available values: item_list, cancel_by, cancel_reason,
         * fulfillment_flag, pickup_done_time, shipping_carrier,
         * recipient_address, dropshipper, dropshipper_phone.
         */
        public Builder responseOptionalFields(String responseOptionalFields) {
            this.responseOptionalFields = responseOptionalFields;
            return this;
        }

        public GetBookingDetailRequest build() {
            GetBookingDetailRequest request = new GetBookingDetailRequest(this);
            request.validate();
            return request;
        }
    }
}