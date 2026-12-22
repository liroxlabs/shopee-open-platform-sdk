package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class BatchAddItemRequestTest {

    private BatchAddItemRequest.BatchAddItemEntry entry() {
        return BatchAddItemRequest.BatchAddItemEntry.builder()
                .itemName("Item Name Example")
                .originalPrice(123.3)
                .weight(1.1)
                .itemStatus("UNLIST")
                .condition("NEW")
                .categoryId(14695L)
                .description("item description test")
                .image(BatchAddItemRequest.ItemImageEntry.builder()
                        .imageIdList(Collections.singletonList("br-11134207"))
                        .imageRatio("1:1")
                        .build())
                .logisticInfo(Collections.singletonList(
                        BatchAddItemRequest.LogisticChannelEntry.builder()
                                .logisticId(80101L)
                                .enabled(true)
                                .shippingFee(23.12)
                                .sizeId(0L)
                                .isFree(false)
                                .build()))
                .sellerStock(Collections.singletonList(
                        SellerStockEntry.builder().locationId("").stock(10L).build()))
                .build();
    }

    @Test
    void buildsValidRequest() {
        BatchAddItemRequest.builder().itemList(Collections.singletonList(entry()))
                .build().toPayload();
    }

    @Test
    void rejectsBadStatusAndMissingCoreFields() {
        BatchAddItemRequest.BatchAddItemEntry bad =
                BatchAddItemRequest.BatchAddItemEntry.builder()
                        .itemName("a").originalPrice(1.0).weight(1.0)
                        .itemStatus("BANNED").condition("NEW").categoryId(1L)
                        .description("d")
                        .image(BatchAddItemRequest.ItemImageEntry.builder()
                                .imageIdList(Collections.singletonList("i")).build())
                        .logisticInfo(Collections.singletonList(
                                BatchAddItemRequest.LogisticChannelEntry.builder()
                                        .logisticId(1L).enabled(true).build()))
                        .sellerStock(Collections.singletonList(
                                SellerStockEntry.builder().stock(1L).build()))
                        .build();
        assertThrows(IllegalArgumentException.class, bad::validate);
        assertThrows(IllegalArgumentException.class,
                () -> BatchAddItemRequest.builder().itemList(Collections.emptyList()).build());
    }

    @Test
    void rejectsExtendedWithoutDescriptionInfo() {
        BatchAddItemRequest.BatchAddItemEntry badExtended =
                BatchAddItemRequest.BatchAddItemEntry.builder()
                        .itemName("a").originalPrice(1.0).weight(1.0)
                        .itemStatus("NORMAL").condition("NEW").categoryId(1L)
                        .descriptionType("extended")
                        .image(BatchAddItemRequest.ItemImageEntry.builder()
                                .imageIdList(Collections.singletonList("i")).build())
                        .logisticInfo(Collections.singletonList(
                                BatchAddItemRequest.LogisticChannelEntry.builder()
                                        .logisticId(1L).enabled(true).build()))
                        .sellerStock(Collections.singletonList(
                                SellerStockEntry.builder().stock(1L).build()))
                        .build();
        assertThrows(IllegalArgumentException.class, badExtended::validate);
    }
}
