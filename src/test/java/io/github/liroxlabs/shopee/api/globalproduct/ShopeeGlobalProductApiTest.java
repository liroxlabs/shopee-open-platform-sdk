package io.github.liroxlabs.shopee.api.globalproduct;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.globalproduct.model.request.AddGlobalItemRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.AddGlobalModelRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.CategoryRecommendRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.CreatePublishTaskRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.DeleteGlobalItemRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.DeleteGlobalModelRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetAttributeTreeRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetBrandListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetCategoryRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalItemIdRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalItemInfoRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalItemLimitRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalItemListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalModelListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetLocalAdjustmentRateRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetPublishableShopRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetPublishTaskResultRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetPublishedListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetRecommendAttributeRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetShopPublishableStatusRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetSizeChartDetailRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetSizeChartListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetVariationsRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GlobalModelEntry;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.InitTierVariationRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.common.PreOrderEntry;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.SellerStockEntry;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.SearchGlobalAttributeValueListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.SetSyncFieldRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.SupportSizeChartRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateGlobalItemRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateGlobalModelRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdatePriceRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateSizeChartRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateStockRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateTierVariationRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.AddGlobalItemResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.CategoryRecommendResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.CreatePublishTaskResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.DeleteGlobalItemResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.DeleteGlobalModelResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetAttributeTreeResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetBrandListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetCategoryResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalItemIdResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalItemInfoResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalItemLimitResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalItemListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalModelListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetLocalAdjustmentRateResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetPublishableShopResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetPublishTaskResultResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetPublishedListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetRecommendAttributeResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetShopPublishableStatusResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetSizeChartDetailResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetSizeChartListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetVariationsResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.SearchGlobalAttributeValueListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.SupportSizeChartResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.UpdateGlobalItemResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import io.github.liroxlabs.shopee.core.shop.ShopConfig;
import io.github.liroxlabs.shopee.core.shop.ShopRegistry;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the GlobalProduct (v2.global_product.*) module
 * against a local {@link HttpServer}. Fixtures come from the official doc
 * samples in {@link GlobalProductFixtures}.
 *
 * <p>These endpoints are merchant scoped: the common parameters carry a
 * {@code merchant_id} (50001) instead of a {@code shop_id}.
 */
class ShopeeGlobalProductApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long MERCHANT_ID = 50001L;
    private static final String MERCHANT_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // local mock server
    // ------------------------------------------------------------------

    private static final class CapturedRequest {
        String method;
        String path;
        String query;
        String body;
        String contentType;
    }

    private HttpServer server;
    private String host;
    private final List<CapturedRequest> captured = new ArrayList<CapturedRequest>();
    private final Map<String, String> cannedBodies = new HashMap<String, String>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        cannedBodies.put("/api/v2/global_product/add_global_item",
                GlobalProductFixtures.ADD_GLOBAL_ITEM_OK);
        cannedBodies.put("/api/v2/global_product/update_global_item",
                GlobalProductFixtures.UPDATE_GLOBAL_ITEM_OK);
        cannedBodies.put("/api/v2/global_product/delete_global_item",
                GlobalProductFixtures.DELETE_GLOBAL_ITEM_OK);
        cannedBodies.put("/api/v2/global_product/add_global_model",
                GlobalProductFixtures.ADD_GLOBAL_MODEL_OK);
        cannedBodies.put("/api/v2/global_product/update_global_model",
                GlobalProductFixtures.UPDATE_GLOBAL_MODEL_OK);
        cannedBodies.put("/api/v2/global_product/delete_global_model",
                GlobalProductFixtures.DELETE_GLOBAL_MODEL_OK);
        cannedBodies.put("/api/v2/global_product/get_global_model_list",
                GlobalProductFixtures.GET_GLOBAL_MODEL_LIST_OK);
        cannedBodies.put("/api/v2/global_product/init_tier_variation",
                GlobalProductFixtures.INIT_TIER_VARIATION_OK);
        cannedBodies.put("/api/v2/global_product/update_tier_variation",
                GlobalProductFixtures.UPDATE_TIER_VARIATION_OK);
        cannedBodies.put("/api/v2/global_product/get_global_item_limit",
                GlobalProductFixtures.GET_GLOBAL_ITEM_LIMIT_OK);
        cannedBodies.put("/api/v2/global_product/get_global_item_list",
                GlobalProductFixtures.GET_GLOBAL_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/global_product/get_global_item_info",
                GlobalProductFixtures.GET_GLOBAL_ITEM_INFO_OK);
        cannedBodies.put("/api/v2/global_product/get_global_item_id",
                GlobalProductFixtures.GET_GLOBAL_ITEM_ID_OK);
        cannedBodies.put("/api/v2/global_product/create_publish_task",
                GlobalProductFixtures.CREATE_PUBLISH_TASK_OK);
        cannedBodies.put("/api/v2/global_product/get_publishable_shop",
                GlobalProductFixtures.GET_PUBLISHABLE_SHOP_OK);
        cannedBodies.put("/api/v2/global_product/get_publish_task_result",
                GlobalProductFixtures.GET_PUBLISH_TASK_RESULT_OK);
        cannedBodies.put("/api/v2/global_product/get_published_list",
                GlobalProductFixtures.GET_PUBLISHED_LIST_OK);
        cannedBodies.put("/api/v2/global_product/update_price",
                GlobalProductFixtures.UPDATE_PRICE_OK);
        cannedBodies.put("/api/v2/global_product/update_stock",
                GlobalProductFixtures.UPDATE_STOCK_OK);
        cannedBodies.put("/api/v2/global_product/set_sync_field",
                GlobalProductFixtures.SET_SYNC_FIELD_OK);
        cannedBodies.put("/api/v2/global_product/update_size_chart",
                GlobalProductFixtures.UPDATE_SIZE_CHART_OK);
        cannedBodies.put("/api/v2/global_product/get_category",
                GlobalProductFixtures.GET_CATEGORY_OK);
        cannedBodies.put("/api/v2/global_product/get_attribute_tree",
                GlobalProductFixtures.GET_ATTRIBUTE_TREE_OK);
        cannedBodies.put("/api/v2/global_product/get_brand_list",
                GlobalProductFixtures.GET_BRAND_LIST_OK);
        cannedBodies.put("/api/v2/global_product/support_size_chart",
                GlobalProductFixtures.SUPPORT_SIZE_CHART_OK);
        cannedBodies.put("/api/v2/global_product/get_size_chart_detail",
                GlobalProductFixtures.GET_SIZE_CHART_DETAIL_OK);
        cannedBodies.put("/api/v2/global_product/get_size_chart_list",
                GlobalProductFixtures.GET_SIZE_CHART_LIST_OK);
        cannedBodies.put("/api/v2/global_product/get_variations",
                GlobalProductFixtures.GET_VARIATIONS_OK);
        cannedBodies.put("/api/v2/global_product/search_global_attribute_value_list",
                GlobalProductFixtures.SEARCH_GLOBAL_ATTRIBUTE_VALUE_LIST_OK);
        cannedBodies.put("/api/v2/global_product/get_local_adjustment_rate",
                GlobalProductFixtures.GET_LOCAL_ADJUSTMENT_RATE_OK);
        cannedBodies.put("/api/v2/global_product/category_recommend",
                GlobalProductFixtures.CATEGORY_RECOMMEND_OK);
        cannedBodies.put("/api/v2/global_product/get_recommend_attribute",
                GlobalProductFixtures.GET_RECOMMEND_ATTRIBUTE_OK);
        cannedBodies.put("/api/v2/global_product/get_shop_publishable_status",
                GlobalProductFixtures.GET_SHOP_PUBLISHABLE_STATUS_OK);
    }

    @AfterEach
    void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] resp = cannedBodies.get(c.path).getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().add("Content-Type", "application/json");
        ex.sendResponseHeaders(200, resp.length == 0 ? -1 : resp.length);
        OutputStream os = ex.getResponseBody();
        os.write(resp);
        os.close();
    }

    private CapturedRequest capture(HttpExchange ex) throws IOException {
        CapturedRequest c = new CapturedRequest();
        c.method = ex.getRequestMethod();
        c.path = ex.getRequestURI().getPath();
        c.query = ex.getRequestURI().getQuery();
        c.contentType = ex.getRequestHeaders().getFirst("Content-Type");
        StringBuilder sb = new StringBuilder();
        InputStream in = ex.getRequestBody();
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) > 0) {
            sb.append(new String(buf, 0, n, "UTF-8"));
        }
        c.body = sb.toString();
        captured.add(c);
        return c;
    }

    private ShopeeClient newClient() {
        return new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
    }

    private ShopeeGlobalProductApi api() {
        return new ShopeeGlobalProductApi(newClient());
    }

    private ShopeeGlobalProductApi registryApi() {
        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("merchant-main", host, MERCHANT_ID,
                        MERCHANT_TOKEN))
                .build();
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .registry(registry)
                .build();
        return new ShopeeGlobalProductApi(client);
    }

    private static Map<String, String> splitQuery(String query) {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (query == null) {
            return m;
        }
        for (String pair : query.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0) {
                m.put(pair.substring(0, i), decode(pair.substring(i + 1)));
            }
        }
        return m;
    }

    private static String decode(String value) {
        try {
            return URLDecoder.decode(value, "UTF-8");
        } catch (IOException e) {
            throw new IllegalStateException("UTF-8 must be supported", e);
        }
    }

    private static Map<String, String> commonParams(Map<String, String> q) {
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertEquals(String.valueOf(MERCHANT_ID), q.get("merchant_id"));
        assertEquals(MERCHANT_TOKEN, q.get("access_token"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    // ------------------------------------------------------------------
    // global item CRUD
    // ------------------------------------------------------------------

    @Test
    void addGlobalItemEndToEnd() {
        AddGlobalItemRequest req = AddGlobalItemRequest.builder()
                .categoryId(1000734L)
                .globalItemName("test global item")
                .description("a description")
                .originalPrice(100.5f)
                .weight(1.0f)
                .preOrder(new PreOrderEntry(2))
                .condition("NEW")
                .build();
        ShopeeApiResponse<AddGlobalItemResult> resp =
                api().addGlobalItem(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(12345L), resp.requireData().getGlobalItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/add_global_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"category_id\":1000734"), c.body);
        assertTrue(c.body.contains("\"global_item_name\":\"test global item\""), c.body);
        assertTrue(c.body.contains("\"original_price\":100.5"), c.body);
        assertTrue(c.body.contains("\"weight\":1.0"), c.body);
        assertTrue(c.body.contains("\"days_to_ship\":2"), c.body);
        assertTrue(c.body.contains("\"condition\":\"NEW\""), c.body);
    }

    @Test
    void updateGlobalItemEndToEnd() {
        UpdateGlobalItemRequest req = UpdateGlobalItemRequest.builder()
                .globalItemId(2800146127L)
                .globalItemName("new name")
                .build();
        ShopeeApiResponse<UpdateGlobalItemResult> resp =
                api().updateGlobalItem(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(2800146127L), resp.requireData().getGlobalItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/update_global_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_item_id\":2800146127"), c.body);
        assertTrue(c.body.contains("\"global_item_name\":\"new name\""), c.body);
    }

    @Test
    void deleteGlobalItemEndToEnd() {
        DeleteGlobalItemRequest req =
                DeleteGlobalItemRequest.builder().globalItemId(2800146127L).build();
        ShopeeApiResponse<DeleteGlobalItemResult> resp =
                api().deleteGlobalItem(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        DeleteGlobalItemResult data = resp.requireData();
        assertEquals(1, data.getFailureDeleteItem().size());
        assertEquals(Integer.valueOf(14599),
                data.getFailureDeleteItem().get(0).getShopId());
        assertEquals(Integer.valueOf(20001863),
                data.getFailureDeleteItem().get(0).getItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/delete_global_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_item_id\":2800146127"), c.body);
    }

    // ------------------------------------------------------------------
    // global model / tier variation
    // ------------------------------------------------------------------

    @Test
    void addGlobalModelEndToEnd() {
        GlobalModelEntry model = new GlobalModelEntry();
        model.setGlobalModelSku("model sku 1");
        AddGlobalModelRequest req = AddGlobalModelRequest.builder()
                .globalItemId(2800146127L)
                .globalModel(Collections.singletonList(model))
                .build();
        ShopeeApiResponse<Void> resp =
                api().addGlobalModel(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/add_global_model", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_item_id\":2800146127"), c.body);
        assertTrue(c.body.contains("\"global_model_sku\":\"model sku 1\""), c.body);
    }

    @Test
    void updateGlobalModelEndToEnd() {
        UpdateGlobalModelRequest.UpdateGlobalModelEntry entry =
                new UpdateGlobalModelRequest.UpdateGlobalModelEntry();
        entry.setGlobalModelId(2000449065L);
        UpdateGlobalModelRequest req = UpdateGlobalModelRequest.builder()
                .globalItemId(2800146127L)
                .globalModel(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<Void> resp =
                api().updateGlobalModel(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/update_global_model", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_model_id\":2000449065"), c.body);
    }

    @Test
    void deleteGlobalModelEndToEnd() {
        DeleteGlobalModelRequest req = DeleteGlobalModelRequest.builder()
                .globalItemId(2800146127L)
                .globalModelId(2000278746L)
                .build();
        ShopeeApiResponse<DeleteGlobalModelResult> resp =
                api().deleteGlobalModel(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        DeleteGlobalModelResult data = resp.requireData();
        assertEquals(Long.valueOf(2000278746L), data.getGlobalModelId());
        assertTrue(data.getFailures().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/delete_global_model", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_model_id\":2000278746"), c.body);
    }

    @Test
    void getGlobalModelListEndToEnd() {
        GetGlobalModelListRequest req =
                GetGlobalModelListRequest.builder().globalItemId(2000449065L).build();
        ShopeeApiResponse<GetGlobalModelListResult> resp =
                api().getGlobalModelList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetGlobalModelListResult data = resp.requireData();
        assertEquals(2, data.getTierVariation().size());
        assertEquals("tier name 1", data.getTierVariation().get(0).getName());
        assertEquals(2, data.getTierVariation().get(0).getOptionList().size());
        assertEquals("c54265d475b85e00ffb2404585e32b6f",
                data.getTierVariation().get(0).getOptionList().get(0)
                        .getImage().getImageId());
        assertEquals(4, data.getGlobalModel().size());
        GetGlobalModelListResult.GlobalModelEntry model = data.getGlobalModel().get(0);
        assertEquals(Long.valueOf(2000449065L), model.getGlobalModelId());
        assertEquals("model sku", model.getGlobalModelSku());
        assertEquals(Arrays.asList(0, 0), model.getTierIndex());
        assertEquals(Float.valueOf(100.5f), model.getPriceInfo().getOriginalPrice());
        assertEquals("1020", model.getStockInfo().get(0).getStockLocationId());
        assertEquals(Integer.valueOf(10), model.getStockInfo().get(0).getCurrentStock());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_global_model_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2000449065", q.get("global_item_id"));
    }

    @Test
    void initTierVariationEndToEnd() {
        GlobalModelEntry m1 = new GlobalModelEntry();
        m1.setGlobalModelSku("sku 1");
        GlobalModelEntry m2 = new GlobalModelEntry();
        m2.setGlobalModelSku("sku 2");
        InitTierVariationRequest req = InitTierVariationRequest.builder()
                .globalItemId(2800146127L)
                .globalModel(Arrays.asList(m1, m2))
                .build();
        ShopeeApiResponse<Void> resp =
                api().initTierVariation(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/init_tier_variation", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_model_sku\":\"sku 1\""), c.body);
        assertTrue(c.body.contains("\"global_model_sku\":\"sku 2\""), c.body);
    }

    @Test
    void updateTierVariationEndToEnd() {
        UpdateTierVariationRequest.ModelTierEntry tier =
                new UpdateTierVariationRequest.ModelTierEntry();
        tier.setModelId(2000449065L);
        tier.setTierIndex(0);
        UpdateTierVariationRequest req = UpdateTierVariationRequest.builder()
                .globalItemId(2800146127L)
                .modelList(Collections.singletonList(tier))
                .build();
        ShopeeApiResponse<Void> resp =
                api().updateTierVariation(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/update_tier_variation", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"model_id\":2000449065"), c.body);
        assertTrue(c.body.contains("\"tier_index\":0"), c.body);
    }

    // ------------------------------------------------------------------
    // item queries
    // ------------------------------------------------------------------

    @Test
    void getGlobalItemLimitEndToEnd() {
        GetGlobalItemLimitRequest req =
                GetGlobalItemLimitRequest.builder().categoryId(100087L).build();
        ShopeeApiResponse<GetGlobalItemLimitResult> resp =
                api().getGlobalItemLimit(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetGlobalItemLimitResult data = resp.requireData();
        assertEquals(Float.valueOf(99999.9f), data.getPriceLimit().getMaxLimit());
        assertEquals(Long.valueOf(9999999L), data.getStockLimit().getMaxLimit());
        assertEquals(Long.valueOf(255L),
                data.getGlobalItemNameLengthLimit().getMaxLimit());
        assertEquals(Float.valueOf(2f), data.getTextLengthMultiplier());
        assertEquals(Integer.valueOf(30),
                data.getExtendedDescriptionLimit().getDescriptionImageNumMax());
        assertEquals(Long.valueOf(30L), data.getDtsLimit()
                .getDaysToShipRangeList().get(0).getMaxLimit());
        assertTrue(data.getWeightLimit().getWeightMandatory());
        assertFalse(data.getDimensionLimit().getDimensionMandatory());
        assertTrue(data.getSizeChartLimit().getSupportImageSizeChart());
        assertTrue(data.getSizeChartLimit().getSupportTemplateSizeChart());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_global_item_limit", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("100087", q.get("category_id"));
    }

    @Test
    void getGlobalItemListEndToEnd() {
        GetGlobalItemListRequest req = GetGlobalItemListRequest.builder()
                .pageSize(20)
                .updateTimeFrom(1608960000L)
                .updateTimeTo(1608967817L)
                .build();
        ShopeeApiResponse<GetGlobalItemListResult> resp =
                api().getGlobalItemList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetGlobalItemListResult data = resp.requireData();
        assertEquals(Integer.valueOf(826), data.getTotalCount());
        assertTrue(data.getHasNextPage());
        assertEquals("AAAAFA==", data.getOffset());
        assertEquals(10, data.getGlobalItemList().size());
        assertEquals(Long.valueOf(2300146833L),
                data.getGlobalItemList().get(0).getGlobalItemId());
        assertEquals(Long.valueOf(1608967817L),
                data.getGlobalItemList().get(0).getUpdateTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_global_item_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("20", q.get("page_size"));
        assertEquals("1608960000", q.get("update_time_from"));
        assertEquals("1608967817", q.get("update_time_to"));
    }

    @Test
    void getGlobalItemInfoEndToEnd() {
        GetGlobalItemInfoRequest req = GetGlobalItemInfoRequest.builder()
                .globalItemIdList(Arrays.asList(2700141503L, 2700141501L))
                .build();
        ShopeeApiResponse<GetGlobalItemInfoResult> resp =
                api().getGlobalItemInfo(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetGlobalItemInfoResult data = resp.requireData();
        assertEquals(10, data.getGlobalItemList().size());
        GetGlobalItemInfoResult.GlobalItemEntry first =
                data.getGlobalItemList().get(0);
        assertEquals(Long.valueOf(2700141503L), first.getGlobalItemId());
        assertEquals("MY OLD NEW two tier model item 5", first.getGlobalItemName());
        assertEquals(Integer.valueOf(1), first.getGlobalItemStatus());
        assertEquals("1", first.getWeight());
        assertEquals(Integer.valueOf(2), first.getPreOrder().getDaysToShip());
        assertEquals(3, first.getImage().getImageIdList().size());
        assertEquals("NEW", first.getCondition());
        assertTrue(first.getHasModel());
        GetGlobalItemInfoResult.GlobalItemEntry third =
                data.getGlobalItemList().get(2);
        assertEquals("KRZ", third.getStockInfo().get(0).getStockLocationId());
        assertEquals(Integer.valueOf(44), third.getStockInfo().get(0).getNormalStock());
        assertEquals("auto", third.getPriceInfo().get(0).getSipItemPriceSource());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_global_item_info", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2700141503,2700141501", q.get("global_item_id_list"));
    }

    @Test
    void getGlobalItemIdEndToEnd() {
        GetGlobalItemIdRequest req = GetGlobalItemIdRequest.builder()
                .shopId(1000567L)
                .itemIdList(Collections.singletonList(123L))
                .build();
        ShopeeApiResponse<GetGlobalItemIdResult> resp =
                api().getGlobalItemId(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetGlobalItemIdResult data = resp.requireData();
        assertEquals(1, data.getItemIdMap().size());
        assertEquals(Long.valueOf(123L), data.getItemIdMap().get(0).getItemId());
        assertEquals(Long.valueOf(456L),
                data.getItemIdMap().get(0).getGlobalItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_global_item_id", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1000567", q.get("shop_id"));
        assertEquals("123", q.get("item_id_list"));
    }

    // ------------------------------------------------------------------
    // publish tasks
    // ------------------------------------------------------------------

    @Test
    void createPublishTaskEndToEnd() {
        CreatePublishTaskRequest req = CreatePublishTaskRequest.builder()
                .globalItemId(2800146127L)
                .shopId(1000567)
                .shopRegion("TW")
                .build();
        ShopeeApiResponse<CreatePublishTaskResult> resp =
                api().createPublishTask(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(202011300000012008L),
                resp.requireData().getPublishTaskId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/create_publish_task", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_item_id\":2800146127"), c.body);
        assertTrue(c.body.contains("\"shop_id\":1000567"), c.body);
        assertTrue(c.body.contains("\"shop_region\":\"TW\""), c.body);
    }

    @Test
    void getPublishableShopEndToEnd() {
        GetPublishableShopRequest req = GetPublishableShopRequest.builder()
                .globalItemId(2800146127L)
                .shopIdList(Collections.singletonList(1000567L))
                .build();
        ShopeeApiResponse<GetPublishableShopResult> resp =
                api().getPublishableShop(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetPublishableShopResult data = resp.requireData();
        assertEquals(1, data.getPublishableShop().size());
        assertEquals(Integer.valueOf(1000567),
                data.getPublishableShop().get(0).getShopId());
        assertEquals("TW", data.getPublishableShop().get(0).getShopRegion());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_publishable_shop", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2800146127", q.get("global_item_id"));
        assertEquals("1000567", q.get("shop_id_list"));
    }

    @Test
    void getPublishTaskResultEndToEnd() {
        GetPublishTaskResultRequest req = GetPublishTaskResultRequest.builder()
                .publishTaskId(202011300000012000L)
                .build();
        ShopeeApiResponse<GetPublishTaskResultResult> resp =
                api().getPublishTaskResult(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetPublishTaskResultResult data = resp.requireData();
        assertEquals("success", data.getPublishStatus());
        assertEquals("TW", data.getSuccess().getRegion());
        assertEquals("13349", data.getSuccess().getShopId());
        assertEquals("1099283", data.getSuccess().getItemId());
        assertNull(data.getFailed());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_publish_task_result", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("202011300000012000", q.get("publish_task_id"));
    }

    @Test
    void getPublishedListEndToEnd() {
        GetPublishedListRequest req = GetPublishedListRequest.builder()
                .globalItemId(2800146127L)
                .shopIdList(Collections.singletonList(1000567L))
                .build();
        ShopeeApiResponse<GetPublishedListResult> resp =
                api().getPublishedList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetPublishedListResult data = resp.requireData();
        assertEquals(1, data.getPublishedItem().size());
        GetPublishedListResult.PublishedItemEntry first =
                data.getPublishedItem().get(0);
        assertEquals(Integer.valueOf(1000567), first.getShopId());
        assertEquals("TW", first.getShopRegion());
        assertEquals(Integer.valueOf(1899023), first.getItemId());
        assertEquals(Integer.valueOf(1), first.getItemStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_published_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2800146127", q.get("global_item_id"));
    }

    // ------------------------------------------------------------------
    // price / stock / sync / size chart image
    // ------------------------------------------------------------------

    @Test
    void updatePriceEndToEnd() {
        UpdatePriceRequest.PriceEntry price = new UpdatePriceRequest.PriceEntry();
        price.setGlobalModelId(2000449065L);
        price.setOriginalPrice(99.5f);
        UpdatePriceRequest req = UpdatePriceRequest.builder()
                .globalItemId(2800146127L)
                .priceList(Collections.singletonList(price))
                .build();
        ShopeeApiResponse<Void> resp =
                api().updatePrice(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/update_price", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_model_id\":2000449065"), c.body);
        assertTrue(c.body.contains("\"original_price\":99.5"), c.body);
    }

    @Test
    void updateStockEndToEnd() {
        SellerStockEntry stock = new SellerStockEntry();
        stock.setLocationId("KRZ");
        stock.setStock(44);
        UpdateStockRequest.ModelStockEntry entry =
                new UpdateStockRequest.ModelStockEntry();
        entry.setGlobalModelId(2000449065L);
        entry.setSellerStock(Collections.singletonList(stock));
        UpdateStockRequest req = UpdateStockRequest.builder()
                .globalItemId(2800146127L)
                .stockList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<Void> resp =
                api().updateStock(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/update_stock", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"global_model_id\":2000449065"), c.body);
        assertTrue(c.body.contains("\"location_id\":\"KRZ\""), c.body);
        assertTrue(c.body.contains("\"stock\":44"), c.body);
    }

    @Test
    void setSyncFieldEndToEnd() {
        SetSyncFieldRequest.ShopSyncEntry entry =
                new SetSyncFieldRequest.ShopSyncEntry();
        entry.setShopId(1000567);
        entry.setShopRegion("TW");
        entry.setPrice(Boolean.TRUE);
        SetSyncFieldRequest req = SetSyncFieldRequest.builder()
                .shopSyncList(Collections.singletonList(entry))
                .build();
        ShopeeApiResponse<Void> resp =
                api().setSyncField(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/set_sync_field", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"shop_id\":1000567"), c.body);
        assertTrue(c.body.contains("\"shop_region\":\"TW\""), c.body);
        assertTrue(c.body.contains("\"price\":true"), c.body);
    }

    @Test
    void updateSizeChartEndToEnd() {
        UpdateSizeChartRequest req = UpdateSizeChartRequest.builder()
                .globalItemId(2800146127L)
                .sizeChart("https://cf.shopee.sg/file/abc123")
                .build();
        ShopeeApiResponse<Void> resp =
                api().updateSizeChart(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/global_product/update_size_chart", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains(
                "\"size_chart\":\"https://cf.shopee.sg/file/abc123\""), c.body);
    }

    // ------------------------------------------------------------------
    // catalogs: category / attribute / brand
    // ------------------------------------------------------------------

    @Test
    void getCategoryEndToEnd() {
        GetCategoryRequest req = GetCategoryRequest.builder().language("en").build();
        ShopeeApiResponse<GetCategoryResult> resp =
                api().getCategory(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetCategoryResult data = resp.requireData();
        assertEquals(1, data.getCategoryList().size());
        GetCategoryResult.CategoryEntry first = data.getCategoryList().get(0);
        assertEquals(Integer.valueOf(123), first.getCategoryId());
        assertEquals(Integer.valueOf(456), first.getParentCategoryId());
        assertEquals("aaa", first.getOriginalCategoryName());
        assertEquals("bbb", first.getDisplayCategoryName());
        assertFalse(first.getHasChildren());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_category", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("en", q.get("language"));
    }

    @Test
    void getAttributeTreeEndToEnd() {
        GetAttributeTreeRequest req = GetAttributeTreeRequest.builder()
                .categoryIdList(Arrays.asList(100087L, 100088L))
                .language("en")
                .build();
        ShopeeApiResponse<GetAttributeTreeResult> resp =
                api().getAttributeTree(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetAttributeTreeResult data = resp.requireData();
        assertEquals(1, data.getList().size());
        GetAttributeTreeResult.CategoryEntry cat = data.getList().get(0);
        assertEquals(Long.valueOf(0L), cat.getCategoryId());
        GetAttributeTreeResult.AttributeTreeEntry attr =
                cat.getAttributeTree().get(0);
        assertEquals(Long.valueOf(0L), attr.getAttributeId());
        assertEquals("-", attr.getName());
        assertEquals(1, attr.getAttributeValueList().size());
        assertEquals(Long.valueOf(0L),
                attr.getAttributeValueList().get(0).getValueId());
        assertEquals(1,
                attr.getAttributeValueList().get(0).getChildAttributeList().size());
        assertEquals(Integer.valueOf(0),
                attr.getAttributeInfo().getMaxValueCount());
        assertEquals("-", attr.getMultiLang().get(0).getLanguage());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_attribute_tree", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("100087,100088", q.get("category_id_list"));
        assertEquals("en", q.get("language"));
    }

    @Test
    void getBrandListEndToEnd() {
        GetBrandListRequest req = GetBrandListRequest.builder()
                .offset(0)
                .pageSize(10)
                .categoryId(1000734L)
                .status(1)
                .build();
        ShopeeApiResponse<GetBrandListResult> resp =
                api().getBrandList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetBrandListResult data = resp.requireData();
        assertEquals(1, data.getBrandList().size());
        GetBrandListResult.BrandEntry brand = data.getBrandList().get(0);
        assertEquals(Long.valueOf(2500139861L), brand.getBrandId());
        assertEquals("nike", brand.getOriginalBrandName());
        assertEquals("nike", brand.getDisplayBrandName());
        assertTrue(data.getHasNextPage());
        assertEquals(Integer.valueOf(10), data.getNextOffset());
        assertFalse(data.getIsMandatory());
        assertEquals("TEXT_FILED", data.getInputType());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_brand_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals("1000734", q.get("category_id"));
        assertEquals("1", q.get("status"));
    }

    // ------------------------------------------------------------------
    // size charts / variations / attribute search
    // ------------------------------------------------------------------

    @Test
    void supportSizeChartEndToEnd() {
        SupportSizeChartRequest req =
                SupportSizeChartRequest.builder().categoryId(100087L).build();
        ShopeeApiResponse<SupportSizeChartResult> resp =
                api().supportSizeChart(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertTrue(resp.requireData().getSupportSizeChart());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/support_size_chart", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("100087", q.get("category_id"));
    }

    @Test
    void getSizeChartDetailEndToEnd() {
        GetSizeChartDetailRequest req = GetSizeChartDetailRequest.builder()
                .sizeChartId(700024639)
                .language("en")
                .build();
        ShopeeApiResponse<GetSizeChartDetailResult> resp =
                api().getSizeChartDetail(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetSizeChartDetailResult data = resp.requireData();
        assertEquals(Integer.valueOf(700024639), data.getSizeChartId());
        assertEquals("testtestt", data.getSizeChartName());
        List<GetSizeChartDetailResult.SizeChartTableEntry.ColumnEntry> columns =
                data.getSizeChartTable().getColumnList();
        assertEquals(3, columns.size());
        GetSizeChartDetailResult.SizeChartTableEntry.MeasurementEntry m0 =
                columns.get(0).getMeasurement();
        assertEquals("test single input number", m0.getDisplayName());
        assertEquals("Input Single Number", m0.getInputType());
        assertEquals("cm", m0.getUnit());
        assertEquals(Float.valueOf(1f),
                columns.get(0).getMeasurementValueList().get(0).getValue());
        GetSizeChartDetailResult.SizeChartTableEntry.MeasurementValueEntry m10 =
                columns.get(1).getMeasurementValueList().get(0);
        assertEquals(Float.valueOf(12f), m10.getMinValue());
        assertEquals(Float.valueOf(13f), m10.getMaxValue());
        assertNull(m10.getValue());
        assertEquals("01s", columns.get(2).getMeasurementValueList().get(0).getOption());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_size_chart_detail", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("700024639", q.get("size_chart_id"));
        assertEquals("en", q.get("language"));
    }

    @Test
    void getSizeChartListEndToEnd() {
        GetSizeChartListRequest req = GetSizeChartListRequest.builder()
                .categoryId(100087L)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetSizeChartListResult> resp =
                api().getSizeChartList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetSizeChartListResult data = resp.requireData();
        assertEquals(3, data.getSizeChartList().size());
        assertEquals(Integer.valueOf(700024641),
                data.getSizeChartList().get(0).getSizeChartId());
        assertEquals(Integer.valueOf(3), data.getTotalCount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_size_chart_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("100087", q.get("category_id"));
        assertEquals("10", q.get("page_size"));
    }

    @Test
    void getVariationsEndToEnd() {
        GetVariationsRequest req =
                GetVariationsRequest.builder().categoryId(100087L).build();
        ShopeeApiResponse<GetVariationsResult> resp =
                api().getVariations(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        // The result lives in the "data" envelope of this endpoint.
        GetVariationsResult data = resp.requireData();
        assertEquals(4, data.getStandardiseVariationList().size());
        GetVariationsResult.VariationEntry first =
                data.getStandardiseVariationList().get(0);
        assertEquals(Long.valueOf(101054L), first.getVariationId());
        assertEquals("颜色", first.getVariationName());
        GetVariationsResult.VariationEntry.VariationGroupEntry group =
                first.getVariationGroupList().get(0);
        assertEquals(Long.valueOf(849982774362112L), group.getVariationGroupId());
        assertEquals("组别 1", group.getVariationGroupName());
        assertEquals(Long.valueOf(6245L),
                group.getVariationOptionList().get(0).getVariationOptionId());
        assertEquals("color-Green",
                group.getVariationOptionList().get(0).getVariationOptionName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_variations", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("100087", q.get("category_id"));
    }

    @Test
    void searchGlobalAttributeValueListEndToEnd() {
        SearchGlobalAttributeValueListRequest req =
                SearchGlobalAttributeValueListRequest.builder()
                        .attributeId(123)
                        .valueName("Red")
                        .limit(20L)
                        .build();
        ShopeeApiResponse<SearchGlobalAttributeValueListResult> resp =
                api().searchGlobalAttributeValueList(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        SearchGlobalAttributeValueListResult data = resp.requireData();
        assertEquals(2, data.getValueList().size());
        assertEquals(Long.valueOf(38173L), data.getValueList().get(0).getValueId());
        assertEquals("Red", data.getValueList().get(0).getValueName());
        assertEquals(Long.valueOf(38174L), data.getValueList().get(1).getValueId());
        assertEquals(Long.valueOf(0L), data.getPageInfo().getCursor());
        assertTrue(data.getPageInfo().getHasNext());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals(
                "/api/v2/global_product/search_global_attribute_value_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"attribute_id\":123"), c.body);
        assertTrue(c.body.contains("\"value_name\":\"Red\""), c.body);
        assertTrue(c.body.contains("\"limit\":20"), c.body);
    }

    // ------------------------------------------------------------------
    // local rate / recommendation / shop publishable status
    // ------------------------------------------------------------------

    @Test
    void getLocalAdjustmentRateEndToEnd() {
        GetLocalAdjustmentRateRequest req =
                GetLocalAdjustmentRateRequest.builder().shopId(1000567L).build();
        ShopeeApiResponse<GetLocalAdjustmentRateResult> resp =
                api().getLocalAdjustmentRate(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Float.valueOf(1.2f),
                resp.requireData().getLocalAdjustmentRate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_local_adjustment_rate", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1000567", q.get("shop_id"));
    }

    @Test
    void categoryRecommendEndToEnd() {
        CategoryRecommendRequest req = CategoryRecommendRequest.builder()
                .globalItemName("iphone 15 case")
                .build();
        ShopeeApiResponse<CategoryRecommendResult> resp =
                api().categoryRecommend(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Arrays.asList(1000734, 1000382, 100093),
                resp.requireData().getCategoryId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/category_recommend", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("iphone 15 case", q.get("global_item_name"));
    }

    @Test
    void getRecommendAttributeEndToEnd() {
        GetRecommendAttributeRequest req = GetRecommendAttributeRequest.builder()
                .globalItemName("iphone 15 case")
                .categoryId(1000734L)
                .build();
        ShopeeApiResponse<GetRecommendAttributeResult> resp =
                api().getRecommendAttribute(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetRecommendAttributeResult data = resp.requireData();
        assertEquals(1, data.getAttributeList().size());
        assertEquals(Long.valueOf(123L),
                data.getAttributeList().get(0).getAttributeId());
        assertEquals(Long.valueOf(1234L), data.getAttributeList().get(0)
                .getAttributeValueList().get(0).getValueId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_recommend_attribute", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("iphone 15 case", q.get("global_item_name"));
        assertEquals("1000734", q.get("category_id"));
    }

    @Test
    void getShopPublishableStatusEndToEnd() {
        GetShopPublishableStatusRequest req =
                GetShopPublishableStatusRequest.builder()
                        .globalItemId(2800146127L)
                        .offset(0)
                        .pageSize(10)
                        .build();
        ShopeeApiResponse<GetShopPublishableStatusResult> resp =
                api().getShopPublishableStatus(req, MERCHANT_ID, MERCHANT_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopPublishableStatusResult data = resp.requireData();
        assertEquals(2, data.getShopPublishableStatusList().size());
        GetShopPublishableStatusResult.ShopPublishableStatusEntry first =
                data.getShopPublishableStatusList().get(0);
        assertEquals("MY", first.getRegion());
        assertEquals(Integer.valueOf(221367014), first.getShopId());
        assertFalse(first.getShopPublishableStatus());
        assertEquals("The shop is Affiliate Shop", first.getUnpublishableReason());
        assertTrue(data.getHasNextPage());
        assertEquals(Integer.valueOf(4), data.getNextOffset());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/global_product/get_shop_publishable_status", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2800146127", q.get("global_item_id"));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
    }

    // ------------------------------------------------------------------
    // registry overloads
    // ------------------------------------------------------------------

    @Test
    void merchantIdOverloadResolvesFromRegistry() {
        GetLocalAdjustmentRateRequest req =
                GetLocalAdjustmentRateRequest.builder().shopId(1000567L).build();
        ShopeeApiResponse<GetLocalAdjustmentRateResult> resp =
                registryApi().getLocalAdjustmentRate(req, MERCHANT_ID);

        assertTrue(resp.isSuccess());
        assertEquals(Float.valueOf(1.2f),
                resp.requireData().getLocalAdjustmentRate());
        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void merchantAliasOverloadResolvesFromRegistry() {
        GetCategoryRequest req = GetCategoryRequest.builder().build();
        ShopeeApiResponse<GetCategoryResult> resp =
                registryApi().getCategory(req, "merchant-main");

        assertTrue(resp.isSuccess());
        assertEquals(1, resp.requireData().getCategoryList().size());
        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownMerchantAliasFails() {
        GetCategoryRequest req = GetCategoryRequest.builder().build();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getCategory(req, "no-such-merchant"));
        assertTrue(e.getMessage().contains("no-such-merchant"), e.getMessage());
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void addGlobalItemValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> AddGlobalItemRequest.builder().globalItemName("x").build());
        assertEquals("categoryId is required", e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> AddGlobalItemRequest.builder()
                        .categoryId(1L)
                        .globalItemName("x")
                        .description("d")
                        .originalPrice(1f)
                        .weight(1f)
                        .condition("NEW")
                        .build());
        assertEquals("preOrder with daysToShip is required", e2.getMessage());

        IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class,
                () -> AddGlobalItemRequest.builder()
                        .categoryId(1L)
                        .globalItemName("x")
                        .description("d")
                        .originalPrice(1f)
                        .weight(1f)
                        .preOrder(new PreOrderEntry(1))
                        .condition("NEW")
                        .videoUploadId(Arrays.asList("a", "b"))
                        .build());
        assertEquals("videoUploadId accepts at most one id", e3.getMessage());
    }

    @Test
    void getGlobalItemListPageSizeValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetGlobalItemListRequest.builder().build());
        assertEquals("pageSize is required", e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> GetGlobalItemListRequest.builder().pageSize(51).build());
        assertEquals("pageSize must be at most 50", e2.getMessage());
    }

    @Test
    void getGlobalItemInfoSizeValidation() {
        List<Long> ids = new ArrayList<Long>();
        for (long i = 0; i < 21; i++) {
            ids.add(i);
        }
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetGlobalItemInfoRequest.builder().globalItemIdList(ids).build());
        assertEquals("globalItemIdList accepts at most 20 ids", e.getMessage());
    }

    @Test
    void getBrandListValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetBrandListRequest.builder()
                        .offset(0).pageSize(10).categoryId(1L).status(5).build());
        assertTrue(e.getMessage().startsWith("status must be one of"), e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> GetBrandListRequest.builder()
                        .offset(0).pageSize(101).categoryId(1L).status(1).build());
        assertEquals("pageSize must be at most 100", e2.getMessage());
    }

    @Test
    void getAttributeTreeSizeValidation() {
        List<Long> ids = new ArrayList<Long>();
        for (long i = 0; i < 21; i++) {
            ids.add(i);
        }
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetAttributeTreeRequest.builder().categoryIdList(ids).build());
        assertEquals("categoryIdList accepts at most 20 ids", e.getMessage());
    }

    @Test
    void getGlobalItemIdValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetGlobalItemIdRequest.builder()
                        .itemIdList(Collections.singletonList(1L)).build());
        assertEquals("shopId is required", e.getMessage());
    }

    @Test
    void searchGlobalAttributeValueListLimitValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> SearchGlobalAttributeValueListRequest.builder()
                        .attributeId(1).limit(101L).build());
        assertEquals("limit must be at most 100", e.getMessage());
    }

    @Test
    void updatePriceEntryValidation() {
        UpdatePriceRequest.PriceEntry price = new UpdatePriceRequest.PriceEntry();
        price.setGlobalModelId(1L);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> UpdatePriceRequest.builder()
                        .globalItemId(1L)
                        .priceList(Collections.singletonList(price))
                        .build());
        assertEquals(
                "each priceList entry needs globalModelId and originalPrice",
                e.getMessage());
    }

    @Test
    void setSyncFieldEntryValidation() {
        SetSyncFieldRequest.ShopSyncEntry entry =
                new SetSyncFieldRequest.ShopSyncEntry();
        entry.setShopId(1);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> SetSyncFieldRequest.builder()
                        .shopSyncList(Collections.singletonList(entry))
                        .build());
        assertEquals(
                "each shopSyncList entry needs shopId and shopRegion",
                e.getMessage());
    }

    @Test
    void getShopPublishableStatusOffsetValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetShopPublishableStatusRequest.builder()
                        .globalItemId(1L).offset(-1).build());
        assertEquals("offset must be >= 0", e.getMessage());
    }

    @Test
    void updateSizeChartValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> UpdateSizeChartRequest.builder().globalItemId(1L).build());
        assertEquals("sizeChart is required", e.getMessage());
    }

    @Test
    void deleteGlobalModelValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> DeleteGlobalModelRequest.builder().globalItemId(1L).build());
        assertEquals("globalModelId is required", e.getMessage());
    }
}
