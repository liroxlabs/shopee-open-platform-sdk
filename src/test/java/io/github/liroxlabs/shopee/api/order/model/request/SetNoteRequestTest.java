package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.json.JsonMapper;

class SetNoteRequestTest {

    @Test
    void serializesPayload() {
        String json = new JsonMapper().writeValueAsString(
                SetNoteRequest.builder().orderSn("201224EM1FMFG1").note("Thank you").build()
                        .toPayload());
        assertEquals("{\"order_sn\":\"201224EM1FMFG1\",\"note\":\"Thank you\"}", json);
    }

    @Test
    void emptyNoteClearsIt() {
        String json = new JsonMapper().writeValueAsString(
                SetNoteRequest.builder().orderSn("201224EM1FMFG1").note("").build().toPayload());
        assertEquals("{\"order_sn\":\"201224EM1FMFG1\",\"note\":\"\"}", json);
    }

    @Test
    void rejectsMissingNote() {
        assertThrows(IllegalArgumentException.class,
                () -> SetNoteRequest.builder().orderSn("SN").build());
    }

    @Test
    void rejectsMissingOrderSn() {
        assertThrows(IllegalArgumentException.class,
                () -> SetNoteRequest.builder().note("x").build());
    }
}