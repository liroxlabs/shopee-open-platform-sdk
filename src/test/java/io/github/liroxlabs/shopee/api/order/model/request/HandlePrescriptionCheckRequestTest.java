package io.github.liroxlabs.shopee.api.order.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.json.JsonMapper;

class HandlePrescriptionCheckRequestTest {

    @Test
    void serializesApprovedPayload() {
        String json = new JsonMapper().writeValueAsString(
                HandlePrescriptionCheckRequest.builder()
                        .orderSn("201020SQQ5K2EP")
                        .isApproved(Boolean.TRUE)
                        .pharmacistName("Dr. Smith")
                        .build()
                        .toPayload());
        // the wire field must be is_approved (wrapper-typed getter)
        assertEquals("{\"order_sn\":\"201020SQQ5K2EP\",\"is_approved\":true,"
                + "\"pharmacist_name\":\"Dr. Smith\"}", json);
    }

    @Test
    void serializesRejectedPayloadWithItems() {
        HandlePrescriptionCheckRequest request = HandlePrescriptionCheckRequest.builder()
                .orderSn("201020SQQ5K2EP")
                .isApproved(Boolean.FALSE)
                .rejectReasonCode(5)
                .freeText("illegible")
                .items(Collections.singletonList(PrescriptionCheckItem.builder()
                        .itemId(1L).modelId(2L).groupId(0L).build()))
                .build();

        String json = new JsonMapper().writeValueAsString(request.toPayload());
        assertEquals(
                "{\"order_sn\":\"201020SQQ5K2EP\",\"is_approved\":false,"
                        + "\"reject_reason_code\":5,"
                        + "\"items\":[{\"item_id\":1,\"model_id\":2,\"group_id\":0}],"
                        + "\"free_text\":\"illegible\"}",
                json);
    }

    @Test
    void rejectsMissingIsApproved() {
        assertThrows(IllegalArgumentException.class,
                () -> HandlePrescriptionCheckRequest.builder().orderSn("SN").build());
    }

    @Test
    void rejectsRejectReasonCodeOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> HandlePrescriptionCheckRequest.builder()
                .orderSn("SN").isApproved(Boolean.FALSE).rejectReasonCode(6).build());
    }

    @Test
    void rejectsFreeTextWithoutReasonCode5() {
        assertThrows(IllegalArgumentException.class, () -> HandlePrescriptionCheckRequest.builder()
                .orderSn("SN").isApproved(Boolean.FALSE).rejectReasonCode(3).freeText("x").build());
    }

    @Test
    void rejectsItemWithoutGroupId() {
        assertThrows(IllegalArgumentException.class, () -> HandlePrescriptionCheckRequest.builder()
                .orderSn("SN").isApproved(Boolean.FALSE)
                .items(Collections.singletonList(PrescriptionCheckItem.builder()
                        .itemId(1L).modelId(2L).build()))
                .build());
    }
}