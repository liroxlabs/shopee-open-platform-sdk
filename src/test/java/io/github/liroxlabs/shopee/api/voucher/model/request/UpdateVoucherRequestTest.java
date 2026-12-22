package io.github.liroxlabs.shopee.api.voucher.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UpdateVoucherRequestTest {

    @Test
    void buildsMinimalRequest() {
        UpdateVoucherRequest.builder().voucherId(123L).build().toPayload();
    }

    @Test
    void rejectsInvalidRequests() {
        assertThrows(IllegalArgumentException.class,
                () -> UpdateVoucherRequest.builder().voucherName("n").build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateVoucherRequest.builder().voucherId(1L)
                        .startTime(2L).endTime(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateVoucherRequest.builder().voucherId(1L).usageQuantity(0).build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateVoucherRequest.builder().voucherId(1L).minBasketPrice(-1.0).build());
    }
}