package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class PublishItemToOutletShopRequestTest {

    private BatchPublishItemToOutletShopRequest.OutletPublishItemEntry publishItem() {
        return BatchPublishItemToOutletShopRequest.OutletPublishItemEntry.builder()
                .outletItemId(910001L)
                .model(Collections.singletonList(
                        BatchPublishItemToOutletShopRequest.OutletPublishModelEntry.builder()
                                .relateMartModelId(8501462426L)
                                .modelStatus("MODEL_NORMAL")
                                .originalPrice(52.4)
                                .sellerStock(Collections.singletonList(
                                        SellerStockEntry.builder().locationId("").stock(10L).build()))
                                .preOrder(ModelPreOrderEntry.builder()
                                        .isPreOrder(false).daysToShip(3).build())
                                .build()))
                .logisticInfo(Collections.singletonList(
                        BatchPublishItemToOutletShopRequest.OutletLogisticEntry.builder()
                                .logisticId(90003L).enabled(true).build()))
                .purchaseLimitInfo(BatchPublishItemToOutletShopRequest.PurchaseLimitInfoEntry
                        .builder().minPurchaseLimit(1)
                        .maxPurchaseLimit(
                                BatchPublishItemToOutletShopRequest.MaxPurchaseLimitEntry
                                        .builder().purchaseLimit(10).build())
                        .build())
                .build();
    }

    @Test
    void buildsValidRequest() {
        PublishItemToOutletShopRequest.builder()
                .martItemId(900001L)
                .outletShopId(100001L)
                .publishItem(publishItem())
                .build()
                .toPayload();
    }

    @Test
    void rejectsMissingPublishItem() {
        assertThrows(IllegalArgumentException.class,
                () -> PublishItemToOutletShopRequest.builder()
                        .martItemId(1L).outletShopId(1L).build());
    }
}
