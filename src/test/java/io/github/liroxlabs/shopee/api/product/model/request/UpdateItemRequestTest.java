package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

class UpdateItemRequestTest {

    @Test
    void buildsMinimalPartialUpdate() {
        // partial update: only itemId + a couple of fields
        UpdateItemRequest.builder()
                .itemId(2800143058L)
                .itemName("Hello QdlHimD4nto0OGIQ")
                .itemStatus("UNLIST")
                .build()
                .toPayload();
    }

    @Test
    void rejectsMissingItemIdAndBadEnums() {
        assertThrows(IllegalArgumentException.class,
                () -> UpdateItemRequest.builder().itemName("x").build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateItemRequest.builder().itemId(1L).itemStatus("BANNED").build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateItemRequest.builder().itemId(1L).condition("NEWEST").build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateItemRequest.builder().itemId(1L)
                        .descriptionType("extended").build());
    }

    @Test
    void validatesSubObjectsWhenPresent() {
        assertThrows(IllegalArgumentException.class,
                () -> UpdateItemRequest.builder().itemId(1L)
                        .image(BatchAddItemRequest.ItemImageEntry.builder().build())
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateItemRequest.builder().itemId(1L)
                        .isBcrs(true).build());
    }
}