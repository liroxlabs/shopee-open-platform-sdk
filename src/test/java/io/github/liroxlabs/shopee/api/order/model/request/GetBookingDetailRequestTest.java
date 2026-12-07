package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetBookingDetailRequestTest {

    @Test
    void requiredAndOptionalFieldsInQuery() {
        Map<String, String> m = GetBookingDetailRequest.builder()
                .bookingSnList("201214JAJXU6G7,201214JASXYXY6")
                .responseOptionalFields("item_list,recipient_address")
                .build()
                .toQueryParams();
        assertEquals("201214JAJXU6G7,201214JASXYXY6", m.get("booking_sn_list"));
        assertEquals("item_list,recipient_address", m.get("response_optional_fields"));
    }

    @Test
    void omitsNullOptionalFields() {
        Map<String, String> m = GetBookingDetailRequest.builder()
                .bookingSnList("201214JAJXU6G7")
                .build()
                .toQueryParams();
        assertNull(m.get("response_optional_fields"));
    }

    @Test
    void rejectsMissingBookingSnList() {
        assertThrows(IllegalArgumentException.class,
                () -> GetBookingDetailRequest.builder().build());
    }

    @Test
    void rejectsMoreThan50Ids() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 51; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append("BK").append(i);
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetBookingDetailRequest.builder().bookingSnList(sb.toString()).build());
    }
}