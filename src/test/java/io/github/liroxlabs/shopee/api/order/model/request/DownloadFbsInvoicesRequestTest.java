package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.json.JsonMapper;

class DownloadFbsInvoicesRequestTest {

    @Test
    void serializesPayloadWithIds() {
        String json = new JsonMapper().writeValueAsString(
                DownloadFbsInvoicesRequest.builder().requestIdList(123L).build().toPayload());
        assertEquals("{\"request_id_list\":{\"request_id\":[123]}}", json);
    }

    @Test
    void allowsEmptyPayload() {
        String json = new JsonMapper().writeValueAsString(
                DownloadFbsInvoicesRequest.builder().build().toPayload());
        assertEquals("{}", json);
    }

    @Test
    void rejectsEmptyIdListWhenPresent() {
        assertThrows(IllegalArgumentException.class, () -> DownloadFbsInvoicesRequest.builder()
                .requestIdList(FbsRequestIdList.builder().requestId(
                        java.util.Arrays.<Long>asList()).build())
                .build());
    }
}