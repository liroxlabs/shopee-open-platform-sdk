package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class LinkItemToSspRequestTest {

    @Test
    void buildsValidRequest() {
        LinkItemToSspRequest.builder()
                .itemId(3603897037L)
                .modelCsspPairs(Collections.singletonList(ModelCsspPairEntry.builder()
                        .modelId(260003143310L)
                        .csspId(8122415000010099L)
                        .sspId(22865L)
                        .build()))
                .build()
                .toPayload();
    }

    @Test
    void rejectsMissingFields() {
        assertThrows(IllegalArgumentException.class,
                () -> LinkItemToSspRequest.builder()
                        .modelCsspPairs(Collections.singletonList(
                                ModelCsspPairEntry.builder().modelId(1L).csspId(2L).build()))
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> LinkItemToSspRequest.builder().itemId(1L).build());
        assertThrows(IllegalArgumentException.class,
                () -> LinkItemToSspRequest.builder().itemId(1L)
                        .modelCsspPairs(Collections.singletonList(
                                ModelCsspPairEntry.builder().modelId(1L).build()))
                        .build());
    }
}