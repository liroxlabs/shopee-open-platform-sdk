package io.github.liroxlabs.shopee.api.shop.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GetAuthorisedResellerBrandRequestTest {

    @Test
    void buildsDefaultRequest() {
        GetAuthorisedResellerBrandRequest req = GetAuthorisedResellerBrandRequest.builder().build();
        assertEquals("1", req.toQueryParams().get("page_no"));
        assertEquals("10", req.toQueryParams().get("page_size"));
    }

    @Test
    void rejectsOutOfRangePaging() {
        assertThrows(IllegalArgumentException.class,
                () -> GetAuthorisedResellerBrandRequest.builder().pageNo(0).build());
        assertThrows(IllegalArgumentException.class,
                () -> GetAuthorisedResellerBrandRequest.builder().pageSize(101).build());
    }
}