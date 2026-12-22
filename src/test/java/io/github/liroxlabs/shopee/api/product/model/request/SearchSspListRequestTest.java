package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SearchSspListRequestTest {

    @Test
    void titleSearchAndImageSearch() {
        SearchSspListRequest.builder().title("wireless headphones").build().toPayload();
        SearchSspListRequest.builder()
                .imageIdList(Collections.singletonList("ph-11134207-81z1k"))
                .build()
                .toPayload();
    }

    @Test
    void rejectsShortTitleWithoutImages() {
        assertThrows(IllegalArgumentException.class,
                () -> SearchSspListRequest.builder().title("ab").build());
        assertThrows(IllegalArgumentException.class,
                () -> SearchSspListRequest.builder().build());
    }
}