package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

class BatchPublishItemToOutletShopRequestTest {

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
                                .logisticId(90003L)
                                .enabled(true)
                                .shippingFee(5.0)
                                .sizeId(0L)
                                .isFree(false)
                                .build()))
                .purchaseLimitInfo(BatchPublishItemToOutletShopRequest.PurchaseLimitInfoEntry
                        .builder()
                        .minPurchaseLimit(1)
                        .maxPurchaseLimit(
                                BatchPublishItemToOutletShopRequest.MaxPurchaseLimitEntry
                                        .builder().purchaseLimit(10).build())
                        .build())
                .build();
    }

    @Test
    void buildsValidRequest() {
        BatchPublishItemToOutletShopRequest.builder()
                .itemList(Collections.singletonList(
                        BatchPublishItemToOutletShopRequest
                                .BatchPublishItemToOutletShopItemEntry.builder()
                                .martItemId(900001L)
                                .outletShopId(100001L)
                                .publishItem(publishItem())
                                .build()))
                .build()
                .toPayload();
    }

    @Test
    void rejectsMissingPublishItemAndBadPrice() {
        BatchPublishItemToOutletShopRequest
                        .BatchPublishItemToOutletShopItemEntry badItem =
                BatchPublishItemToOutletShopRequest
                        .BatchPublishItemToOutletShopItemEntry.builder()
                        .martItemId(1L).outletShopId(1L).build();
        assertThrows(IllegalArgumentException.class, badItem::validate);
        BatchPublishItemToOutletShopRequest.OutletPublishItemEntry bad =
                BatchPublishItemToOutletShopRequest.OutletPublishItemEntry.builder()
                        .outletItemId(1L)
                        .model(Collections.singletonList(
                                BatchPublishItemToOutletShopRequest.OutletPublishModelEntry
                                        .builder().relateMartModelId(1L).modelStatus("S")
                                        .originalPrice(0.0)
                                        .sellerStock(Collections.singletonList(
                                                SellerStockEntry.builder().stock(1L).build()))
                                        .preOrder(ModelPreOrderEntry.builder()
                                                .isPreOrder(false).daysToShip(0).build())
                                        .build()))
                        .logisticInfo(Collections.singletonList(
                                BatchPublishItemToOutletShopRequest.OutletLogisticEntry.builder()
                                        .logisticId(1L).enabled(true).build()))
                        .purchaseLimitInfo(
                                BatchPublishItemToOutletShopRequest.PurchaseLimitInfoEntry
                                        .builder().minPurchaseLimit(1)
                                        .maxPurchaseLimit(
                                                BatchPublishItemToOutletShopRequest
                                                        .MaxPurchaseLimitEntry.builder()
                                                        .purchaseLimit(1).build())
                                        .build())
                        .build();
        assertThrows(IllegalArgumentException.class, bad::validate);
    }
}
