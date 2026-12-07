package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

import org.junit.jupiter.api.Test;

class GetDirectShopRecommendedPriceRequestTest {

    private GetDirectShopRecommendedPriceRequest base() {
        return GetDirectShopRecommendedPriceRequest.builder()
                .mainItemId(843997552L)
                .directShopRegions("SG")
                .categoryId(1234L)
                .modelList(Collections.singletonList(DirectShopModelEntry.builder()
                        .modelId(1234L)
                        .tierIndex(Arrays.asList(0L, 1L))
                        .inputPrice(1000L)
                        .weight(1.1)
                        .build()))
                .enabledChannelIdList(28016L)
                .build();
    }

    @Test
    void jsonArraysInQuery() {
        Map<String, String> m = base().toQueryParams();
        assertEquals("843997552", m.get("main_item_id"));
        assertEquals("[\"SG\"]", m.get("direct_shop_regions"));
        assertEquals("1234", m.get("category_id"));
        assertTrue(m.get("model_list").startsWith("[{"), m.get("model_list"));
        assertTrue(m.get("model_list").contains("\"model_id\":1234"), m.get("model_list"));
        assertTrue(m.get("model_list").contains("\"tier_index\":[0,1]"), m.get("model_list"));
        assertEquals("[28016]", m.get("enabled_channel_id_list"));
    }

    @Test
    void rejectsMissingModel() {
        assertThrows(IllegalArgumentException.class, () -> GetDirectShopRecommendedPriceRequest.builder()
                .mainItemId(1L)
                .directShopRegions("SG")
                .categoryId(1L)
                .enabledChannelIdList(1L)
                .build());
    }

    @Test
    void rejectsInvalidModelEntry() {
        assertThrows(IllegalArgumentException.class, () -> DirectShopModelEntry.builder()
                .modelId(1L).tierIndex(Arrays.asList(0L)).inputPrice(1L).build().validate());
    }
}