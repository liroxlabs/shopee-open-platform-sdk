package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UpdateKitItemRequestTest {

    private KitItemSetting setting(boolean withModelId) {
        return KitItemSetting.builder()
                .itemName("item name sample")
                .images(KitImageEntry.builder()
                        .imageIdList(Collections.singletonList("br-11134207-7r98o-lzri4neb5vcv18"))
                        .build())
                .descriptionType("normal")
                .description("item description sample")
                .modelList(Collections.singletonList(KitModelEntry.builder()
                        .modelId(withModelId ? 19250366170L : null)
                        .tierIndex(Collections.singletonList(0))
                        .modelSku("model sku sample")
                        .originalPrice(38.3)
                        .componentList(Collections.singletonList(KitComponentEntry.builder()
                                .componentItemId(892568916L)
                                .componentModelId(8501462426L)
                                .quantity(2)
                                .mainComponent(true)
                                .build()))
                        .build()))
                .build();
    }

    @Test
    void buildsValidRequest() {
        UpdateKitItemRequest.builder().itemId(28001430L).itemSetting(setting(true)).build().toPayload();
    }

    @Test
    void requiresModelIdOnUpdate() {
        assertThrows(IllegalArgumentException.class,
                () -> UpdateKitItemRequest.builder().itemId(1L).itemSetting(setting(false)).build());
    }
}