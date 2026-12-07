package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GetMartItemByOutletItemIdRequestTest {

    @Test
    void buildsValidRequest() {
        GetMartItemByOutletItemIdRequest.builder().outletItemId(910001L).build().toPayload();
    }

    @Test
    void rejectsMissing() {
        assertThrows(IllegalArgumentException.class,
                () -> GetMartItemByOutletItemIdRequest.builder().build());
    }
}