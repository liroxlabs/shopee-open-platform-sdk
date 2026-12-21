package io.github.liroxlabs.shopee.api.followprize;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.followprize.model.request.AddFollowPrizeRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.DeleteFollowPrizeRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.EndFollowPrizeRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.GetFollowPrizeDetailRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.GetFollowPrizeListRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.UpdateFollowPrizeRequest;
import io.github.liroxlabs.shopee.api.followprize.model.response.AddFollowPrizeResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.DeleteFollowPrizeResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.EndFollowPrizeResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.GetFollowPrizeDetailResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.GetFollowPrizeListResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.UpdateFollowPrizeResult;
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
 * End-to-end tests of the FollowPrize (v2.follow_prize.*) module against a
 * local {@link HttpServer}. Fixtures come from the official doc samples in
 * {@link FollowPrizeFixtures}.
 */
class ShopeeFollowPrizeApiTest {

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
        cannedBodies.put("/api/v2/follow_prize/add_follow_prize",
                FollowPrizeFixtures.ADD_FOLLOW_PRIZE_OK);
        cannedBodies.put("/api/v2/follow_prize/delete_follow_prize",
                FollowPrizeFixtures.DELETE_FOLLOW_PRIZE_OK);
        cannedBodies.put("/api/v2/follow_prize/end_follow_prize",
                FollowPrizeFixtures.END_FOLLOW_PRIZE_OK);
        cannedBodies.put("/api/v2/follow_prize/get_follow_prize_detail",
                FollowPrizeFixtures.GET_FOLLOW_PRIZE_DETAIL_OK);
        cannedBodies.put("/api/v2/follow_prize/get_follow_prize_list",
                FollowPrizeFixtures.GET_FOLLOW_PRIZE_LIST_OK);
        cannedBodies.put("/api/v2/follow_prize/update_follow_prize",
                FollowPrizeFixtures.UPDATE_FOLLOW_PRIZE_OK);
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

    private ShopeeFollowPrizeApi api() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
        return new ShopeeFollowPrizeApi(client);
    }

    private ShopeeFollowPrizeApi registryApi() {
        ShopRegistry registry = ShopRegistry.builder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .shop(ShopConfig.of("main", host, SHOP_ID, SHOP_TOKEN))
                .build();
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .registry(registry)
                .build();
        return new ShopeeFollowPrizeApi(client);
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
    // e2e
    // ------------------------------------------------------------------

    @Test
    void addFollowPrizeEndToEnd() {
        AddFollowPrizeRequest req = AddFollowPrizeRequest.builder()
                .followPrizeName("shop_follow_prize_1")
                .startTime(1621844677L)
                .endTime(1621944677L)
                .usageQuantity(2000)
                .minSpend(200.0D)
                .rewardType(1)
                .discountAmount(50.0D)
                .build();
        ShopeeApiResponse<AddFollowPrizeResult> resp =
                api().addFollowPrize(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddFollowPrizeResult data = resp.requireData();
        assertEquals(Integer.valueOf(2365452), data.getCampaginId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/follow_prize/add_follow_prize", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"follow_prize_name\":\"shop_follow_prize_1\""));
        assertTrue(c.body.contains("\"start_time\":1621844677"));
        assertTrue(c.body.contains("\"usage_quantity\":2000"));
        assertTrue(c.body.contains("\"min_spend\":200.0"));
        assertTrue(c.body.contains("\"reward_type\":1"));
        assertTrue(c.body.contains("\"discount_amount\":50.0"));
        assertTrue(!c.body.contains("\"percentage\""));
        assertTrue(!c.body.contains("\"max_price\""));
    }

    @Test
    void deleteFollowPrizeEndToEnd() {
        DeleteFollowPrizeRequest req = DeleteFollowPrizeRequest.builder()
                .campaignId(24255)
                .build();
        ShopeeApiResponse<DeleteFollowPrizeResult> resp =
                api().deleteFollowPrize(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Integer.valueOf(24255), resp.requireData().getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/follow_prize/delete_follow_prize", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":24255"));
    }

    @Test
    void endFollowPrizeEndToEnd() {
        EndFollowPrizeRequest req = EndFollowPrizeRequest.builder()
                .campaignId(324343)
                .build();
        ShopeeApiResponse<EndFollowPrizeResult> resp =
                api().endFollowPrize(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Integer.valueOf(324343), resp.requireData().getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/follow_prize/end_follow_prize", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":324343"));
    }

    @Test
    void updateFollowPrizeEndToEnd() {
        UpdateFollowPrizeRequest req = UpdateFollowPrizeRequest.builder()
                .followPrizeName("shop_follow_prize")
                .campaignId(123344)
                .startTime(1655341211L)
                .endTime(1657760411L)
                .usageQuantity(2000)
                .minSpend(200.0D)
                .build();
        ShopeeApiResponse<UpdateFollowPrizeResult> resp =
                api().updateFollowPrize(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Integer.valueOf(123344), resp.requireData().getCampaignId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/follow_prize/update_follow_prize", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"campaign_id\":123344"));
    }

    @Test
    void getFollowPrizeDetailEndToEnd() {
        GetFollowPrizeDetailRequest req = GetFollowPrizeDetailRequest.builder()
                .campaignId(1551)
                .build();
        ShopeeApiResponse<GetFollowPrizeDetailResult> resp =
                api().getFollowPrizeDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetFollowPrizeDetailResult data = resp.requireData();
        assertEquals("ongoing", data.getCampaignStatus());
        assertEquals(Integer.valueOf(1551), data.getCampaignId());
        assertEquals(Integer.valueOf(100), data.getUsageQuantity());
        assertEquals(Long.valueOf(1655891400L), data.getStartTime());
        assertEquals(Long.valueOf(1656581220L), data.getEndTime());
        assertEquals(Double.valueOf(100.0D), data.getMinSpend());
        assertEquals(Integer.valueOf(3), data.getRewardType());
        assertEquals("follow prize01", data.getFollowPrizeName());
        assertEquals(Integer.valueOf(1), data.getPercentage());
        assertEquals(Double.valueOf(20.0D), data.getMaxPrice());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/follow_prize/get_follow_prize_detail", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1551", q.get("campaign_id"));
        assertEquals(6, q.size());
    }

    @Test
    void getFollowPrizeListEndToEnd() {
        GetFollowPrizeListRequest req = GetFollowPrizeListRequest.builder()
                .pageNo(1)
                .pageSize(100)
                .status(GetFollowPrizeListRequest.STATUS_UPCOMING)
                .build();
        ShopeeApiResponse<GetFollowPrizeListResult> resp =
                api().getFollowPrizeList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetFollowPrizeListResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(1, data.getFollowPrizeList().size());
        GetFollowPrizeListResult.FollowPrizeEntry entry = data.getFollowPrizeList().get(0);
        assertEquals(Integer.valueOf(27), entry.getCampaignId());
        assertEquals("upcoming", entry.getCampaignStatus());
        assertEquals("shop_follow_prize3", entry.getFollowPrizeName());
        assertEquals(Long.valueOf(1655341211L), entry.getStartTime());
        assertEquals(Integer.valueOf(2000), entry.getUsageQuantity());
        assertEquals(Integer.valueOf(0), entry.getClaimed());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/follow_prize/get_follow_prize_list", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("page_no"));
        assertEquals("100", q.get("page_size"));
        assertEquals("upcoming", q.get("status"));
        assertEquals(8, q.size());
    }

    // ------------------------------------------------------------------
    // ShopRegistry overloads
    // ------------------------------------------------------------------

    @Test
    void shopIdOverloadResolvesFromRegistry() {
        GetFollowPrizeDetailResult data = registryApi().getFollowPrizeDetail(
                GetFollowPrizeDetailRequest.builder().campaignId(1551).build(), SHOP_ID)
                        .requireData();

        assertEquals(Integer.valueOf(1551), data.getCampaignId());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(6, q.size());
    }

    @Test
    void shopAliasOverloadResolvesFromRegistry() {
        GetFollowPrizeDetailResult data = registryApi().getFollowPrizeDetail(
                GetFollowPrizeDetailRequest.builder().campaignId(1551).build(), "main")
                        .requireData();

        assertEquals(Integer.valueOf(1551), data.getCampaignId());

        CapturedRequest c = captured.get(0);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unknownShopAliasFails() {
        GetFollowPrizeDetailRequest req = GetFollowPrizeDetailRequest.builder()
                .campaignId(1551)
                .build();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registryApi().getFollowPrizeDetail(req, "ghost"));
        assertTrue(e.getMessage().contains("ghost"));
        assertTrue(captured.isEmpty());
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void addFollowPrizeValidatesBaseFields() {
        assertThrows(IllegalArgumentException.class,
                () -> AddFollowPrizeRequest.builder()
                        .followPrizeName("abcdefghijklmnopqrstu")
                        .startTime(10L).endTime(20L)
                        .usageQuantity(10).minSpend(1.0D)
                        .rewardType(1).discountAmount(1.0D)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> AddFollowPrizeRequest.builder()
                        .followPrizeName("ok")
                        .startTime(20L).endTime(10L)
                        .usageQuantity(10).minSpend(1.0D)
                        .rewardType(1).discountAmount(1.0D)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> AddFollowPrizeRequest.builder()
                        .followPrizeName("ok")
                        .startTime(10L).endTime(20L)
                        .usageQuantity(0).minSpend(1.0D)
                        .rewardType(1).discountAmount(1.0D)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> AddFollowPrizeRequest.builder()
                        .followPrizeName("ok")
                        .startTime(10L).endTime(20L)
                        .usageQuantity(10).minSpend(1.0D)
                        .rewardType(4).discountAmount(1.0D)
                        .build());
    }

    @Test
    void addFollowPrizeValidatesRewardFields() {
        // type 1 without discount_amount
        assertThrows(IllegalArgumentException.class,
                () -> AddFollowPrizeRequest.builder()
                        .followPrizeName("ok")
                        .startTime(10L).endTime(20L)
                        .usageQuantity(10).minSpend(1.0D)
                        .rewardType(1)
                        .build());
        // type 2 without percentage and max_price
        assertThrows(IllegalArgumentException.class,
                () -> AddFollowPrizeRequest.builder()
                        .followPrizeName("ok")
                        .startTime(10L).endTime(20L)
                        .usageQuantity(10).minSpend(1.0D)
                        .rewardType(2)
                        .build());
        // type 3 without percentage
        assertThrows(IllegalArgumentException.class,
                () -> AddFollowPrizeRequest.builder()
                        .followPrizeName("ok")
                        .startTime(10L).endTime(20L)
                        .usageQuantity(10).minSpend(1.0D)
                        .rewardType(3)
                        .build());
        // valid type 3
        assertNotNull(AddFollowPrizeRequest.builder()
                .followPrizeName("ok")
                .startTime(10L).endTime(20L)
                .usageQuantity(10).minSpend(1.0D)
                .rewardType(3)
                .percentage(2)
                .build().toPayload());
    }

    @Test
    void singleIdRequestsValidateId() {
        assertThrows(IllegalArgumentException.class,
                () -> DeleteFollowPrizeRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> EndFollowPrizeRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> GetFollowPrizeDetailRequest.builder().build());
        assertNotNull(DeleteFollowPrizeRequest.builder().campaignId(1).build().toPayload());
        assertNotNull(EndFollowPrizeRequest.builder().campaignId(1).build().toPayload());
        assertNotNull(GetFollowPrizeDetailRequest.builder().campaignId(1).build().toQueryParams());
    }

    @Test
    void listAndUpdateRequestsValidate() {
        assertThrows(IllegalArgumentException.class,
                () -> GetFollowPrizeListRequest.builder()
                        .pageNo(0).pageSize(10).status("upcoming").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetFollowPrizeListRequest.builder()
                        .pageNo(1).pageSize(101).status("upcoming").build());
        assertThrows(IllegalArgumentException.class,
                () -> GetFollowPrizeListRequest.builder()
                        .pageNo(1).pageSize(10).status("bogus").build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateFollowPrizeRequest.builder()
                        .followPrizeName("")
                        .campaignId(1)
                        .startTime(10L).endTime(20L)
                        .usageQuantity(10).minSpend(1.0D)
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> UpdateFollowPrizeRequest.builder()
                        .followPrizeName("ok")
                        .startTime(10L).endTime(20L)
                        .usageQuantity(10).minSpend(1.0D)
                        .build());
    }
}