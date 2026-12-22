package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SetItemTenureInfoRequestTest {

    @Test
    void buildsMinimalRequest() {
        SetItemTenureInfoRequest.builder().itemId(123456789L).build().toPayload();
    }

    @Test
    void rejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class,
                () -> SetItemTenureInfoRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> SetItemTenureInfoRequest.builder().itemId(1L).tenureKey(0).build());
    }
}