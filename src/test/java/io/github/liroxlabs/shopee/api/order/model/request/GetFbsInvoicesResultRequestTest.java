package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.json.JsonMapper;

class GetFbsInvoicesResultRequestTest {

    @Test
    void serializesPayload() {
        GetFbsInvoicesResultRequest request = GetFbsInvoicesResultRequest.builder()
                .requestIdList(FbsRequestIdList.builder()
                        .requestId(Arrays.asList(123L, 234L, 456L))
                        .build())
                .build();

        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals("{\"request_id_list\":{\"request_id\":[123,234,456]}}", json);
    }

    @Test
    void singleIdConvenience() {
        String json = new JsonMapper().writeValueAsString(
                GetFbsInvoicesResultRequest.builder().requestIdList(123L).build().toPayload());
        assertEquals("{\"request_id_list\":{\"request_id\":[123]}}", json);
    }

    @Test
    void rejectsMissingRequestIdList() {
        assertThrows(IllegalArgumentException.class,
                () -> GetFbsInvoicesResultRequest.builder().build());
    }

    @Test
    void rejectsEmptyIdList() {
        assertThrows(IllegalArgumentException.class, () -> GetFbsInvoicesResultRequest.builder()
                .requestIdList(FbsRequestIdList.builder().requestId(Arrays.<Long>asList()).build())
                .build());
    }
}