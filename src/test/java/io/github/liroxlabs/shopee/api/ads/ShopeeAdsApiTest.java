package io.github.liroxlabs.shopee.api.ads;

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

import io.github.liroxlabs.shopee.api.ads.model.request.CreateGmsProductCampaignRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.CreateManualProductAdsRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.EditGmsItemProductCampaignRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.EditGmsProductCampaignRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.EditManualProductAdKeywordsRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.EditManualProductAdsRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetAllCpcAdsDailyPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetAllCpcAdsHourlyPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetCreateProductAdBudgetSuggestionRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetGmsCampaignPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetGmsItemPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductCampaignDailyPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductCampaignHourlyPerformanceRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductLevelCampaignIdListRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductLevelCampaignSettingInfoRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetProductRecommendedRoiTargetRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.GetRecommendedKeywordListRequest;
import io.github.liroxlabs.shopee.api.ads.model.request.ListGmsUserDeletedItemRequest;
import io.github.liroxlabs.shopee.api.ads.model.response.AdsCampaignIdEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.CheckCreateGmsProductCampaignEligibilityResult;
import io.github.liroxlabs.shopee.api.ads.model.response.CpcAdsDailyMetricsEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.CpcAdsHourlyMetricsEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.CreateGmsProductCampaignResult;
import io.github.liroxlabs.shopee.api.ads.model.response.EditGmsItemProductCampaignResult;
import io.github.liroxlabs.shopee.api.ads.model.response.EditGmsProductCampaignResult;
import io.github.liroxlabs.shopee.api.ads.model.response.EditManualProductAdKeywordsResultEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.GetAdsFacilShopRateResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetCreateProductAdBudgetSuggestionResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetGmsCampaignPerformanceResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetGmsItemPerformanceResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetProductLevelCampaignIdListResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetProductLevelCampaignSettingInfoResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetProductRecommendedRoiTargetResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetRecommendedKeywordListResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetShopToggleInfoResult;
import io.github.liroxlabs.shopee.api.ads.model.response.GetTotalBalanceResult;
import io.github.liroxlabs.shopee.api.ads.model.response.ListGmsUserDeletedItemResult;
import io.github.liroxlabs.shopee.api.ads.model.response.ProductCampaignPerformanceEntry;
import io.github.liroxlabs.shopee.api.ads.model.response.RecommendedItemEntry;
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
 * End-to-end tests of the Ads (v2.ads.*) module against a local
 * {@link HttpServer}. Fixtures come from the official doc samples in
 * {@link AdsFixtures}.
 *
 * <p>These endpoints are shop scoped: the common parameters carry a
 * {@code shop_id} (1001094).
 */
class ShopeeAdsApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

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
        cannedBodies.put("/api/v2/ads/check_create_gms_product_campaign_eligibility",
                AdsFixtures.CHECK_CREATE_GMS_PRODUCT_CAMPAIGN_ELIGIBILITY_OK);
        cannedBodies.put("/api/v2/ads/create_gms_product_campaign",
                AdsFixtures.CREATE_GMS_PRODUCT_CAMPAIGN_OK);
        cannedBodies.put("/api/v2/ads/create_manual_product_ads",
                AdsFixtures.CREATE_MANUAL_PRODUCT_ADS_OK);
        cannedBodies.put("/api/v2/ads/edit_gms_item_product_campaign",
                AdsFixtures.EDIT_GMS_ITEM_PRODUCT_CAMPAIGN_OK);
        cannedBodies.put("/api/v2/ads/edit_gms_product_campaign",
                AdsFixtures.EDIT_GMS_PRODUCT_CAMPAIGN_OK);
        cannedBodies.put("/api/v2/ads/edit_manual_product_ad_keywords",
                AdsFixtures.EDIT_MANUAL_PRODUCT_AD_KEYWORDS_OK);
        cannedBodies.put("/api/v2/ads/edit_manual_product_ads",
                AdsFixtures.EDIT_MANUAL_PRODUCT_ADS_OK);
        cannedBodies.put("/api/v2/ads/get_ads_facil_shop_rate",
                AdsFixtures.GET_ADS_FACIL_SHOP_RATE_OK);
        cannedBodies.put("/api/v2/ads/get_all_cpc_ads_daily_performance",
                AdsFixtures.GET_ALL_CPC_ADS_DAILY_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ads/get_all_cpc_ads_hourly_performance",
                AdsFixtures.GET_ALL_CPC_ADS_HOURLY_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ads/get_create_product_ad_budget_suggestion",
                AdsFixtures.GET_CREATE_PRODUCT_AD_BUDGET_SUGGESTION_OK);
        cannedBodies.put("/api/v2/ads/get_gms_campaign_performance",
                AdsFixtures.GET_GMS_CAMPAIGN_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ads/get_gms_item_performance",
                AdsFixtures.GET_GMS_ITEM_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ads/get_product_campaign_daily_performance",
                AdsFixtures.GET_PRODUCT_CAMPAIGN_DAILY_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ads/get_product_campaign_hourly_performance",
                AdsFixtures.GET_PRODUCT_CAMPAIGN_HOURLY_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/ads/get_product_level_campaign_id_list",
                AdsFixtures.GET_PRODUCT_LEVEL_CAMPAIGN_ID_LIST_OK);
        cannedBodies.put("/api/v2/ads/get_product_level_campaign_setting_info",
                AdsFixtures.GET_PRODUCT_LEVEL_CAMPAIGN_SETTING_INFO_OK);
        cannedBodies.put("/api/v2/ads/get_product_recommended_roi_target",
                AdsFixtures.GET_PRODUCT_RECOMMENDED_ROI_TARGET_OK);
        cannedBodies.put("/api/v2/ads/get_recommended_item_list",
                AdsFixtures.GET_RECOMMENDED_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/ads/get_recommended_keyword_list",
                AdsFixtures.GET_RECOMMENDED_KEYWORD_LIST_OK);
        cannedBodies.put("/api/v2/ads/get_shop_toggle_info",
                AdsFixtures.GET_SHOP_TOGGLE_INFO_OK);
        cannedBodies.put("/api/v2/ads/get_total_balance",
                AdsFixtures.GET_TOTAL_BALANCE_OK);
        cannedBodies.put("/api/v2/ads/list_gms_user_deleted_item",
                AdsFixtures.LIST_GMS_USER_DELETED_ITEM_OK);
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

    private ShopeeAdsApi api() {
        return new ShopeeAdsApi(newClient());
    }

    private ShopeeAdsApi registryApi() {
        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("shop-main", host, SHOP_ID, SHOP_TOKEN))
                .build();
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .registry(registry)
                .build();
        return new ShopeeAdsApi(client);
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
        assertEquals(String.valueOf(SHOP_ID), q.get("shop_id"));
        assertEquals(SHOP_TOKEN, q.get("access_token"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    // ------------------------------------------------------------------
    // ad wallet + recommendations
    // ------------------------------------------------------------------

    @Test
    void getTotalBalanceEndToEnd() {
        ShopeeApiResponse<GetTotalBalanceResult> resp =
                api().getTotalBalance(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetTotalBalanceResult data = resp.requireData();
        assertEquals(Long.valueOf(1689052069L), data.getDataTimestamp());
        assertEquals(Double.valueOf(123.55), data.getTotalBalance());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_total_balance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void getShopToggleInfoEndToEnd() {
        ShopeeApiResponse<GetShopToggleInfoResult> resp =
                api().getShopToggleInfo(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetShopToggleInfoResult data = resp.requireData();
        assertEquals(Long.valueOf(1689052069L), data.getDataTimestamp());
        assertTrue(data.getAutoTopUp());
        assertFalse(data.getCampaignSurge());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_shop_toggle_info", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void getRecommendedKeywordListEndToEnd() {
        GetRecommendedKeywordListRequest req =
                GetRecommendedKeywordListRequest.builder()
                        .itemId(1111)
                        .inputKeyword("keyword")
                        .build();
        ShopeeApiResponse<GetRecommendedKeywordListResult> resp =
                api().getRecommendedKeywordList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetRecommendedKeywordListResult data = resp.requireData();
        assertEquals(Integer.valueOf(1111), data.getItemId());
        assertEquals("keyword", data.getInputKeyword());
        assertEquals(1, data.getSuggestedKeywords().size());
        GetRecommendedKeywordListResult.SuggestedKeywordEntry kw =
                data.getSuggestedKeywords().get(0);
        assertEquals("keyword", kw.getKeyword());
        assertEquals(Integer.valueOf(8), kw.getQualityScore());
        assertEquals(Integer.valueOf(1234), kw.getSearchVolume());
        assertEquals(Double.valueOf(12.34), kw.getSuggestedBid());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_recommended_keyword_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1111", q.get("item_id"));
        assertEquals("keyword", q.get("input_keyword"));
    }

    @Test
    void getRecommendedItemListEndToEnd() {
        ShopeeApiResponse<List<RecommendedItemEntry>> resp =
                api().getRecommendedItemList(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<RecommendedItemEntry> data = resp.requireData();
        assertEquals(1, data.size());
        RecommendedItemEntry item = data.get(0);
        assertEquals(Integer.valueOf(1234), item.getItemId());
        assertEquals(Collections.singletonList("blocked"),
                item.getItemStatusList());
        assertEquals(Collections.singletonList("best selling"),
                item.getSkuTagList());
        assertEquals(Arrays.asList("search ads", "discovery ads"),
                item.getOngoingAdTypeList());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_recommended_item_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void getAdsFacilShopRateEndToEnd() {
        ShopeeApiResponse<GetAdsFacilShopRateResult> resp =
                api().getAdsFacilShopRate(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAdsFacilShopRateResult data = resp.requireData();
        assertEquals(Double.valueOf(5.5), data.getRate());
        assertEquals(Long.valueOf(1689052069L), data.getUpdateAt());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_ads_facil_shop_rate", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    // ------------------------------------------------------------------
    // shop-wide performance
    // ------------------------------------------------------------------

    @Test
    void getAllCpcAdsDailyPerformanceEndToEnd() {
        GetAllCpcAdsDailyPerformanceRequest req =
                GetAllCpcAdsDailyPerformanceRequest.builder()
                        .startDate("17-03-2021")
                        .endDate("18-03-2021")
                        .build();
        ShopeeApiResponse<List<CpcAdsDailyMetricsEntry>> resp =
                api().getAllCpcAdsDailyPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<CpcAdsDailyMetricsEntry> data = resp.requireData();
        assertEquals(1, data.size());
        CpcAdsDailyMetricsEntry day = data.get(0);
        assertEquals("17-03-2021", day.getDate());
        assertEquals(Integer.valueOf(123456), day.getImpression());
        assertEquals(Integer.valueOf(123456), day.getClicks());
        assertEquals(Double.valueOf(1.23), day.getCtr());
        assertEquals(Integer.valueOf(123456), day.getDirectOrder());
        assertEquals(Integer.valueOf(123456), day.getBroadOrder());
        assertEquals(Double.valueOf(1.23), day.getDirectConversions());
        assertEquals(Double.valueOf(1.23), day.getBroadConversions());
        assertEquals(Integer.valueOf(123), day.getDirectItemSold());
        assertEquals(Integer.valueOf(123), day.getBroadItemSold());
        assertEquals(Double.valueOf(1.23), day.getDirectGmv());
        assertEquals(Double.valueOf(1.23), day.getBroadGmv());
        assertEquals(Double.valueOf(1.23), day.getExpense());
        assertEquals(Double.valueOf(1.23), day.getCostPerConversion());
        assertEquals(Double.valueOf(1.23), day.getDirectRoas());
        assertEquals(Double.valueOf(1.23), day.getBroadRoas());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_all_cpc_ads_daily_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("17-03-2021", q.get("start_date"));
        assertEquals("18-03-2021", q.get("end_date"));
    }

    @Test
    void getAllCpcAdsHourlyPerformanceEndToEnd() {
        GetAllCpcAdsHourlyPerformanceRequest req =
                GetAllCpcAdsHourlyPerformanceRequest.builder()
                        .performanceDate("17-03-2021")
                        .build();
        ShopeeApiResponse<List<CpcAdsHourlyMetricsEntry>> resp =
                api().getAllCpcAdsHourlyPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<CpcAdsHourlyMetricsEntry> data = resp.requireData();
        assertEquals(1, data.size());
        CpcAdsHourlyMetricsEntry hour = data.get(0);
        assertEquals(Integer.valueOf(13), hour.getHour());
        assertEquals("17-03-2021", hour.getDate());
        assertEquals(Integer.valueOf(123456), hour.getImpression());
        assertEquals(Double.valueOf(1.23), hour.getBroadRoas());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_all_cpc_ads_hourly_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("17-03-2021", q.get("performance_date"));
    }

    // ------------------------------------------------------------------
    // per-campaign performance
    // ------------------------------------------------------------------

    @Test
    void getProductCampaignDailyPerformanceEndToEnd() {
        GetProductCampaignDailyPerformanceRequest req =
                GetProductCampaignDailyPerformanceRequest.builder()
                        .startDate("17-03-2021")
                        .endDate("19-03-2021")
                        .campaignIdList("11111,22222")
                        .build();
        ShopeeApiResponse<List<ProductCampaignPerformanceEntry>> resp =
                api().getProductCampaignDailyPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<ProductCampaignPerformanceEntry> data = resp.requireData();
        assertEquals(1, data.size());
        ProductCampaignPerformanceEntry shop = data.get(0);
        assertEquals(Long.valueOf(123L), shop.getShopId());
        assertEquals("SG", shop.getRegion());
        assertEquals(1, shop.getCampaignList().size());
        ProductCampaignPerformanceEntry.CampaignEntry campaign =
                shop.getCampaignList().get(0);
        assertEquals(Long.valueOf(12121L), campaign.getCampaignId());
        assertEquals("auto", campaign.getAdType());
        assertEquals("search", campaign.getCampaignPlacement());
        assertEquals("name", campaign.getAdName());
        assertEquals(1, campaign.getMetricsList().size());
        ProductCampaignPerformanceEntry.MetricsEntry metrics =
                campaign.getMetricsList().get(0);
        assertEquals("12-12-2023", metrics.getDate());
        assertNull(metrics.getHour());
        assertEquals(Long.valueOf(111L), metrics.getImpression());
        assertEquals(Long.valueOf(222L), metrics.getClicks());
        assertEquals(Double.valueOf(12.23), metrics.getCtr());
        assertEquals(Double.valueOf(11.22), metrics.getExpense());
        assertEquals(Double.valueOf(1.2), metrics.getBroadGmv());
        assertEquals(Long.valueOf(100L), metrics.getBroadOrder());
        assertEquals(Long.valueOf(200L), metrics.getBroadOrderAmount());
        assertEquals(Double.valueOf(2.3), metrics.getBroadRoi());
        assertEquals(Double.valueOf(3.4), metrics.getBroadCir());
        assertEquals(Double.valueOf(4.5), metrics.getCr());
        assertEquals(Double.valueOf(5.6), metrics.getCpc());
        assertEquals(Long.valueOf(999L), metrics.getDirectOrder());
        assertEquals(Long.valueOf(1111L), metrics.getDirectOrderAmount());
        assertEquals(Double.valueOf(12.23), metrics.getDirectGmv());
        assertEquals(Double.valueOf(23.34), metrics.getDirectRoi());
        assertEquals(Double.valueOf(34.45), metrics.getDirectCir());
        assertEquals(Double.valueOf(45.56), metrics.getDirectCr());
        assertEquals(Double.valueOf(56.67), metrics.getCpdc());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_product_campaign_daily_performance",
                c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("17-03-2021", q.get("start_date"));
        assertEquals("19-03-2021", q.get("end_date"));
        assertEquals("11111,22222", q.get("campaign_id_list"));
    }

    @Test
    void getProductCampaignHourlyPerformanceEndToEnd() {
        GetProductCampaignHourlyPerformanceRequest req =
                GetProductCampaignHourlyPerformanceRequest.builder()
                        .performanceDate("17-07-2024")
                        .campaignIdList("11111,22222")
                        .build();
        ShopeeApiResponse<List<ProductCampaignPerformanceEntry>> resp =
                api().getProductCampaignHourlyPerformance(
                        req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<ProductCampaignPerformanceEntry> data = resp.requireData();
        assertEquals(1, data.size());
        ProductCampaignPerformanceEntry.MetricsEntry metrics =
                data.get(0).getCampaignList().get(0).getMetricsList().get(0);
        assertEquals(Integer.valueOf(14), metrics.getHour());
        assertEquals("12-12-2023", metrics.getDate());
        assertEquals(Long.valueOf(111L), metrics.getImpression());
        assertEquals(Double.valueOf(56.67), metrics.getCpdc());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_product_campaign_hourly_performance",
                c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("17-07-2024", q.get("performance_date"));
        assertEquals("11111,22222", q.get("campaign_id_list"));
    }

    @Test
    void getProductLevelCampaignIdListEndToEnd() {
        GetProductLevelCampaignIdListRequest req =
                GetProductLevelCampaignIdListRequest.builder()
                        .adType("all")
                        .offset(0L)
                        .limit(5000L)
                        .build();
        ShopeeApiResponse<GetProductLevelCampaignIdListResult> resp =
                api().getProductLevelCampaignIdList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetProductLevelCampaignIdListResult data = resp.requireData();
        assertEquals(Long.valueOf(1234L), data.getShopId());
        assertEquals("SG", data.getRegion());
        assertTrue(data.getHasNextPage());
        assertEquals(1, data.getCampaignList().size());
        GetProductLevelCampaignIdListResult.CampaignIdEntry campaign =
                data.getCampaignList().get(0);
        assertEquals("auto", campaign.getAdType());
        assertEquals(Long.valueOf(1234L), campaign.getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_product_level_campaign_id_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("all", q.get("ad_type"));
        assertEquals("0", q.get("offset"));
        assertEquals("5000", q.get("limit"));
    }

    @Test
    void getProductLevelCampaignSettingInfoEndToEnd() {
        GetProductLevelCampaignSettingInfoRequest req =
                GetProductLevelCampaignSettingInfoRequest.builder()
                        .infoTypeList("1,2,3,4")
                        .campaignIdList("11111,22222,33333")
                        .build();
        ShopeeApiResponse<GetProductLevelCampaignSettingInfoResult> resp =
                api().getProductLevelCampaignSettingInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetProductLevelCampaignSettingInfoResult data = resp.requireData();
        assertEquals(Long.valueOf(121212L), data.getShopId());
        assertEquals("SG", data.getRegion());
        assertEquals(1, data.getCampaignList().size());
        GetProductLevelCampaignSettingInfoResult.CampaignSettingEntry campaign =
                data.getCampaignList().get(0);
        assertEquals(Long.valueOf(11111L), campaign.getCampaignId());

        GetProductLevelCampaignSettingInfoResult.CommonInfoEntry common =
                campaign.getCommonInfo();
        assertEquals("auto", common.getAdType());
        assertEquals("name", common.getAdName());
        assertEquals("ongoing", common.getCampaignStatus());
        assertEquals("auto", common.getBiddingMethod());
        assertEquals("all", common.getCampaignPlacement());
        assertEquals(Double.valueOf(12.5), common.getCampaignBudget());
        assertEquals(Long.valueOf(1234567890L),
                common.getCampaignDuration().getStartTime());
        assertEquals(Long.valueOf(0L),
                common.getCampaignDuration().getEndTime());
        assertEquals(Collections.singletonList(1L), common.getItemIdList());

        GetProductLevelCampaignSettingInfoResult.ManualBiddingInfoEntry manual =
                campaign.getManualBiddingInfo();
        assertTrue(manual.getEnhancedCpc());
        GetProductLevelCampaignSettingInfoResult.SelectedKeywordEntry kw =
                manual.getSelectedKeywords().get(0);
        assertEquals("keyword", kw.getKeyword());
        assertEquals("deleted", kw.getStatus());
        assertEquals("exact", kw.getMatchType());
        assertEquals(Double.valueOf(10.5), kw.getBidPricePerClick());
        GetProductLevelCampaignSettingInfoResult.DiscoveryAdsLocationEntry loc =
                manual.getDiscoveryAdsLocations().get(0);
        assertEquals("daily_discover", loc.getLocation());
        assertEquals("active", loc.getStatus());
        assertEquals(Double.valueOf(11.5), loc.getBidPrice());

        GetProductLevelCampaignSettingInfoResult.AutoBiddingInfoEntry auto =
                campaign.getAutoBiddingInfo();
        assertEquals(Double.valueOf(6.5), auto.getRoasTarget());

        GetProductLevelCampaignSettingInfoResult.AutoProductAdsInfoEntry prod =
                campaign.getAutoProductAdsInfo().get(0);
        assertEquals("name1", prod.getProductName());
        assertEquals("learning", prod.getStatus());
        assertEquals(Long.valueOf(1L), prod.getItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_product_level_campaign_setting_info",
                c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1,2,3,4", q.get("info_type_list"));
        assertEquals("11111,22222,33333", q.get("campaign_id_list"));
    }

    // ------------------------------------------------------------------
    // suggestions
    // ------------------------------------------------------------------

    @Test
    void getCreateProductAdBudgetSuggestionEndToEnd() {
        GetCreateProductAdBudgetSuggestionRequest req =
                GetCreateProductAdBudgetSuggestionRequest.builder()
                        .referenceId("asdf-1234-qwerty")
                        .productSelection("manual")
                        .campaignPlacement("all")
                        .biddingMethod("manual")
                        .enhancedCpc("true")
                        .discoveryAdsLocationNames("daily_discover,you_may_also_like")
                        .roasTarget(1.2)
                        .itemId(112233L)
                        .build();
        ShopeeApiResponse<GetCreateProductAdBudgetSuggestionResult> resp =
                api().getCreateProductAdBudgetSuggestion(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetCreateProductAdBudgetSuggestionResult data = resp.requireData();
        GetCreateProductAdBudgetSuggestionResult.BudgetEntry budget =
                data.getBudget();
        assertEquals(Double.valueOf(20.5), budget.getRecommendedBudget());
        assertEquals(Double.valueOf(15.2), budget.getMinBudget());
        assertEquals(Double.valueOf(30.1), budget.getMaxBudget());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_create_product_ad_budget_suggestion",
                c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("asdf-1234-qwerty", q.get("reference_id"));
        assertEquals("manual", q.get("product_selection"));
        assertEquals("all", q.get("campaign_placement"));
        assertEquals("manual", q.get("bidding_method"));
        assertEquals("true", q.get("enhanced_cpc"));
        assertEquals("daily_discover,you_may_also_like",
                q.get("discovery_ads_location_names"));
        assertEquals("1.2", q.get("roas_target"));
        assertEquals("112233", q.get("item_id"));
    }

    @Test
    void getProductRecommendedRoiTargetEndToEnd() {
        GetProductRecommendedRoiTargetRequest req =
                GetProductRecommendedRoiTargetRequest.builder()
                        .referenceId("asdf-1234-qwerty")
                        .itemId(112233)
                        .build();
        ShopeeApiResponse<GetProductRecommendedRoiTargetResult> resp =
                api().getProductRecommendedRoiTarget(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetProductRecommendedRoiTargetResult data = resp.requireData();
        GetProductRecommendedRoiTargetResult.RoiTargetEntry exact =
                data.getExact();
        assertEquals(Double.valueOf(8.7), exact.getValue());
        assertEquals(Integer.valueOf(50), exact.getPercentile());
        GetProductRecommendedRoiTargetResult.RoiTargetEntry lower =
                data.getLowerBound();
        assertEquals(Double.valueOf(5.9), lower.getValue());
        assertEquals(Integer.valueOf(80), lower.getPercentile());
        GetProductRecommendedRoiTargetResult.RoiTargetEntry upper =
                data.getUpperBound();
        assertEquals(Double.valueOf(10.6), upper.getValue());
        assertEquals(Integer.valueOf(20), upper.getPercentile());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/get_product_recommended_roi_target", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("asdf-1234-qwerty", q.get("reference_id"));
        assertEquals("112233", q.get("item_id"));
    }

    // ------------------------------------------------------------------
    // manual product ads
    // ------------------------------------------------------------------

    @Test
    void createManualProductAdsEndToEnd() {
        CreateManualProductAdsRequest.KeywordEntry keyword =
                new CreateManualProductAdsRequest.KeywordEntry(
                        "apple", "exact", 11.2);
        CreateManualProductAdsRequest.DiscoveryLocationEntry location =
                new CreateManualProductAdsRequest.DiscoveryLocationEntry(
                        "daily_discover", 10.5);
        CreateManualProductAdsRequest req =
                CreateManualProductAdsRequest.builder()
                        .referenceId("asdf-1234-qwerty")
                        .budget(10.5)
                        .startDate("11-11-2023")
                        .biddingMethod("manual")
                        .itemId(111222L)
                        .roasTarget(1.2)
                        .selectedKeywords(Collections.singletonList(keyword))
                        .discoveryAdsLocations(Collections.singletonList(location))
                        .enhancedCpc(true)
                        .smartCreativeSetting("default")
                        .build();
        ShopeeApiResponse<List<AdsCampaignIdEntry>> resp =
                api().createManualProductAds(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<AdsCampaignIdEntry> data = resp.requireData();
        assertEquals(1, data.size());
        assertEquals(Long.valueOf(123L), data.get(0).getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/create_manual_product_ads", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"reference_id\":\"asdf-1234-qwerty\""), c.body);
        assertTrue(c.body.contains("\"budget\":10.5"), c.body);
        assertTrue(c.body.contains("\"start_date\":\"11-11-2023\""), c.body);
        assertTrue(c.body.contains("\"bidding_method\":\"manual\""), c.body);
        assertTrue(c.body.contains("\"item_id\":111222"), c.body);
        assertTrue(c.body.contains("\"keyword\":\"apple\""), c.body);
        assertTrue(c.body.contains("\"match_type\":\"exact\""), c.body);
        assertTrue(c.body.contains("\"bid_price_per_click\":11.2"), c.body);
        assertTrue(c.body.contains("\"location\":\"daily_discover\""), c.body);
        assertTrue(c.body.contains("\"enhanced_cpc\":true"), c.body);
        assertTrue(c.body.contains("\"smart_creative_setting\":\"default\""), c.body);
    }

    @Test
    void editManualProductAdsEndToEnd() {
        EditManualProductAdsRequest.LocationStatusEntry location =
                new EditManualProductAdsRequest.LocationStatusEntry(
                        "daily_discover", "active", 10.5);
        EditManualProductAdsRequest req = EditManualProductAdsRequest.builder()
                .referenceId("asdf-1234-qwerty")
                .campaignId(112234L)
                .editAction("start")
                .budget(10.5)
                .startDate("11-11-2023")
                .roasTarget(1.2)
                .discoveryAdsLocations(Collections.singletonList(location))
                .enhancedCpc(true)
                .smartCreativeSetting("default")
                .build();
        ShopeeApiResponse<List<AdsCampaignIdEntry>> resp =
                api().editManualProductAds(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<AdsCampaignIdEntry> data = resp.requireData();
        assertEquals(1, data.size());
        assertEquals(Long.valueOf(123L), data.get(0).getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/edit_manual_product_ads", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":112234"), c.body);
        assertTrue(c.body.contains("\"edit_action\":\"start\""), c.body);
        assertTrue(c.body.contains("\"status\":\"active\""), c.body);
        assertTrue(c.body.contains("\"bid_price\":10.5"), c.body);
    }

    @Test
    void editManualProductAdKeywordsEndToEnd() {
        EditManualProductAdKeywordsRequest.KeywordEditEntry keyword =
                new EditManualProductAdKeywordsRequest.KeywordEditEntry(
                        "add", "apple", "exact", 11.2);
        EditManualProductAdKeywordsRequest req =
                EditManualProductAdKeywordsRequest.builder()
                        .referenceId("asdf-1234-qwerty")
                        .campaignId(112233L)
                        .selectedKeywords(Collections.singletonList(keyword))
                        .build();
        ShopeeApiResponse<List<EditManualProductAdKeywordsResultEntry>> resp =
                api().editManualProductAdKeywords(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<EditManualProductAdKeywordsResultEntry> data = resp.requireData();
        assertEquals(1, data.size());
        EditManualProductAdKeywordsResultEntry entry = data.get(0);
        assertEquals(Long.valueOf(123L), entry.getCampaignId());
        assertEquals(1, entry.getFailedEdits().size());
        EditManualProductAdKeywordsResultEntry.FailedEditEntry failed =
                entry.getFailedEdits().get(0);
        assertEquals("keyword", failed.getKeyword());
        assertEquals("", failed.getError());
        assertEquals("", failed.getMessage());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/edit_manual_product_ad_keywords", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":112233"), c.body);
        assertTrue(c.body.contains("\"edit_action\":\"add\""), c.body);
        assertTrue(c.body.contains("\"keyword\":\"apple\""), c.body);
    }

    // ------------------------------------------------------------------
    // GMS campaigns
    // ------------------------------------------------------------------

    @Test
    void checkCreateGmsProductCampaignEligibilityEndToEnd() {
        ShopeeApiResponse<CheckCreateGmsProductCampaignEligibilityResult> resp =
                api().checkCreateGmsProductCampaignEligibility(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CheckCreateGmsProductCampaignEligibilityResult data = resp.requireData();
        assertFalse(data.getIsEligible());
        assertEquals("exclusive_with_other_campaign", data.getReason());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/ads/check_create_gms_product_campaign_eligibility",
                c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void createGmsProductCampaignEndToEnd() {
        CreateGmsProductCampaignRequest req =
                CreateGmsProductCampaignRequest.builder()
                        .startDate("30-11-2025")
                        .endDate("30-11-2025")
                        .dailyBudget(100.12)
                        .referenceId("086a16bf-49e9-4103-b7fe-c0125beb9278")
                        .roasTarget(10.1)
                        .build();
        ShopeeApiResponse<CreateGmsProductCampaignResult> resp =
                api().createGmsProductCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(12343253L),
                resp.requireData().getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/create_gms_product_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"start_date\":\"30-11-2025\""), c.body);
        assertTrue(c.body.contains("\"end_date\":\"30-11-2025\""), c.body);
        assertTrue(c.body.contains("\"daily_budget\":100.12"), c.body);
        assertTrue(c.body.contains("\"roas_target\":10.1"), c.body);
    }

    @Test
    void editGmsProductCampaignEndToEnd() {
        EditGmsProductCampaignRequest req = EditGmsProductCampaignRequest.builder()
                .campaignId(12412421L)
                .editAction("change_budget")
                .dailyBudget(100.12)
                .startDate("11-11-2025")
                .endDate("11-11-2025")
                .build();
        ShopeeApiResponse<EditGmsProductCampaignResult> resp =
                api().editGmsProductCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(12412412L),
                resp.requireData().getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/edit_gms_product_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":12412421"), c.body);
        assertTrue(c.body.contains("\"edit_action\":\"change_budget\""), c.body);
        assertTrue(c.body.contains("\"daily_budget\":100.12"), c.body);
    }

    @Test
    void editGmsItemProductCampaignEndToEnd() {
        EditGmsItemProductCampaignRequest req =
                EditGmsItemProductCampaignRequest.builder()
                        .campaignId(325325235L)
                        .editAction("add")
                        .itemIdList(Arrays.asList(124312L, 123412L, 124124L))
                        .build();
        ShopeeApiResponse<EditGmsItemProductCampaignResult> resp =
                api().editGmsItemProductCampaign(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(0L),
                resp.requireData().getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/edit_gms_item_product_campaign", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":325325235"), c.body);
        assertTrue(c.body.contains("\"edit_action\":\"add\""), c.body);
        assertTrue(c.body.contains("124312"), c.body);
        assertTrue(c.body.contains("123412"), c.body);
        assertTrue(c.body.contains("124124"), c.body);
    }

    @Test
    void listGmsUserDeletedItemEndToEnd() {
        ListGmsUserDeletedItemRequest req = ListGmsUserDeletedItemRequest.builder()
                .offset(100)
                .limit(100)
                .build();
        ShopeeApiResponse<ListGmsUserDeletedItemResult> resp =
                api().listGmsUserDeletedItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ListGmsUserDeletedItemResult data = resp.requireData();
        assertEquals(Long.valueOf(12412412L), data.getCampaignId());
        assertEquals(Arrays.asList(112321324L, 122323241L, 2232142L),
                data.getItemIdList());
        assertEquals(Long.valueOf(200L), data.getTotal());
        // has_next_page is not present in the doc sample
        assertNull(data.getHasNextPage());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/list_gms_user_deleted_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"offset\":100"), c.body);
        assertTrue(c.body.contains("\"limit\":100"), c.body);
    }

    @Test
    void getGmsCampaignPerformanceEndToEnd() {
        GetGmsCampaignPerformanceRequest req =
                GetGmsCampaignPerformanceRequest.builder()
                        .campaignId(13251251L)
                        .startDate("11-11-2025")
                        .endDate("11-11-2025")
                        .build();
        ShopeeApiResponse<GetGmsCampaignPerformanceResult> resp =
                api().getGmsCampaignPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetGmsCampaignPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(12412421L), data.getCampaignId());
        GetGmsCampaignPerformanceResult.ReportEntry report = data.getReport();
        assertEquals(Double.valueOf(100.12), report.getBroadCir());
        assertEquals(Double.valueOf(100.12), report.getBroadGmv());
        assertEquals(Long.valueOf(123L), report.getBroadOrder());
        assertEquals(Long.valueOf(123L), report.getBroadOrderAmount());
        assertEquals(Double.valueOf(123.12), report.getBroadRoi());
        assertEquals(Long.valueOf(123L), report.getClicks());
        assertEquals(Double.valueOf(123.12), report.getExpense());
        assertEquals(Double.valueOf(123.12), report.getCpc());
        assertEquals(Double.valueOf(123.12), report.getCpdc());
        assertEquals(Double.valueOf(123.12), report.getCr());
        assertEquals(Double.valueOf(123.12), report.getDirectCr());
        assertEquals(Double.valueOf(123.12), report.getDirectCir());
        assertEquals(Long.valueOf(123L), report.getDirectOrder());
        assertEquals(Long.valueOf(123L), report.getDirectOrderAmount());
        assertEquals(Double.valueOf(123.12), report.getDirectRoi());
        assertEquals(Double.valueOf(123.12), report.getImpression());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/get_gms_campaign_performance", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":13251251"), c.body);
        assertTrue(c.body.contains("\"start_date\":\"11-11-2025\""), c.body);
        assertTrue(c.body.contains("\"end_date\":\"11-11-2025\""), c.body);
    }

    @Test
    void getGmsItemPerformanceEndToEnd() {
        GetGmsItemPerformanceRequest req = GetGmsItemPerformanceRequest.builder()
                .campaignId(123531513L)
                .startDate("11-11-2025")
                .endDate("11-11-2025")
                .offset(50)
                .limit(50)
                .build();
        ShopeeApiResponse<GetGmsItemPerformanceResult> resp =
                api().getGmsItemPerformance(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetGmsItemPerformanceResult data = resp.requireData();
        assertEquals(Long.valueOf(0L), data.getCampaignId());
        assertEquals(1, data.getResultList().size());
        GetGmsItemPerformanceResult.ItemReportEntry item =
                data.getResultList().get(0);
        assertEquals(Long.valueOf(12421412L), item.getItemId());
        GetGmsItemPerformanceResult.ReportEntry report = item.getReport();
        assertEquals(Double.valueOf(123.12), report.getBroadCir());
        assertEquals(Long.valueOf(123L), report.getImpression());
        assertEquals(Double.valueOf(123.12), report.getDirectRoi());
        assertEquals(Long.valueOf(123L), data.getTotal());
        assertFalse(data.getHasNextPage());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/ads/get_gms_item_performance", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":123531513"), c.body);
        assertTrue(c.body.contains("\"offset\":50"), c.body);
        assertTrue(c.body.contains("\"limit\":50"), c.body);
    }

    // ------------------------------------------------------------------
    // registry overloads
    // ------------------------------------------------------------------

    @Test
    void shopIdOverloadResolvesFromRegistry() {
        ShopeeApiResponse<GetTotalBalanceResult> resp =
                registryApi().getTotalBalance(SHOP_ID);

        assertTrue(resp.isSuccess());
        assertEquals(Double.valueOf(123.55),
                resp.requireData().getTotalBalance());
        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void shopAliasOverloadResolvesFromRegistry() {
        ShopeeApiResponse<GetShopToggleInfoResult> resp =
                registryApi().getShopToggleInfo("shop-main");

        assertTrue(resp.isSuccess());
        assertTrue(resp.requireData().getAutoTopUp());
        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownShopAliasFails() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getTotalBalance("no-such-shop"));
        assertTrue(e.getMessage().contains("no-such-shop"), e.getMessage());
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void createManualProductAdsValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CreateManualProductAdsRequest.builder()
                        .budget(1.0)
                        .startDate("11-11-2023")
                        .biddingMethod("auto")
                        .itemId(1L)
                        .build());
        assertEquals("referenceId is required", e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> CreateManualProductAdsRequest.builder()
                        .referenceId("r")
                        .budget(1.0)
                        .startDate("11-11-2023")
                        .biddingMethod("turbo")
                        .itemId(1L)
                        .build());
        assertTrue(e2.getMessage().startsWith("biddingMethod must be one of"),
                e2.getMessage());

        IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class,
                () -> CreateManualProductAdsRequest.builder()
                        .referenceId("r")
                        .budget(1.0)
                        .startDate("11-11-2023")
                        .biddingMethod("manual")
                        .itemId(1L)
                        .selectedKeywords(
                                Collections.singletonList(
                                        new CreateManualProductAdsRequest
                                                .KeywordEntry("kw", "fuzzy", 1.0)))
                        .build());
        assertTrue(e3.getMessage().startsWith(
                "selectedKeywords[].matchType must be one of"), e3.getMessage());

        IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class,
                () -> CreateManualProductAdsRequest.builder()
                        .referenceId("r")
                        .budget(1.0)
                        .startDate("11-11-2023")
                        .biddingMethod("auto")
                        .itemId(1L)
                        .smartCreativeSetting("maybe")
                        .build());
        assertTrue(e4.getMessage().startsWith("smartCreativeSetting must be one of"),
                e4.getMessage());
    }

    @Test
    void editManualProductAdsValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> EditManualProductAdsRequest.builder()
                        .referenceId("r")
                        .campaignId(1L)
                        .build());
        assertEquals("editAction is required", e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> EditManualProductAdsRequest.builder()
                        .referenceId("r")
                        .campaignId(1L)
                        .editAction("pause")
                        .discoveryAdsLocations(
                                Collections.singletonList(
                                        new EditManualProductAdsRequest
                                                .LocationStatusEntry(
                                                        "daily_discover",
                                                        "broken", 1.0)))
                        .build());
        assertTrue(e2.getMessage().startsWith(
                "discoveryAdsLocations[].status must be one of"), e2.getMessage());
    }

    @Test
    void editManualProductAdKeywordsValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> EditManualProductAdKeywordsRequest.builder()
                        .referenceId("r")
                        .selectedKeywords(
                                Collections.singletonList(
                                        new EditManualProductAdKeywordsRequest
                                                .KeywordEditEntry(
                                                        "add", "kw", "exact", 1.0)))
                        .build());
        assertEquals("campaignId is required", e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> EditManualProductAdKeywordsRequest.builder()
                        .referenceId("r")
                        .campaignId(1L)
                        .selectedKeywords(Collections.emptyList())
                        .build());
        assertEquals(
                "selectedKeywords must contain at least one entry", e2.getMessage());

        IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class,
                () -> EditManualProductAdKeywordsRequest.builder()
                        .referenceId("r")
                        .campaignId(1L)
                        .selectedKeywords(
                                Collections.singletonList(
                                        new EditManualProductAdKeywordsRequest
                                                .KeywordEditEntry(
                                                        "overwrite", "kw",
                                                        "exact", 1.0)))
                        .build());
        assertTrue(e3.getMessage().startsWith(
                "selectedKeywords[].editAction must be one of"), e3.getMessage());
    }

    @Test
    void createGmsProductCampaignValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CreateGmsProductCampaignRequest.builder()
                        .startDate("30-11-2025")
                        .build());
        assertEquals("dailyBudget is required: null", e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> CreateGmsProductCampaignRequest.builder()
                        .startDate("2025-11-30")
                        .dailyBudget(10.0)
                        .build());
        assertEquals(
                "startDate is required (format DD-MM-YYYY): 2025-11-30",
                e2.getMessage());
    }

    @Test
    void editGmsProductCampaignValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> EditGmsProductCampaignRequest.builder()
                        .campaignId(1L)
                        .build());
        assertEquals("editAction is required", e.getMessage());
    }

    @Test
    void editGmsItemProductCampaignValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> EditGmsItemProductCampaignRequest.builder()
                        .editAction("overwrite")
                        .itemIdList(Collections.singletonList(1L))
                        .build());
        assertTrue(e.getMessage().startsWith("editAction must be one of"),
                e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> EditGmsItemProductCampaignRequest.builder()
                        .editAction("add")
                        .itemIdList(Collections.emptyList())
                        .build());
        assertTrue(e2.getMessage().startsWith("itemIdList must contain 1-30"),
                e2.getMessage());
    }

    @Test
    void getCreateProductAdBudgetSuggestionValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetCreateProductAdBudgetSuggestionRequest.builder()
                        .referenceId("r")
                        .productSelection("both")
                        .campaignPlacement("all")
                        .biddingMethod("auto")
                        .build());
        assertTrue(e.getMessage().startsWith("productSelection must be one of"),
                e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> GetCreateProductAdBudgetSuggestionRequest.builder()
                        .referenceId("r")
                        .productSelection("auto")
                        .campaignPlacement("all")
                        .biddingMethod("auto")
                        .enhancedCpc("yes")
                        .build());
        assertTrue(e2.getMessage().startsWith(
                "enhancedCpc must be"), e2.getMessage());
    }

    @Test
    void getProductLevelCampaignIdListValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetProductLevelCampaignIdListRequest.builder()
                        .adType("both")
                        .build());
        assertTrue(e.getMessage().startsWith("adType must be one of"),
                e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> GetProductLevelCampaignIdListRequest.builder()
                        .limit(0L)
                        .build());
        assertEquals("limit must be > 0: 0", e2.getMessage());
    }

    @Test
    void getProductCampaignDailyPerformanceValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetProductCampaignDailyPerformanceRequest.builder()
                        .startDate("17-03-2021")
                        .endDate("19-03-2021")
                        .build());
        assertEquals("campaignIdList is required", e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> GetProductCampaignDailyPerformanceRequest.builder()
                        .startDate("17-03-2021")
                        .endDate("19-03-2021")
                        .campaignIdList("11111,abc")
                        .build());
        assertTrue(e2.getMessage().startsWith(
                "campaignIdList must be comma separated positive integers"),
                e2.getMessage());

        StringBuilder ids = new StringBuilder();
        for (int i = 0; i < 101; i++) {
            if (i > 0) {
                ids.append(',');
            }
            ids.append(i + 1);
        }
        IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class,
                () -> GetProductCampaignDailyPerformanceRequest.builder()
                        .startDate("17-03-2021")
                        .endDate("19-03-2021")
                        .campaignIdList(ids.toString())
                        .build());
        assertTrue(e3.getMessage().startsWith(
                "campaignIdList supports at most 100 entries"), e3.getMessage());
    }

    @Test
    void getRecommendedKeywordListValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetRecommendedKeywordListRequest.builder()
                        .inputKeyword("kw")
                        .build());
        assertEquals("itemId is required", e.getMessage());
    }

    @Test
    void getProductRecommendedRoiTargetValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetProductRecommendedRoiTargetRequest.builder()
                        .itemId(1)
                        .build());
        assertEquals("referenceId is required", e.getMessage());
    }

    @Test
    void getGmsItemPerformanceValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> GetGmsItemPerformanceRequest.builder()
                        .startDate("11-11-2025")
                        .endDate("11-11-2025")
                        .limit(101)
                        .build());
        assertEquals("limit must be 1-100: 101", e.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> GetGmsItemPerformanceRequest.builder()
                        .startDate("11-11-2025")
                        .endDate("11-11-2025")
                        .offset(-1)
                        .build());
        assertEquals("offset must be >= 0: -1", e2.getMessage());
    }

    @Test
    void listGmsUserDeletedItemValidation() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> ListGmsUserDeletedItemRequest.builder()
                        .offset(-1)
                        .build());
        assertEquals("offset must be >= 0: -1", e.getMessage());
    }
}