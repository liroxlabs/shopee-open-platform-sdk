package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.core.json.JsonMapper;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GetBuyerInvoiceInfoRequestTest {

    @Test
    void serializesPayload() {
        GetBuyerInvoiceInfoRequest request = GetBuyerInvoiceInfoRequest.builder()
                .queries(Arrays.asList(
                        BuyerInvoiceQuery.builder().orderSn("220314U0G6UNMN").build(),
                        BuyerInvoiceQuery.builder().orderSn("2209160VNPKXF7").build()))
                .build();

        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals(
                "{\"queries\":[{\"order_sn\":\"220314U0G6UNMN\"},{\"order_sn\":\"2209160VNPKXF7\"}]}",
                json);
    }

    @Test
    void rejectsMissingQueries() {
        assertThrows(IllegalArgumentException.class,
                () -> GetBuyerInvoiceInfoRequest.builder().build());
        assertThrows(IllegalArgumentException.class, () -> GetBuyerInvoiceInfoRequest.builder()
                .queries(Collections.emptyList()).build());
    }

    @Test
    void rejectsQueryWithoutOrderSn() {
        assertThrows(IllegalArgumentException.class, () -> GetBuyerInvoiceInfoRequest.builder()
                .queries(Collections.singletonList(BuyerInvoiceQuery.builder().build()))
                .build());
    }
}