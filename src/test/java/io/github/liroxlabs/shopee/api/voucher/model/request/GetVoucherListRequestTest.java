package io.github.liroxlabs.shopee.api.voucher.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GetVoucherListRequestTest {

    @Test
    void buildsDefaults() {
        GetVoucherListRequest req = GetVoucherListRequest.builder().build();
        java.util.Map<String, String> q = req.toQueryParams();
        org.junit.jupiter.api.Assertions.assertEquals("all", q.get("status"));
        org.junit.jupiter.api.Assertions.assertEquals("1", q.get("page_no"));
        org.junit.jupiter.api.Assertions.assertEquals("20", q.get("page_size"));
    }

    @Test
    void rejectsInvalidStatusAndPaging() {
        assertThrows(IllegalArgumentException.class,
                () -> GetVoucherListRequest.builder().status("unknown").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetVoucherListRequest.builder().pageNo(0).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetVoucherListRequest.builder().pageSize(101).build());
    }
}