package io.github.liroxlabs.shopee.api.voucher.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DeleteVoucherRequestTest {

    @Test
    void buildsRequest() {
        DeleteVoucherRequest.builder().voucherId(1104340665L).build().toPayload();
    }

    @Test
    void rejectsMissingId() {
        assertThrows(IllegalArgumentException.class,
                () -> DeleteVoucherRequest.builder().build());
    }
}