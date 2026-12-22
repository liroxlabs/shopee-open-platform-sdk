package io.github.liroxlabs.shopee.api.voucher.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class EndVoucherRequestTest {

    @Test
    void buildsRequest() {
        EndVoucherRequest.builder().voucherId(1104340665L).build().toPayload();
    }

    @Test
    void rejectsMissingId() {
        assertThrows(IllegalArgumentException.class,
                () -> EndVoucherRequest.builder().build());
    }
}