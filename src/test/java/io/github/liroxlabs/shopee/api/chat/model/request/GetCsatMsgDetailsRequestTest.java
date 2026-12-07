package io.github.liroxlabs.shopee.api.chat.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GetCsatMsgDetailsRequestTest {

    @Test
    void buildsDefaults() {
        GetCsatMsgDetailsRequest req = GetCsatMsgDetailsRequest.builder()
                .csatResult("Good").build();
        assertEquals("0", req.toQueryParams().get("page_no"));
        assertEquals("25", req.toQueryParams().get("page_size"));
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> GetCsatMsgDetailsRequest.builder().csatResult("great").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCsatMsgDetailsRequest.builder().csatResult("Good").pageSize(61L).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetCsatMsgDetailsRequest.builder().csatResult("Good")
                        .timeFrom(20250201L).timeTo(20250101L).build());
    }

    private static void assertEquals(String a, String b) {
        org.junit.jupiter.api.Assertions.assertEquals(a, b);
    }
}