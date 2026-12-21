package io.github.liroxlabs.shopee.api.video;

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
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.video.model.request.DeleteVideoRequest;
import io.github.liroxlabs.shopee.api.video.model.request.EditVideoInfoRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetCoverListRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetMetricTrendRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetOverviewPerformanceRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetProductPerformanceListRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailAudienceDistributionRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailMetricTrendRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailPerformanceRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailProductPerformanceRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoListRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoPerformanceListRequest;
import io.github.liroxlabs.shopee.api.video.model.request.PostVideoRequest;
import io.github.liroxlabs.shopee.api.video.model.response.DeleteVideoResult;
import io.github.liroxlabs.shopee.api.video.model.response.EditVideoInfoResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetCoverListResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetMetricTrendResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetOverviewPerformanceResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetProductPerformanceListResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailAudienceDistributionResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailMetricTrendResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailPerformanceResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailProductPerformanceResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoListResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoPerformanceListResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetUserDemographicsResult;
import io.github.liroxlabs.shopee.api.video.model.response.PostVideoResult;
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
 * End-to-end tests of the Video (v2.video.*) module against a local
 * {@link HttpServer}. Fixtures come from the official doc samples in
 * {@link VideoFixtures}.
 *
 * <p>These endpoints are <b>user</b> scoped: the common parameters carry a
 * {@code user_id} (90001) instead of a {@code shop_id}.
 */
class ShopeeVideoApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long USER_ID = 90001L;
    private static final String USER_TOKEN = "6a55746e6e61746f7075796276637464";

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
        cannedBodies.put("/api/v2/video/delete_video", VideoFixtures.DELETE_VIDEO_OK);
        cannedBodies.put("/api/v2/video/edit_video_info", VideoFixtures.EDIT_VIDEO_INFO_OK);
        cannedBodies.put("/api/v2/video/get_cover_list", VideoFixtures.GET_COVER_LIST_OK);
        cannedBodies.put("/api/v2/video/get_metric_trend",
                VideoFixtures.GET_METRIC_TREND_OK);
        cannedBodies.put("/api/v2/video/get_overview_performance",
                VideoFixtures.GET_OVERVIEW_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/video/get_prodcut_performance_list",
                VideoFixtures.GET_PRODCUT_PERFORMANCE_LIST_OK);
        cannedBodies.put("/api/v2/video/get_user_demographics",
                VideoFixtures.GET_USER_DEMOGRAPHICS_OK);
        cannedBodies.put("/api/v2/video/get_video_detail", VideoFixtures.GET_VIDEO_DETAIL_OK);
        cannedBodies.put("/api/v2/video/get_video_detail_audience_distribution",
                VideoFixtures.GET_VIDEO_DETAIL_AUDIENCE_DISTRIBUTION_OK);
        cannedBodies.put("/api/v2/video/get_video_detail_metric_trend",
                VideoFixtures.GET_VIDEO_DETAIL_METRIC_TREND_OK);
        cannedBodies.put("/api/v2/video/get_video_detail_performance",
                VideoFixtures.GET_VIDEO_DETAIL_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/video/get_video_detail_product_performance",
                VideoFixtures.GET_VIDEO_DETAIL_PRODUCT_PERFORMANCE_OK);
        cannedBodies.put("/api/v2/video/get_video_list", VideoFixtures.GET_VIDEO_LIST_OK);
        cannedBodies.put("/api/v2/video/get_video_performance_list",
                VideoFixtures.GET_VIDEO_PERFORMANCE_LIST_OK);
        cannedBodies.put("/api/v2/video/post_video", VideoFixtures.POST_VIDEO_OK);
    }

    @AfterEach
    void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] resp = cannedBodies.get(c.path).getBytes(Charset.forName("UTF-8"));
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

    private ShopeeVideoApi api() {
        return new ShopeeVideoApi(newClient());
    }

    private ShopeeVideoApi registryApi() {
        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("video-main", host, USER_ID, USER_TOKEN))
                .build();
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .registry(registry)
                .build();
        return new ShopeeVideoApi(client);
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
        assertEquals(String.valueOf(USER_ID), q.get("user_id"));
        assertEquals(USER_TOKEN, q.get("access_token"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    // ------------------------------------------------------------------
    // video management
    // ------------------------------------------------------------------

    @Test
    void getCoverListEndToEnd() {
        GetCoverListResult data = api().getCoverList(GetCoverListRequest.builder()
                .videoUploadId("sg-11110199-6v99e-mgezdwct5eyya0")
                .build(), USER_ID, USER_TOKEN).requireData();

        assertEquals(Collections.singletonList(
                "https://down-sg.img.susercontent.com/sg-11110199-6v99e-mgezdwct5eyya0_"
                        + "pack_v1_1000001_1"), data.getImageUrlList());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_cover_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("sg-11110199-6v99e-mgezdwct5eyya0", q.get("video_upload_id"));
        assertEquals(6, q.size());
    }

    @Test
    void editVideoInfoEndToEnd() {
        EditVideoInfoRequest req = EditVideoInfoRequest.builder()
                .videoUploadList(Arrays.asList(new EditVideoInfoRequest.VideoInfoEntry(
                        "sg-11110199-6v99e-mgezdwct5eyya0",
                        "this is a test video",
                        "https://down-sg.img.susercontent.com/cover",
                        Arrays.asList(new EditVideoInfoRequest.ItemInfoEntry(2L,
                                "item display name")),
                        new EditVideoInfoRequest.AllowInfoEntry(true, true),
                        new EditVideoInfoRequest.ScheduledInfoEntry(false, null))))
                .aigcLabel(true)
                .build();
        ShopeeApiResponse<EditVideoInfoResult> resp =
                api().editVideoInfo(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        EditVideoInfoResult data = resp.requireData();
        assertEquals(Collections.singletonList("sg-11110199-6v99e-mgezdwct5eyya0"),
                data.getSuccessList());
        assertEquals("can not edit video info,please retry",
                data.getFailureList().get(0).getFailedReason());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/video/edit_video_info", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"aigc_label\":true"));
        assertTrue(c.body.contains("\"video_upload_id\":\"sg-11110199-6v99e-mgezdwct5eyya0\""));
        assertTrue(c.body.contains("\"item_id\":2"));
        assertTrue(c.body.contains("\"allow_duet\":true"));
        assertTrue(c.body.contains("\"scheduled_post\":false"));
    }

    @Test
    void postVideoEndToEnd() {
        PostVideoResult data = api().postVideo(PostVideoRequest.builder()
                .videoUploadIdList(Arrays.asList("sg-11110199-6v8gq-mgbni6rb44qz04"))
                .build(), USER_ID, USER_TOKEN).requireData();

        assertEquals("sg-11110199-6v9an-mgfwrq9n668d44",
                data.getSuccessList().get(0).getSuccessVideoUploadId());
        assertEquals("YwOo_gZqCACXbM0UAAAAAA==", data.getSuccessList().get(0).getPostId());
        assertTrue(data.getFailureList().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/video/post_video", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"video_upload_id_list\""));
        assertTrue(c.body.contains("sg-11110199-6v8gq-mgbni6rb44qz04"));
    }

    @Test
    void getVideoListEndToEnd() {
        GetVideoListResult data = api().getVideoList(GetVideoListRequest.builder()
                .pageNo(1)
                .pageSize(10)
                .listType(GetVideoListRequest.LIST_TYPE_POST)
                .build(), USER_ID, USER_TOKEN).requireData();

        assertEquals(Long.valueOf(1L), data.getTotalCount());
        assertFalse(data.getHasMore());
        assertEquals(1, data.getList().size());
        GetVideoListResult.VideoEntry video = data.getList().get(0);
        assertEquals("id-11110201-6ko2m-mczrffx878mba3", video.getVideoUploadId());
        assertEquals("YwOo_gZqCACXbM0UAAAAAA==", video.getPostId());
        assertEquals(Integer.valueOf(300), video.getStatus());
        assertEquals("#tt Tt1", video.getCaption());
        assertEquals(1, video.getItemList().size());
        assertEquals(Long.valueOf(34002L), video.getItemList().get(0).getItemId());
        assertTrue(video.getAllowInfo().getAllowStitch());
        assertEquals(Long.valueOf(1761734929450L),
                video.getScheduledInfo().getScheduledPostTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_video_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("10", q.get("page_size"));
        assertEquals("2", q.get("list_type"));
        assertEquals(8, q.size());
    }

    @Test
    void getVideoDetailEndToEnd() {
        GetVideoDetailResult data = api().getVideoDetail(GetVideoDetailRequest.builder()
                .videoUploadId("id-11110201-6ko2m-mczrffx878mba3")
                .build(), USER_ID, USER_TOKEN).requireData();

        assertEquals("id-11110201-6ko2m-mczrffx878mba3", data.getVideoUploadId());
        assertEquals("YwOo_gZqCACXbM0UAAAAAA==", data.getPostId());
        assertEquals(Long.valueOf(1761188662147L), data.getPostTime());
        assertEquals(Integer.valueOf(300), data.getStatus());
        assertEquals("#tt Tt1", data.getCaption());
        assertEquals(Integer.valueOf(6866), data.getDuration());
        assertFalse(data.getHasPerformance());
        assertEquals(Long.valueOf(34002L), data.getItemList().get(0).getItemId());
        assertEquals(Double.valueOf(100000.0D), data.getItemList().get(0).getMinPrice());
        assertTrue(data.getAllowInfo().getAllowDuet());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_video_detail", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("id-11110201-6ko2m-mczrffx878mba3", q.get("video_upload_id"));
        assertNull(q.get("post_id"));
        assertEquals(6, q.size());
    }

    @Test
    void deleteVideoEndToEnd() {
        DeleteVideoRequest req = DeleteVideoRequest.builder()
                .videoUploadIdList(Arrays.asList("sg-11110199-6v8gq-mgbni6rb44qz04"))
                .build();
        ShopeeApiResponse<DeleteVideoResult> resp =
                api().deleteVideo(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        DeleteVideoResult data = resp.requireData();
        assertEquals("sg-11110199-6v8gq-mgbni6rb44qz04",
                data.getSuccessList().get(0).getSuccessVideoUploadId());
        assertNull(data.getSuccessList().get(0).getSuccessPostId());
        assertTrue(data.getFailureList().isEmpty());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/video/delete_video", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"video_upload_id_list\""));
        assertFalse(c.body.contains("\"post_id_list\""));
    }

    // ------------------------------------------------------------------
    // performance
    // ------------------------------------------------------------------

    @Test
    void getOverviewPerformanceEndToEnd() {
        GetOverviewPerformanceRequest req = GetOverviewPerformanceRequest.builder()
                .periodType("Month")
                .endDate("2025-09-30")
                .build();
        ShopeeApiResponse<GetOverviewPerformanceResult> resp =
                api().getOverviewPerformance(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetOverviewPerformanceResult data = resp.requireData();
        assertEquals(Double.valueOf(1.0D), data.getKeyMetric().getPlacedSales());
        assertEquals(Long.valueOf(5L), data.getKeyMetric().getAvgViewDuration());
        assertEquals(Double.valueOf(3.0D), data.getConversion().getCtr());
        assertEquals(Long.valueOf(2L), data.getConversion().getVideoWithProducts());
        assertEquals(Long.valueOf(1L), data.getEngagement().getTotalViews());
        assertEquals("2025-02-28", data.getFetchedDateRange());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_overview_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("Month", q.get("period_type"));
        assertEquals("2025-09-30", q.get("end_date"));
        assertEquals(7, q.size());
    }

    @Test
    void getMetricTrendEndToEnd() {
        GetMetricTrendRequest req = GetMetricTrendRequest.builder()
                .periodType("Week")
                .endDate("2025-09-21")
                .build();
        ShopeeApiResponse<GetMetricTrendResult> resp =
                api().getMetricTrend(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetMetricTrendResult data = resp.requireData();
        GetMetricTrendResult.MetricEntry point = data.getVideoTotalMetricList().get(0);
        assertEquals(Double.valueOf(2.2D), point.getPlacedSales());
        assertEquals(Double.valueOf(2.1D), point.getCtr());
        assertEquals(Long.valueOf(1L), point.getTotalViews());
        assertEquals("2025-10-29", point.getDataPeriod());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_metric_trend", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("Week", q.get("period_type"));
        assertEquals(7, q.size());
    }

    @Test
    void getUserDemographicsEndToEnd() {
        GetUserDemographicsResult data = api().getUserDemographics(USER_ID, USER_TOKEN)
                .requireData();

        assertEquals(Long.valueOf(450L), data.getAge().get("1"));
        assertEquals(Long.valueOf(530L), data.getAge().get("4"));
        assertEquals(Long.valueOf(635L), data.getGender().get("Male"));
        assertEquals(Long.valueOf(1483L), data.getGender().get("Female"));
        assertEquals(Long.valueOf(1694L), data.getIdentity().get("follow"));
        assertEquals(Long.valueOf(848L), data.getLocation().get("KAB. BADUNG"));
        assertEquals(Long.valueOf(261L), data.getActivity().get("18"));
        assertEquals(Long.valueOf(728L), data.getContent().get("Beauty & Fashion"));
        assertEquals(Long.valueOf(78L), data.getShopping().get("Health"));

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_user_demographics", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void getVideoPerformanceListEndToEnd() {
        GetVideoPerformanceListRequest req = GetVideoPerformanceListRequest.builder()
                .pageNo(1)
                .pageSize(10)
                .periodType("Last7d")
                .endDate("2025-10-30")
                .caption("#tt")
                .orderBy("Likes")
                .sort("desc")
                .build();
        ShopeeApiResponse<GetVideoPerformanceListResult> resp =
                api().getVideoPerformanceList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetVideoPerformanceListResult data = resp.requireData();
        assertEquals(Integer.valueOf(1), data.getTotalCount());
        assertFalse(data.getHasMore());
        GetVideoPerformanceListResult.VideoEntry video = data.getList().get(0);
        assertEquals("id-11110201-6ko2m-mczrffx878mba3", video.getVideoUploadId());
        assertEquals("6866", video.getDuration());
        assertEquals(Double.valueOf(1.2D), video.getPlacedSales());
        assertEquals(Double.valueOf(1.0D), video.getCompletionRate());
        assertEquals("2025-10-30", video.getFetchedDateRange());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_video_performance_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("Last7d", q.get("period_type"));
        assertEquals("#tt", q.get("caption"));
        assertEquals("Likes", q.get("order_by"));
        assertEquals("desc", q.get("sort"));
        assertEquals(12, q.size());
    }

    @Test
    void getProdcutPerformanceListEndToEnd() {
        GetProductPerformanceListRequest req = GetProductPerformanceListRequest.builder()
                .pageNo(1)
                .pageSize(10)
                .periodType("Last7d")
                .endDate("2025-10-30")
                .orderBy("PlacedOrders")
                .sort("desc")
                .itemId(1L)
                .itemName("test item name")
                .build();
        ShopeeApiResponse<GetProductPerformanceListResult> resp =
                api().getProdcutPerformanceList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetProductPerformanceListResult data = resp.requireData();
        assertEquals(Integer.valueOf(0), data.getTotalCount());
        assertTrue(data.getHasMore());
        GetProductPerformanceListResult.ProductEntry product = data.getList().get(0);
        assertEquals(Long.valueOf(1L), product.getShopId());
        assertEquals("test item name", product.getItemName());
        assertEquals("-", product.getItemCoverImageUrl());
        assertEquals("2025-10-30", product.getFetchedDateRange());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_prodcut_performance_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("item_id"));
        assertEquals("test item name", q.get("item_name"));
        assertEquals(13, q.size());
    }

    @Test
    void getVideoDetailPerformanceEndToEnd() {
        GetVideoDetailPerformanceResult data = api().getVideoDetailPerformance(
                GetVideoDetailPerformanceRequest.builder()
                        .postId("YwOo_gZqCACXbM0UAAAAAA==")
                        .build(), USER_ID, USER_TOKEN).requireData();

        assertEquals("YwOo_gZqCACXbM0UAAAAAA==", data.getVideoInfo().getPostId());
        assertEquals(Long.valueOf(6866L), data.getVideoInfo().getDuration());
        assertEquals(Long.valueOf(1L), data.getVideoInfo().getRelatedItemCount());
        assertEquals(Double.valueOf(1.0D), data.getVideoPerformance().getPlacedSales());
        assertEquals(Double.valueOf(2.0D), data.getVideoPerformance().getProductClickRate());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_video_detail_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("YwOo_gZqCACXbM0UAAAAAA==", q.get("post_id"));
        assertEquals(6, q.size());
    }

    @Test
    void getVideoDetailMetricTrendEndToEnd() {
        GetVideoDetailMetricTrendResult data = api().getVideoDetailMetricTrend(
                GetVideoDetailMetricTrendRequest.builder()
                        .postId("YwOo_gZqCACXbM0UAAAAAA==")
                        .metricName("Likes")
                        .build(), USER_ID, USER_TOKEN).requireData();

        assertEquals(Long.valueOf(4L), data.getMetricTrend().get("1762794000000"));
        assertEquals(Long.valueOf(39L), data.getMetricTrend().get("1761670800000"));
        assertEquals(Long.valueOf(0L), data.getMetricTrend().get("1763312400000"));

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_video_detail_metric_trend", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("Likes", q.get("metric_name"));
        assertEquals(7, q.size());
    }

    @Test
    void getVideoDetailAudienceDistributionEndToEnd() {
        GetVideoDetailAudienceDistributionResult data =
                api().getVideoDetailAudienceDistribution(
                        GetVideoDetailAudienceDistributionRequest.builder()
                                .postId("YwOo_gZqCACXbM0UAAAAAA==")
                                .build(), USER_ID, USER_TOKEN).requireData();

        assertEquals(Long.valueOf(1661565L), data.getAge().get("1"));
        assertEquals(Long.valueOf(1350736L), data.getGender().get("male"));
        assertEquals(Long.valueOf(4331198L), data.getIdentity().get("0"));
        assertEquals(Long.valueOf(131205196L), data.getContent().get("Entertainment"));
        assertEquals(Long.valueOf(248660L), data.getShopping().get("Home & Living"));

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_video_detail_audience_distribution", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(6, q.size());
    }

    @Test
    void getVideoDetailProductPerformanceEndToEnd() {
        GetVideoDetailProductPerformanceResult data =
                api().getVideoDetailProductPerformance(
                        GetVideoDetailProductPerformanceRequest.builder()
                                .pageNo(1L)
                                .pageSize(10L)
                                .postId("YwOo_gZqCACXbM0UAAAAAA==")
                                .itemId(222L)
                                .itemName("Woman clothes")
                                .build(), USER_ID, USER_TOKEN).requireData();

        assertEquals(Long.valueOf(1L), data.getTotalCount());
        assertFalse(data.getHasMore());
        GetVideoDetailProductPerformanceResult.ProductEntry product = data.getList().get(0);
        assertEquals("111", product.getShopId());
        assertEquals("222", product.getItemId());
        assertEquals("Woman clothes", product.getItemName());
        assertEquals(Long.valueOf(2L), product.getComments());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/video/get_video_detail_product_performance", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("222", q.get("item_id"));
        assertEquals(10, q.size());
    }

    // ------------------------------------------------------------------
    // ShopRegistry overloads
    // ------------------------------------------------------------------

    @Test
    void userIdOverloadResolvesFromRegistry() {
        GetCoverListResult data = registryApi().getCoverList(
                GetCoverListRequest.builder()
                        .videoUploadId("sg-11110199-6v99e-mgezdwct5eyya0")
                        .build(), USER_ID).requireData();

        assertEquals(1, data.getImageUrlList().size());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(6, q.size());
    }

    @Test
    void userAliasOverloadResolvesFromRegistry() {
        GetCoverListResult data = registryApi().getCoverList(
                GetCoverListRequest.builder()
                        .videoUploadId("sg-11110199-6v99e-mgezdwct5eyya0")
                        .build(), "video-main").requireData();

        assertEquals(1, data.getImageUrlList().size());

        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownUserAliasFails() {
        GetCoverListRequest req = GetCoverListRequest.builder()
                .videoUploadId("sg-11110199-6v99e-mgezdwct5eyya0")
                .build();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getCoverList(req, "video-ghost"));
        assertTrue(e.getMessage().contains("video-ghost"));
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void deleteVideoRequiresExactlyOneList() {
        assertThrows(IllegalArgumentException.class,
                () -> DeleteVideoRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> DeleteVideoRequest.builder()
                        .videoUploadIdList(Arrays.asList("a"))
                        .postIdList(Arrays.asList("b"))
                        .build());
    }

    @Test
    void getVideoDetailRequiresExactlyOneId() {
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoDetailRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoDetailRequest.builder()
                        .videoUploadId("a")
                        .postId("b")
                        .build());
    }

    @Test
    void postVideoValidatesIds() {
        assertThrows(IllegalArgumentException.class,
                () -> PostVideoRequest.builder()
                        .videoUploadIdList(Collections.<String>emptyList())
                        .build());
        List<String> tooMany = new ArrayList<String>();
        for (int i = 0; i < 6; i++) {
            tooMany.add("id-" + i);
        }
        assertThrows(IllegalArgumentException.class,
                () -> PostVideoRequest.builder().videoUploadIdList(tooMany).build());
    }

    @Test
    void editVideoInfoValidatesEntries() {
        EditVideoInfoRequest.Builder b = EditVideoInfoRequest.builder()
                .videoUploadList(Arrays.asList(new EditVideoInfoRequest.VideoInfoEntry(
                        "vid", "caption", "cover",
                        Arrays.asList(new EditVideoInfoRequest.ItemInfoEntry(1L, "name")),
                        new EditVideoInfoRequest.AllowInfoEntry(true, true),
                        new EditVideoInfoRequest.ScheduledInfoEntry(false, null))))
                .aigcLabel(true);
        assertNotNull(b.build());
        // scheduled_post=true without time
        assertThrows(IllegalArgumentException.class,
                () -> EditVideoInfoRequest.builder()
                        .videoUploadList(Arrays.asList(new EditVideoInfoRequest.VideoInfoEntry(
                                "vid", "caption", "cover",
                                Arrays.asList(new EditVideoInfoRequest.ItemInfoEntry(1L,
                                        "name")),
                                new EditVideoInfoRequest.AllowInfoEntry(true, true),
                                new EditVideoInfoRequest.ScheduledInfoEntry(true, null))))
                        .aigcLabel(true)
                        .build());
        // aigc_label missing
        EditVideoInfoRequest.Builder b2 = EditVideoInfoRequest.builder()
                .videoUploadList(Arrays.asList(new EditVideoInfoRequest.VideoInfoEntry(
                        "vid", "caption", "cover",
                        Arrays.asList(new EditVideoInfoRequest.ItemInfoEntry(1L, "name")),
                        new EditVideoInfoRequest.AllowInfoEntry(true, true),
                        new EditVideoInfoRequest.ScheduledInfoEntry(false, null))));
        assertThrows(IllegalArgumentException.class, b2::build);
    }

    @Test
    void periodEndpointsValidatePeriodAndDate() {
        assertThrows(IllegalArgumentException.class,
                () -> GetMetricTrendRequest.builder()
                        .periodType("Year")
                        .endDate("2025-09-21")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetMetricTrendRequest.builder()
                        .periodType("Week")
                        .endDate("2025/09/21")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetOverviewPerformanceRequest.builder()
                        .periodType("Month")
                        .endDate("bad")
                        .build());
    }

    @Test
    void paginationValidated() {
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoListRequest.builder()
                        .pageNo(0)
                        .pageSize(10)
                        .listType(1)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoListRequest.builder()
                        .pageNo(1)
                        .pageSize(21)
                        .listType(1)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoListRequest.builder()
                        .pageNo(1)
                        .pageSize(10)
                        .listType(3)
                        .build());
    }

    @Test
    void listEndpointsValidateSortAndFilters() {
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoPerformanceListRequest.builder()
                        .pageNo(1)
                        .pageSize(10)
                        .periodType("Last7d")
                        .endDate("2025-10-30")
                        .caption("#tt")
                        .orderBy("Likes")
                        .sort("up")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetProductPerformanceListRequest.builder()
                        .pageNo(1)
                        .pageSize(10)
                        .periodType("Last7d")
                        .endDate("2025-10-30")
                        .orderBy("PlacedOrders")
                        .sort("desc")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoDetailProductPerformanceRequest.builder()
                        .pageNo(1L)
                        .pageSize(10L)
                        .postId("p")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoDetailMetricTrendRequest.builder()
                        .postId("p")
                        .metricName("Revenue")
                        .build());
    }
}