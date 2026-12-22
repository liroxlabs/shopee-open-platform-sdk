package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class AddKitItemRequestTest {

    private KitItemSetting setting() {
        return KitItemSetting.builder()
                .itemName("item name sample")
                .images(KitImageEntry.builder()
                        .imageIdList(Collections.singletonList("br-11134207-7r98o-lzri4neb5vcv18"))
                        .build())
                .descriptionType("normal")
                .description("item description sample")
                .modelList(Collections.singletonList(KitModelEntry.builder()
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
        AddKitItemRequest.builder().itemSetting(setting()).build().toPayload();
    }

    @Test
    void rejectsExtendedWithoutDescriptionInfo() {
        assertThrows(IllegalArgumentException.class, () -> AddKitItemRequest.builder()
                .itemSetting(KitItemSetting.builder()
                        .itemName("a")
                        .images(KitImageEntry.builder()
                                .imageIdList(Collections.singletonList("img")).build())
                        .descriptionType("extended")
                        .modelList(setting().getModelList())
                        .build())
                .build());
    }

    @Test
    void rejectsOver9Models() {
        java.util.List<KitModelEntry> models = new java.util.ArrayList<KitModelEntry>();
        for (int i = 0; i < 10; i++) {
            models.add(setting().getModelList().get(0));
        }
        assertThrows(IllegalArgumentException.class, () -> AddKitItemRequest.builder()
                .itemSetting(KitItemSetting.builder()
                        .itemName("a")
                        .images(KitImageEntry.builder()
                                .imageIdList(Collections.singletonList("img")).build())
                        .descriptionType("normal")
                        .description("d")
                        .modelList(models)
                        .build())
                .build());
    }
}