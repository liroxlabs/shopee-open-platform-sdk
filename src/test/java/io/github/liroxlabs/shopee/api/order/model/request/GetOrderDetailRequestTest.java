package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetOrderDetailRequestTest {

    @Test
    void requiredAndOptionalFieldsInQuery() {
        Map<String, String> m = GetOrderDetailRequest.builder()
                .orderSnList("201214JAJXU6G7,201214JASXYXY6")
                .requestOrderStatusPending(true)
                .responseOptionalFields("total_amount,item_list")
                .build()
                .toQueryParams();
        assertEquals("201214JAJXU6G7,201214JASXYXY6", m.get("order_sn_list"));
        assertEquals("true", m.get("request_order_status_pending"));
        assertEquals("total_amount,item_list", m.get("response_optional_fields"));
    }

    @Test
    void omitsNullOptionalFields() {
        Map<String, String> m = GetOrderDetailRequest.builder()
                .orderSnList("201214JAJXU6G7")
                .build()
                .toQueryParams();
        assertNull(m.get("request_order_status_pending"));
        assertNull(m.get("response_optional_fields"));
    }

    @Test
    void rejectsMissingOrderSnList() {
        assertThrows(IllegalArgumentException.class,
                () -> GetOrderDetailRequest.builder().build());
    }

    @Test
    void rejectsMoreThan50Ids() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 51; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append("SN").append(i);
        }
        assertThrows(IllegalArgumentException.class,
                () -> GetOrderDetailRequest.builder().orderSnList(sb.toString()).build());
    }
}