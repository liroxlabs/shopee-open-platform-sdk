package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DeleteItemRequestTest {

    @Test
    void buildsValidRequest() {
        DeleteItemRequest req = DeleteItemRequest.builder().itemId(34001L).build();
        req.toPayload(); // no exception
    }

    @Test
    void rejectsNonPositiveItemId() {
        assertThrows(IllegalArgumentException.class,
                () -> DeleteItemRequest.builder().itemId(0).build());
    }
}