package io.github.liroxlabs.shopee.api.livestream;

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

import io.github.liroxlabs.shopee.api.livestream.model.request.AddItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.ApplyItemSetRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.BanUserCommentRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.CreateSessionRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.DeleteItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.DeleteShowItemRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.EndSessionRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetItemCountRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetItemSetItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetItemSetListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetLatestCommentListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetLikeItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetRecentItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetSessionDetailRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetSessionItemMetricRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetSessionMetricRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetShowItemRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.LivestreamItemEntry;
import io.github.liroxlabs.shopee.api.livestream.model.request.PostCommentRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.StartSessionRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UnbanUserCommentRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UpdateItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UpdateSessionRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UpdateShowItemRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UploadImageRequest;
import io.github.liroxlabs.shopee.api.livestream.model.response.CreateSessionResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetItemCountResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetItemSetItemListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetItemSetListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetItemListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetLatestCommentListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetLikeItemListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetRecentItemListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetSessionDetailResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetSessionItemMetricResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetSessionMetricResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetShowItemResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.LivestreamListItemEntry;
import io.github.liroxlabs.shopee.api.livestream.model.response.PostCommentResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.UploadImageResult;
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
 * End-to-end tests of the Livestream (v2.livestream.*) module against a
 * local {@link HttpServer}. Fixtures come from the official doc samples
 * in {@link LivestreamFixtures}.
 *
 * <p>These endpoints are <b>user</b> scoped: the common parameters carry
 * a {@code user_id} (90001) instead of a {@code shop_id}.
 */
class ShopeeLivestreamApiTest {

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
        cannedBodies.put("/api/v2/livestream/add_item_list",
                LivestreamFixtures.ADD_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/livestream/apply_item_set",
                LivestreamFixtures.APPLY_ITEM_SET_OK);
        cannedBodies.put("/api/v2/livestream/ban_user_comment",
                LivestreamFixtures.BAN_USER_COMMENT_OK);
        cannedBodies.put("/api/v2/livestream/create_session",
                LivestreamFixtures.CREATE_SESSION_OK);
        cannedBodies.put("/api/v2/livestream/delete_item_list",
                LivestreamFixtures.DELETE_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/livestream/delete_show_item",
                LivestreamFixtures.DELETE_SHOW_ITEM_OK);
        cannedBodies.put("/api/v2/livestream/end_session",
                LivestreamFixtures.END_SESSION_OK);
        cannedBodies.put("/api/v2/livestream/get_item_count",
                LivestreamFixtures.GET_ITEM_COUNT_OK);
        cannedBodies.put("/api/v2/livestream/get_item_list",
                LivestreamFixtures.GET_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/livestream/get_item_set_item_list",
                LivestreamFixtures.GET_ITEM_SET_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/livestream/get_item_set_list",
                LivestreamFixtures.GET_ITEM_SET_LIST_OK);
        cannedBodies.put("/api/v2/livestream/get_latest_comment_list",
                LivestreamFixtures.GET_LATEST_COMMENT_LIST_OK);
        cannedBodies.put("/api/v2/livestream/get_like_item_list",
                LivestreamFixtures.GET_LIKE_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/livestream/get_recent_item_list",
                LivestreamFixtures.GET_RECENT_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/livestream/get_session_detail",
                LivestreamFixtures.GET_SESSION_DETAIL_OK);
        cannedBodies.put("/api/v2/livestream/get_session_item_metric",
                LivestreamFixtures.GET_SESSION_ITEM_METRIC_OK);
        cannedBodies.put("/api/v2/livestream/get_session_metric",
                LivestreamFixtures.GET_SESSION_METRIC_OK);
        cannedBodies.put("/api/v2/livestream/get_show_item",
                LivestreamFixtures.GET_SHOW_ITEM_OK);
        cannedBodies.put("/api/v2/livestream/post_comment",
                LivestreamFixtures.POST_COMMENT_OK);
        cannedBodies.put("/api/v2/livestream/start_session",
                LivestreamFixtures.START_SESSION_OK);
        cannedBodies.put("/api/v2/livestream/unban_user_comment",
                LivestreamFixtures.UNBAN_USER_COMMENT_OK);
        cannedBodies.put("/api/v2/livestream/update_item_list",
                LivestreamFixtures.UPDATE_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/livestream/update_session",
                LivestreamFixtures.UPDATE_SESSION_OK);
        cannedBodies.put("/api/v2/livestream/update_show_item",
                LivestreamFixtures.UPDATE_SHOW_ITEM_OK);
        cannedBodies.put("/api/v2/livestream/upload_image",
                LivestreamFixtures.UPLOAD_IMAGE_OK);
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

    private ShopeeLivestreamApi api() {
        return new ShopeeLivestreamApi(newClient());
    }

    private ShopeeLivestreamApi registryApi() {
        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("user-main", host, USER_ID, USER_TOKEN))
                .build();
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .registry(registry)
                .build();
        return new ShopeeLivestreamApi(client);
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
    // session lifecycle
    // ------------------------------------------------------------------

    @Test
    void createSessionEndToEnd() {
        CreateSessionRequest req = CreateSessionRequest.builder()
                .title("test title")
                .description("test description")
                .coverImageUrl("https://cf.shopee.sg/file/cover")
                .isTest(true)
                .build();
        ShopeeApiResponse<CreateSessionResult> resp =
                api().createSession(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        CreateSessionResult data = resp.requireData();
        assertEquals(Long.valueOf(636732L), data.getSessionId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/create_session", c.path);
        commonParams(splitQuery(c.query));
        assertFalse(c.body.contains("\"session\":"));
        assertTrue(c.body.contains("\"title\":\"test title\""));
        assertTrue(c.body.contains("\"cover_image_url\":\"https://cf.shopee.sg/file/cover\""));
        assertTrue(c.body.contains("\"is_test\":true"));
    }

    @Test
    void updateSessionEndToEnd() {
        UpdateSessionRequest req = UpdateSessionRequest.builder()
                .sessionId(6236215L)
                .title("new title")
                .coverImageUrl("https://cf.shopee.sg/file/cover2")
                .isTest(false)
                .build();
        ShopeeApiResponse<Void> resp = api().updateSession(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/update_session", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
        assertTrue(c.body.contains("\"title\":\"new title\""));
        assertTrue(c.body.contains("\"is_test\":false"));
        assertFalse(c.body.contains("description"));
    }

    @Test
    void startSessionEndToEnd() {
        StartSessionRequest req = StartSessionRequest.builder()
                .sessionId(6236215L)
                .domainId(57L)
                .aiStream(true)
                .build();
        ShopeeApiResponse<Void> resp = api().startSession(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/start_session", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
        assertTrue(c.body.contains("\"domain_id\":57"));
        assertTrue(c.body.contains("\"ai_stream\":true"));
    }

    @Test
    void endSessionEndToEnd() {
        EndSessionRequest req = EndSessionRequest.builder()
                .sessionId(6236215L)
                .build();
        ShopeeApiResponse<Void> resp = api().endSession(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/end_session", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
    }

    @Test
    void getSessionDetailEndToEnd() {
        GetSessionDetailRequest req = GetSessionDetailRequest.builder()
                .sessionId(6236215L)
                .build();
        ShopeeApiResponse<GetSessionDetailResult> resp =
                api().getSessionDetail(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetSessionDetailResult data = resp.requireData();
        assertEquals(Long.valueOf(6236215L), data.getSessionId());
        assertEquals("test title", data.getTitle());
        assertEquals("test description", data.getDescription());
        assertEquals(Integer.valueOf(1), data.getStatus());
        assertFalse(data.getIsTest());
        assertEquals(Long.valueOf(1747651742003L), data.getCreateTime());
        assertEquals(Long.valueOf(1747651742003L), data.getUpdateTime());
        assertEquals(Long.valueOf(1747651742003L), data.getStartTime());
        assertEquals(Long.valueOf(1747651742003L), data.getEndTime());
        GetSessionDetailResult.StreamUrlListEntry urls = data.getStreamUrlList();
        assertEquals("rtmp://push-zl.lvb.test.shopee.co.id/live", urls.getPushUrl());
        assertEquals(Long.valueOf(57L), urls.getDomainId());
        assertNotNull(urls.getPlayUrl());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_session_detail", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("6236215", q.get("session_id"));
        assertEquals(6, q.size());
    }

    // ------------------------------------------------------------------
    // shopping bag items
    // ------------------------------------------------------------------

    @Test
    void addItemListEndToEnd() {
        AddItemListRequest req = AddItemListRequest.builder()
                .sessionId(6236215L)
                .itemList(Arrays.asList(
                        new LivestreamItemEntry(2312L, 321L)))
                .build();
        ShopeeApiResponse<Void> resp = api().addItemList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/add_item_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
        assertTrue(c.body.contains("\"item_id\":2312"));
        assertTrue(c.body.contains("\"shop_id\":321"));
    }

    @Test
    void deleteItemListEndToEnd() {
        DeleteItemListRequest req = DeleteItemListRequest.builder()
                .sessionId(6236215L)
                .itemList(Arrays.asList(
                        new LivestreamItemEntry(2312L, 321L)))
                .build();
        ShopeeApiResponse<Void> resp = api().deleteItemList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/delete_item_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
        assertTrue(c.body.contains("\"item_id\":2312"));
    }

    @Test
    void updateItemListEndToEnd() {
        UpdateItemListRequest req = UpdateItemListRequest.builder()
                .sessionId(6236215L)
                .itemList(Arrays.asList(
                        new LivestreamItemEntry(2312L, 321L)))
                .build();
        ShopeeApiResponse<Void> resp = api().updateItemList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/update_item_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
        assertTrue(c.body.contains("\"item_id\":2312"));
    }

    @Test
    void getItemCountEndToEnd() {
        GetItemCountRequest req = GetItemCountRequest.builder()
                .sessionId(6236215L)
                .build();
        ShopeeApiResponse<GetItemCountResult> resp =
                api().getItemCount(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemCountResult data = resp.requireData();
        assertEquals(Long.valueOf(10L), data.getItemCount());
        assertEquals(Long.valueOf(100L), data.getMaxItemCount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_item_count", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("6236215", q.get("session_id"));
        assertEquals(6, q.size());
    }

    @Test
    void getItemListEndToEnd() {
        GetItemListRequest req = GetItemListRequest.builder()
                .sessionId(6236215L)
                .offset(0)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetItemListResult> resp =
                api().getItemList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemListResult data = resp.requireData();
        assertTrue(data.getMore());
        assertEquals(Long.valueOf(0L), data.getNextOffset());
        assertEquals(1, data.getList().size());
        GetItemListResult.BagItemEntry item = data.getList().get(0);
        assertEquals(Long.valueOf(1L), item.getItemNo());
        assertEquals(Long.valueOf(123L), item.getItemId());
        assertEquals(Long.valueOf(123L), item.getShopId());
        assertEquals("test", item.getName());
        assertEquals("SGD", item.getPriceInfo().getCurrency());
        assertEquals(Double.valueOf(100.0), item.getPriceInfo().getCurrentPrice());
        assertEquals(Double.valueOf(120.0), item.getPriceInfo().getOriginalPrice());
        assertTrue(item.getAffiliateInfo().getIsCampaign());
        assertEquals("test", item.getAffiliateInfo().getCampaignMcnName());
        assertEquals(Long.valueOf(1735870969L), item.getAffiliateInfo().getCampaignStartTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_item_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("6236215", q.get("session_id"));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals(8, q.size());
    }

    @Test
    void updateShowItemEndToEnd() {
        UpdateShowItemRequest req = UpdateShowItemRequest.builder()
                .sessionId(6236215L)
                .itemId(123L)
                .shopId(123L)
                .build();
        ShopeeApiResponse<Void> resp = api().updateShowItem(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/update_show_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
        assertTrue(c.body.contains("\"item_id\":123"));
        assertTrue(c.body.contains("\"shop_id\":123"));
    }

    @Test
    void deleteShowItemEndToEnd() {
        DeleteShowItemRequest req = DeleteShowItemRequest.builder()
                .sessionId(6236215L)
                .build();
        ShopeeApiResponse<Void> resp = api().deleteShowItem(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/delete_show_item", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
    }

    @Test
    void getShowItemEndToEnd() {
        GetShowItemRequest req = GetShowItemRequest.builder()
                .sessionId(6236215L)
                .build();
        ShopeeApiResponse<GetShowItemResult> resp =
                api().getShowItem(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetShowItemResult data = resp.requireData();
        assertTrue(data.getHasShowItem());
        GetShowItemResult.ShowItemEntry item = data.getItem();
        assertEquals(Long.valueOf(1L), item.getItemNo());
        assertEquals(Long.valueOf(123L), item.getItemId());
        assertEquals(Long.valueOf(123L), item.getShopId());
        assertEquals("test", item.getName());
        assertEquals(Double.valueOf(100.0), item.getPriceInfo().getCurrentPrice());
        assertEquals(Double.valueOf(120.0), item.getPriceInfo().getOriginalPrice());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_show_item", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("6236215", q.get("session_id"));
        assertEquals(6, q.size());
    }

    // ------------------------------------------------------------------
    // liked / recent / item sets
    // ------------------------------------------------------------------

    @Test
    void getLikeItemListEndToEnd() {
        GetLikeItemListRequest req = GetLikeItemListRequest.builder()
                .offset(0)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetLikeItemListResult> resp =
                api().getLikeItemList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetLikeItemListResult data = resp.requireData();
        assertTrue(data.getMore());
        assertEquals(Integer.valueOf(0), data.getNextOffset());
        assertEquals(1, data.getList().size());
        LivestreamListItemEntry item = data.getList().get(0);
        assertEquals(Long.valueOf(0L), item.getItemId());
        assertEquals("-", item.getName());
        assertEquals(Double.valueOf(0.1), item.getPriceInfo().getCurrentPrice());
        assertTrue(item.getAffiliateInfo().getIsCampaign());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_like_item_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals(7, q.size());
    }

    @Test
    void getRecentItemListEndToEnd() {
        GetRecentItemListRequest req = GetRecentItemListRequest.builder()
                .offset(0)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetRecentItemListResult> resp =
                api().getRecentItemList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetRecentItemListResult data = resp.requireData();
        assertTrue(data.getMore());
        assertEquals(Long.valueOf(10L), data.getNextOffset());
        assertEquals(1, data.getList().size());
        LivestreamListItemEntry item = data.getList().get(0);
        assertEquals(Long.valueOf(1L), item.getItemId());
        assertEquals("test", item.getName());
        assertEquals(Double.valueOf(110.0), item.getPriceInfo().getOriginalPrice());
        assertEquals("mcn", item.getAffiliateInfo().getCampaignMcnName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_recent_item_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals(7, q.size());
    }

    @Test
    void getItemSetListEndToEnd() {
        GetItemSetListRequest req = GetItemSetListRequest.builder()
                .offset(0)
                .pageSize(10)
                .keyword("set")
                .build();
        ShopeeApiResponse<GetItemSetListResult> resp =
                api().getItemSetList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemSetListResult data = resp.requireData();
        assertTrue(data.getMore());
        assertEquals(Long.valueOf(10L), data.getNextOffset());
        assertEquals(1, data.getList().size());
        GetItemSetListResult.ItemSetEntry set = data.getList().get(0);
        assertEquals(Long.valueOf(1L), set.getItemSetId());
        assertEquals("set", set.getItemSetName());
        assertEquals(Long.valueOf(10L), set.getItemCount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_item_set_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals("set", q.get("keyword"));
        assertEquals(8, q.size());
    }

    @Test
    void getItemSetItemListEndToEnd() {
        GetItemSetItemListRequest req = GetItemSetItemListRequest.builder()
                .itemSetId(1L)
                .offset(0)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetItemSetItemListResult> resp =
                api().getItemSetItemList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemSetItemListResult data = resp.requireData();
        assertTrue(data.getMore());
        assertEquals(Long.valueOf(10L), data.getNextOffset());
        assertEquals(1, data.getList().size());
        LivestreamListItemEntry item = data.getList().get(0);
        assertEquals(Long.valueOf(1L), item.getItemId());
        assertEquals(Long.valueOf(1L), item.getShopId());
        assertEquals("test", item.getName());
        assertEquals(Double.valueOf(120.0), item.getPriceInfo().getOriginalPrice());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_item_set_item_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("item_set_id"));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals(8, q.size());
    }

    @Test
    void applyItemSetEndToEnd() {
        ApplyItemSetRequest req = ApplyItemSetRequest.builder()
                .sessionId(6236215L)
                .itemSetIds(Arrays.asList(1L, 2L, 3L))
                .build();
        ShopeeApiResponse<Void> resp = api().applyItemSet(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/apply_item_set", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
        assertTrue(c.body.contains("[1,2,3]"));
    }

    // ------------------------------------------------------------------
    // metrics
    // ------------------------------------------------------------------

    @Test
    void getSessionMetricEndToEnd() {
        GetSessionMetricRequest req = GetSessionMetricRequest.builder()
                .sessionId(6236215L)
                .build();
        ShopeeApiResponse<GetSessionMetricResult> resp =
                api().getSessionMetric(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetSessionMetricResult data = resp.requireData();
        assertEquals(Double.valueOf(1.0), data.getGmv());
        assertEquals(Long.valueOf(1L), data.getAtc());
        assertEquals(Double.valueOf(0.1), data.getCtr());
        assertEquals(Double.valueOf(0.1), data.getCo());
        assertEquals(Long.valueOf(1L), data.getOrders());
        assertEquals(Long.valueOf(1L), data.getCcu());
        assertEquals(Long.valueOf(1L), data.getEngageCcu1m());
        assertEquals(Long.valueOf(1L), data.getPeakCcu());
        assertEquals(Long.valueOf(1L), data.getLikes());
        assertEquals(Long.valueOf(1L), data.getComments());
        assertEquals(Long.valueOf(1L), data.getShares());
        assertEquals(Long.valueOf(1L), data.getViews());
        assertEquals(Long.valueOf(1L), data.getAvgViewingDuration());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_session_metric", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("6236215", q.get("session_id"));
        assertEquals(6, q.size());
    }

    @Test
    void getSessionItemMetricEndToEnd() {
        GetSessionItemMetricRequest req = GetSessionItemMetricRequest.builder()
                .sessionId(6236215L)
                .offset(0)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetSessionItemMetricResult> resp =
                api().getSessionItemMetric(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetSessionItemMetricResult data = resp.requireData();
        assertTrue(data.getMore());
        assertEquals(Integer.valueOf(10), data.getNextOffset());
        assertEquals(1, data.getList().size());
        GetSessionItemMetricResult.ItemMetricEntry entry = data.getList().get(0);
        assertEquals(Long.valueOf(1L), entry.getItem().getItemId());
        assertEquals(Long.valueOf(1L), entry.getItem().getShopId());
        assertEquals("test item", entry.getItem().getName());
        assertEquals("SGD", entry.getItem().getPriceInfo().getCurrency());
        assertEquals(Long.valueOf(1L), entry.getMetric().getItemClicks());
        assertEquals(Long.valueOf(1L), entry.getMetric().getAtc());
        assertEquals(Long.valueOf(1L), entry.getMetric().getSoldItems());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_session_item_metric", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("6236215", q.get("session_id"));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals(8, q.size());
    }

    // ------------------------------------------------------------------
    // comments
    // ------------------------------------------------------------------

    @Test
    void getLatestCommentListEndToEnd() {
        GetLatestCommentListRequest req = GetLatestCommentListRequest.builder()
                .sessionId(6236215L)
                .offset(0)
                .build();
        ShopeeApiResponse<GetLatestCommentListResult> resp =
                api().getLatestCommentList(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        GetLatestCommentListResult data = resp.requireData();
        assertEquals(Integer.valueOf(321231), data.getNextOffset());
        assertEquals(1, data.getList().size());
        GetLatestCommentListResult.CommentEntry comment = data.getList().get(0);
        assertEquals(Long.valueOf(273887178L), comment.getCommentId());
        assertEquals("hello", comment.getContent());
        assertEquals(Long.valueOf(1747744785L), comment.getTimestamp());
        assertEquals(Long.valueOf(123L), comment.getUserId());
        assertEquals("user1", comment.getUsername());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/livestream/get_latest_comment_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("6236215", q.get("session_id"));
        assertEquals("0", q.get("offset"));
        assertEquals(7, q.size());
    }

    @Test
    void postCommentEndToEnd() {
        PostCommentRequest req = PostCommentRequest.builder()
                .sessionId(6236215L)
                .content("hello")
                .build();
        ShopeeApiResponse<PostCommentResult> resp =
                api().postComment(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        PostCommentResult data = resp.requireData();
        assertNull(data.getCommentId()); // official sample returns an empty object

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/post_comment", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"session_id\":6236215"));
        assertTrue(c.body.contains("\"content\":\"hello\""));
    }

    @Test
    void banUserCommentEndToEnd() {
        BanUserCommentRequest req = BanUserCommentRequest.builder()
                .sessionId(6236215L)
                .banUserId(2L)
                .build();
        ShopeeApiResponse<Void> resp = api().banUserComment(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/ban_user_comment", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"ban_user_id\":2"));
    }

    @Test
    void unbanUserCommentEndToEnd() {
        UnbanUserCommentRequest req = UnbanUserCommentRequest.builder()
                .sessionId(6236215L)
                .unbanUserId(2L)
                .build();
        ShopeeApiResponse<Void> resp = api().unbanUserComment(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/unban_user_comment", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"unban_user_id\":2"));
    }

    // ------------------------------------------------------------------
    // image upload (multipart)
    // ------------------------------------------------------------------

    @Test
    void uploadImageEndToEnd() throws IOException {
        byte[] bytes = "fake-png-bytes".getBytes(StandardCharsets.UTF_8);
        UploadImageRequest req = UploadImageRequest.builder()
                .fileBytes(bytes)
                .fileName("cover.png")
                .build();
        ShopeeApiResponse<UploadImageResult> resp =
                api().uploadImage(req, USER_ID, USER_TOKEN);

        assertTrue(resp.isSuccess());
        UploadImageResult data = resp.requireData();
        assertEquals("https://cf.shopee.sg/file/id-11134104-7r98o-m9y7ly25ngg927",
                data.getImageUrl());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/livestream/upload_image", c.path);
        commonParams(splitQuery(c.query));
        assertNotNull(c.contentType);
        assertTrue(c.contentType.startsWith("multipart/form-data"));
        assertTrue(c.body.contains("name=\"image\""));
        assertTrue(c.body.contains("filename=\"cover.png\""));
        assertTrue(c.body.contains("fake-png-bytes"));
    }

    // ------------------------------------------------------------------
    // registry resolution (user domain)
    // ------------------------------------------------------------------

    @Test
    void userIdOverloadResolvesFromRegistry() {
        GetItemCountRequest req = GetItemCountRequest.builder()
                .sessionId(6236215L)
                .build();
        ShopeeApiResponse<GetItemCountResult> resp =
                registryApi().getItemCount(req, USER_ID);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(10L), resp.requireData().getItemCount());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("6236215", q.get("session_id"));
    }

    @Test
    void userAliasOverloadResolvesFromRegistry() {
        GetItemCountRequest req = GetItemCountRequest.builder()
                .sessionId(6236215L)
                .build();
        ShopeeApiResponse<GetItemCountResult> resp =
                registryApi().getItemCount(req, "user-main");

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(10L), resp.requireData().getItemCount());

        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownUserAliasFails() {
        GetItemCountRequest req = GetItemCountRequest.builder()
                .sessionId(6236215L)
                .build();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getItemCount(req, "user-ghost"));
        assertTrue(e.getMessage().contains("user-ghost"));
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void createSessionRequiresTitleAndCover() {
        assertThrows(IllegalArgumentException.class,
                () -> CreateSessionRequest.builder()
                        .coverImageUrl("https://cf.shopee.sg/file/cover")
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> CreateSessionRequest.builder()
                        .title("t")
                        .build());
    }

    @Test
    void createSessionRejectsLongTitle() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 201; i++) {
            sb.append('a');
        }
        assertThrows(IllegalArgumentException.class,
                () -> CreateSessionRequest.builder()
                        .title(sb.toString())
                        .coverImageUrl("https://cf.shopee.sg/file/cover")
                        .build());
    }

    @Test
    void updateSessionRequiresIsTest() {
        assertThrows(IllegalArgumentException.class,
                () -> UpdateSessionRequest.builder()
                        .sessionId(1L)
                        .title("t")
                        .coverImageUrl("https://cf.shopee.sg/file/cover")
                        .build());
    }

    @Test
    void postCommentRequiresContent() {
        assertThrows(IllegalArgumentException.class,
                () -> PostCommentRequest.builder()
                        .sessionId(1L)
                        .content("")
                        .build());
    }

    @Test
    void postCommentRejectsLongContent() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 151; i++) {
            sb.append('x');
        }
        assertThrows(IllegalArgumentException.class,
                () -> PostCommentRequest.builder()
                        .sessionId(1L)
                        .content(sb.toString())
                        .build());
    }

    @Test
    void addItemListRequiresCompleteEntries() {
        assertThrows(IllegalArgumentException.class,
                () -> AddItemListRequest.builder()
                        .sessionId(1L)
                        .itemList(Collections.emptyList())
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> AddItemListRequest.builder()
                        .sessionId(1L)
                        .itemList(Arrays.asList(new LivestreamItemEntry(1L, null)))
                        .build());
    }

    @Test
    void applyItemSetRequiresIds() {
        assertThrows(IllegalArgumentException.class,
                () -> ApplyItemSetRequest.builder()
                        .sessionId(1L)
                        .itemSetIds(Collections.emptyList())
                        .build());
    }

    @Test
    void paginationValidated() {
        assertThrows(IllegalArgumentException.class,
                () -> GetItemListRequest.builder()
                        .sessionId(1L)
                        .offset(-1)
                        .pageSize(10)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetItemListRequest.builder()
                        .sessionId(1L)
                        .offset(0)
                        .pageSize(0)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> GetItemListRequest.builder()
                        .sessionId(1L)
                        .offset(0)
                        .pageSize(101)
                        .build());
    }

    @Test
    void uploadImageRequiresFile() {
        assertThrows(IllegalArgumentException.class,
                UploadImageRequest.builder()::build);
    }
}