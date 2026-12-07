package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SearchUnpackagedModelListRequestTest {

    @Test
    void buildsMinimalRequestLikeDocSample() {
        SearchUnpackagedModelListRequest request = SearchUnpackagedModelListRequest.builder()
                .pageSize(2)
                .itemName("JIT")
                .build();
        assertEquals("", request.getCursor());
        request.toPayload();
    }

    @Test
    void rejectsInvalidPageSize() {
        assertThrows(IllegalArgumentException.class,
                () -> SearchUnpackagedModelListRequest.builder().pageSize(0).build());
        assertThrows(IllegalArgumentException.class,
                () -> SearchUnpackagedModelListRequest.builder().pageSize(101).build());
        assertThrows(IllegalArgumentException.class,
                () -> SearchUnpackagedModelListRequest.builder().build());
    }
}