package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class GetSspDetailRequestTest {

    @Test
    void csspOmittedWhenNull() {
        Map<String, String> m = GetSspDetailRequest.builder().sspId(22865L).build().toQueryParams();
        assertEquals("22865", m.get("ssp_id"));
        assertEquals(1, m.size());
    }

    @Test
    void csspIncludedWhenSet() {
        Map<String, String> m = GetSspDetailRequest.builder()
                .sspId(22865L).csspId(400012701718692L).build().toQueryParams();
        assertEquals("400012701718692", m.get("cssp_id"));
    }

    @Test
    void rejectsNonPositiveSspId() {
        assertThrows(IllegalArgumentException.class,
                () -> GetSspDetailRequest.builder().sspId(0L).build());
    }
}