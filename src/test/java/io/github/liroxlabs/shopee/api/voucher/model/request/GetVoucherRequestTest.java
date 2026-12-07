package io.github.liroxlabs.shopee.api.voucher.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GetVoucherRequestTest {

    @Test
    void buildsQueryParams() {
        GetVoucherRequest req = GetVoucherRequest.builder().voucherId(123L).build();
        org.junit.jupiter.api.Assertions.assertEquals("123", req.toQueryParams().get("voucher_id"));
    }

    @Test
    void rejectsMissingId() {
        assertThrows(IllegalArgumentException.class,
                () -> GetVoucherRequest.builder().build());
    }
}