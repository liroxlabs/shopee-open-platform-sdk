package io.github.liroxlabs.shopee.api.chat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.chat.model.request.DeleteConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.DeleteMessageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetConversationListRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetCsatMsgDetailsRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetMessageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetOneConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetUnreadConversationCountRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.GetVideoUploadResultRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.MuteConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.PinConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.ReadConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.SendMessageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.SendAutoreplyMessageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UnmuteConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UnpinConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UnreadConversationRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UploadImageRequest;
import io.github.liroxlabs.shopee.api.chat.model.request.UploadVideoRequest;
import io.github.liroxlabs.shopee.api.chat.model.response.ConversationEntry;
import io.github.liroxlabs.shopee.api.chat.model.response.GetConversationListResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetCsatMsgDetailsResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetMessageResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetOneConversationResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetUnreadConversationCountResult;
import io.github.liroxlabs.shopee.api.chat.model.response.GetVideoUploadResultResult;
import io.github.liroxlabs.shopee.api.chat.model.response.MessageEntry;
import io.github.liroxlabs.shopee.api.chat.model.response.SendMessageResult;
import io.github.liroxlabs.shopee.api.chat.model.response.SendAutoreplyMessageResult;
import io.github.liroxlabs.shopee.api.chat.model.response.UploadImageResult;
import io.github.liroxlabs.shopee.api.chat.model.response.UploadVideoResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the chat (sellerchat) module against a local
 * {@link HttpServer}.
 */
class ShopeeChatApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples; get_message and
    // get_video_upload_result have no official sample and are
    // constructed from the parameter tree)
    // ------------------------------------------------------------------

    private static final String GET_MESSAGE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6\","
                    + "\"response\":{\"messages\":["
                    + "{\"message_id\":\"2064780411604648076\",\"message_type\":\"text\","
                    + "\"from_id\":9030508,\"from_shop_id\":0,\"to_id\":1238762,\"to_shop_id\":1238762,"
                    + "\"conversation_id\":\"38732689394223980\",\"created_timestamp\":1614853200,"
                    + "\"region\":\"SG\",\"status\":\"normal\",\"source\":\"new_webchat\","
                    + "\"content\":{\"text\":\"hi\"},\"message_option\":0},"
                    + "{\"message_id\":\"2063269119293227148\",\"message_type\":\"image\","
                    + "\"from_id\":1200954207,\"from_shop_id\":0,\"to_id\":1238762,\"to_shop_id\":1238762,"
                    + "\"conversation_id\":\"38732689394223980\",\"created_timestamp\":1614132560,"
                    + "\"region\":\"SG\",\"status\":\"normal\",\"source\":\"android\","
                    + "\"content\":{\"url\":\"https://cf.shopee.sg/file/0375cad334948af20f1840e1b89d3180\","
                    + "\"thumb_height\":220,\"thumb_width\":330,\"file_server_id\":123456},"
                    + "\"message_option\":0}],"
                    + "\"page_result\":{\"next_offset\":\"2063269119293227148\",\"page_size\":2}}}";

    private static final String SEND_MESSAGE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"de00f169-e0bb-46ea-9939-62ed8fad4b64\","
                    + "\"response\":{\"message_id\":\"2065633925008539788\",\"to_id\":9018093,"
                    + "\"message_type\":\"text\",\"content\":{\"text\":\"hi\"},"
                    + "\"conversation_id\":38732414516304685,\"created_timestamp\":1615260187,"
                    + "\"message_option\":6464}}";

    private static final String CONV_LIST_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"167c9737-c36a-4701-869d-8930157de2af\","
                    + "\"response\":{\"page_result\":{\"page_size\":5,"
                    + "\"next_cursor\":{\"next_message_time_nano\":\"1612792485343461649\","
                    + "\"conversation_id\":\"0\"},\"more\":true},"
                    + "\"conversations\":["
                    + "{\"conversation_id\":\"38732689394223980\",\"to_id\":9030508,"
                    + "\"to_name\":\"tsx_buyer1003\",\"to_avatar\":\"\",\"shop_id\":1238762,"
                    + "\"unread_count\":0,\"pinned\":false,\"mute\":false,"
                    + "\"last_read_message_id\":\"2064780411604648076\","
                    + "\"latest_message_id\":\"2064780411604648076\",\"latest_message_type\":\"text\","
                    + "\"latest_message_content\":{\"text\":\"hi\"},"
                    + "\"latest_message_from_id\":9030508,\"last_message_timestamp\":1614853200441470571,"
                    + "\"last_message_option\":16512,\"max_general_option_hide_time\":\"9223372036854775\"},"
                    + "{\"conversation_id\":\"38732690586147679\",\"to_id\":1200954207,"
                    + "\"to_name\":\"testsgymt.sg\",\"to_avatar\":\"\",\"shop_id\":1238762,"
                    + "\"unread_count\":0,\"pinned\":false,\"mute\":false,"
                    + "\"last_read_message_id\":\"2063269119293227148\","
                    + "\"latest_message_id\":\"2063269119293227148\",\"latest_message_type\":\"product\","
                    + "\"latest_message_content\":null,"
                    + "\"latest_message_from_id\":1200954207,\"last_message_timestamp\":1614132560106927110,"
                    + "\"last_message_option\":0,\"max_general_option_hide_time\":\"9223372036854775\"},"
                    + "{\"conversation_id\":\"38732689394223977\",\"to_id\":9030505,"
                    + "\"to_name\":\"tsx_buyer1000\","
                    + "\"to_avatar\":\"https://cf.shopee.sg/file/0375cad334948af20f1840e1b89d3180\","
                    + "\"shop_id\":1238762,\"unread_count\":8,\"pinned\":false,\"mute\":false,"
                    + "\"last_read_message_id\":\"2052121489177706636\","
                    + "\"latest_message_id\":\"2060458778819657868\",\"latest_message_type\":\"text\","
                    + "\"latest_message_content\":{\"text\":\"11\"},"
                    + "\"latest_message_from_id\":9030505,\"last_message_timestamp\":1612792485343461649,"
                    + "\"last_message_option\":0,\"max_general_option_hide_time\":\"9223372036854775\"}"
                    + "]}}";

    private static final String ONE_CONV_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"46734cfb546fa7615311704bb05b8620\","
                    + "\"response\":{\"conversation_id\":\"310858248266896841\","
                    + "\"last_message_option\":0,\"last_message_timestamp\":1668071463120639000,"
                    + "\"last_read_message_id\":\"2181170212812276081\","
                    + "\"latest_message_content\":{\"text\":\"thanks for your order\"},"
                    + "\"latest_message_from_id\":72377326,\"latest_message_id\":\"2181170212812276081\","
                    + "\"latest_message_type\":\"text\","
                    + "\"max_general_option_hide_time\":\"9223372036854775\",\"mute\":false,"
                    + "\"pinned\":false,\"shop_id\":72375863,"
                    + "\"to_avatar\":\"https://cf.shopee.co.id/file/b49a03f405b5a4d56bf11943d078bbf1\","
                    + "\"to_id\":124966345,\"to_name\":\"jsgage\",\"unread_count\":0}}";

    private static final String UNREAD_COUNT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"7e2559b4-b9d8-4783-8bd4-3c49e1163ccd\","
                    + "\"response\":{\"total_unread_count\":2}}";

    private static final String EMPTY_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"85450489784f7f8d699658fa1a79e7d7\","
                    + "\"response\":{}}";

    private static final String UPLOAD_IMAGE_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"9ebdca61cadb02bc00b293ec45048a20\","
                    + "\"response\":{\"file_server_id\":0,\"thumb_height\":220,\"thumb_width\":330,"
                    + "\"thumbnail\":\"https://cf.shopee.com.my/file/633bfa78283de791d5d6766d0226421c_tn_dynamic\","
                    + "\"url\":\"https://cf.shopee.com.my/file/633bfa78283de791d5d6766d0226421c\","
                    + "\"url_hash\":\"633bfa78283de791d5d6766d0226421c\"}}";

    private static final String AUTOREPLY_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"37bd89a9ff78b262fe24f0f5850521ec\","
                    + "\"response\":{\"message_id\":\"4174936137354281225\",\"to_id\":100747943,"
                    + "\"message_type\":\"text\","
                    + "\"content\":{\"text\":\"Hello, thank you for reaching out!\"},"
                    + "\"conversation_id\":430805642459040423,\"created_timestamp\":1645425060,"
                    + "\"message_option\":129,\"source_content\":{}}}";

    private static final String UPLOAD_VIDEO_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"cbeffee284ffb828585462daf489b220\","
                    + "\"response\":{\"vid\":\"vid-123456\"}}";

    private static final String VIDEO_RESULT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"cbeffee284ffb828585462daf489b220\","
                    + "\"response\":{\"status\":\"successful\",\"size\":123456,\"height\":720,"
                    + "\"width\":1280,"
                    + "\"thumbnail\":\"https://cf.shopee.sg/file/tn-dynamic\",\"video\":\"https://cf.shopee.sg/file/video\","
                    + "\"duration\":5000}}";

    private static final String CSAT_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f347afabd5b65f41bea12b6700:05000263e26a8780:040000057b3376e3\","
                    + "\"response\":{\"data\":[{\"conversation_id\":3438828968978327073,"
                    + "\"seller_csat_card_message_id\":2373579973510742386,"
                    + "\"message_id_list\":[2373468189030170993,2373468255264555377,"
                    + "2373579973510742386]}],\"conversation_total_count\":10,\"has_more\":true}}";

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
        cannedBodies.put("/api/v2/sellerchat/get_message", GET_MESSAGE_OK);
        cannedBodies.put("/api/v2/sellerchat/send_message", SEND_MESSAGE_OK);
        cannedBodies.put("/api/v2/sellerchat/get_conversation_list", CONV_LIST_OK);
        cannedBodies.put("/api/v2/sellerchat/get_one_conversation", ONE_CONV_OK);
        cannedBodies.put("/api/v2/sellerchat/delete_conversation", EMPTY_OK);
        cannedBodies.put("/api/v2/sellerchat/get_unread_conversation_count", UNREAD_COUNT_OK);
        cannedBodies.put("/api/v2/sellerchat/pin_conversation", EMPTY_OK);
        cannedBodies.put("/api/v2/sellerchat/unpin_conversation", EMPTY_OK);
        cannedBodies.put("/api/v2/sellerchat/read_conversation", EMPTY_OK);
        cannedBodies.put("/api/v2/sellerchat/unread_conversation", EMPTY_OK);
        cannedBodies.put("/api/v2/sellerchat/upload_image", UPLOAD_IMAGE_OK);
        cannedBodies.put("/api/v2/sellerchat/send_autoreply_message", AUTOREPLY_OK);
        cannedBodies.put("/api/v2/sellerchat/mute_conversation", EMPTY_OK);
        cannedBodies.put("/api/v2/sellerchat/unmute_conversation", EMPTY_OK);
        cannedBodies.put("/api/v2/sellerchat/delete_message", EMPTY_OK);
        cannedBodies.put("/api/v2/sellerchat/upload_video", UPLOAD_VIDEO_OK);
        cannedBodies.put("/api/v2/sellerchat/get_video_upload_result", VIDEO_RESULT_OK);
        cannedBodies.put("/api/v2/sellerchat/get_csat_msg_details", CSAT_OK);
    }

    @AfterEach
    void stopServer() {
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

    private static Map<String, String> splitQuery(String query) {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (query == null) {
            return m;
        }
        for (String pair : query.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0) {
                m.put(pair.substring(0, i), pair.substring(i + 1));
            }
        }
        return m;
    }

    private static Map<String, String> commonParams(Map<String, String> q) {
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertEquals(String.valueOf(SHOP_ID), q.get("shop_id"));
        assertEquals(SHOP_TOKEN, q.get("access_token"));
        assertTrue(q.get("timestamp") != null, "timestamp");
        assertTrue(q.get("sign") != null, "sign");
        return q;
    }

    private static File tempFile(String suffix, byte[] bytes) throws IOException {
        File f = File.createTempFile("chat-test", suffix);
        f.deleteOnExit();
        FileOutputStream out = new FileOutputStream(f);
        out.write(bytes);
        out.close();
        return f;
    }

    // ------------------------------------------------------------------
    // endpoints
    // ------------------------------------------------------------------

    @Test
    void getMessageEndToEnd() throws IOException {
        ShopeeApiResponse<GetMessageResult> resp = new ShopeeChatApi(newClient())
                .getMessage(GetMessageRequest.builder()
                        .conversationId(948255757271305L)
                        .pageSize(2)
                        .messageIdList(Arrays.asList(4224948255757271305L, 4224948255757271309L))
                        .build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetMessageResult data = resp.requireData();
        assertEquals(2, data.getMessages().size());
        MessageEntry m0 = data.getMessages().get(0);
        assertEquals("2064780411604648076", m0.getMessageId());
        assertEquals("text", m0.getMessageType());
        assertEquals(Long.valueOf(9030508L), m0.getFromId());
        assertEquals("38732689394223980", m0.getConversationId());
        assertEquals("hi", m0.getContent().getText());
        MessageEntry m1 = data.getMessages().get(1);
        assertEquals("image", m1.getMessageType());
        assertEquals(Integer.valueOf(220), m1.getContent().getThumbHeight());
        assertEquals("2063269119293227148", data.getPageResult().getNextOffset());
        assertEquals(Integer.valueOf(2), data.getPageResult().getPageSize());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("948255757271305", q.get("conversation_id"));
        assertEquals("2", q.get("page_size"));
        assertEquals("0", q.get("business_type"));
        assertTrue(c.query.contains("message_id_list=4224948255757271305"), c.query);
        assertTrue(c.query.contains("message_id_list=4224948255757271309"), c.query);
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void sendMessageEndToEnd() {
        SendMessageRequest.MessageContentRequest content =
                new SendMessageRequest.MessageContentRequest();
        content.setText("hi");
        SendMessageRequest req = SendMessageRequest.builder()
                .toId(9018093L)
                .messageType("text")
                .content(content)
                .build();
        ShopeeApiResponse<SendMessageResult> resp = new ShopeeChatApi(newClient())
                .sendMessage(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SendMessageResult data = resp.requireData();
        assertEquals("2065633925008539788", data.getMessageId());
        assertEquals(Long.valueOf(9018093L), data.getToId());
        assertEquals("text", data.getMessageType());
        assertEquals("hi", data.getContent().getText());
        assertEquals(Long.valueOf(38732414516304685L), data.getConversationId());
        assertEquals(Long.valueOf(1615260187L), data.getCreatedTimestamp());
        assertEquals(Integer.valueOf(6464), data.getMessageOption());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/sellerchat/send_message", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.contentType.contains("application/json"), String.valueOf(c.contentType));
        assertTrue(c.body.contains("\"to_id\":9018093"), c.body);
        assertTrue(c.body.contains("\"message_type\":\"text\""), c.body);
        assertTrue(c.body.contains("\"content\":{\"text\":\"hi\"}"), c.body);
    }

    @Test
    void getConversationListEndToEnd() {
        ShopeeApiResponse<GetConversationListResult> resp = new ShopeeChatApi(newClient())
                .getConversationList(GetConversationListRequest.builder()
                        .direction("older").type("all").pageSize(5).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetConversationListResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getPageResult().getMore());
        assertEquals(Integer.valueOf(5), data.getPageResult().getPageSize());
        assertEquals("1612792485343461649",
                data.getPageResult().getNextCursor().getNextMessageTimeNano());
        assertEquals(3, data.getConversations().size());
        ConversationEntry conv0 =
                data.getConversations().get(0);
        assertEquals("38732689394223980", conv0.getConversationId());
        assertEquals("tsx_buyer1003", conv0.getToName());
        assertEquals(Long.valueOf(1238762L), conv0.getShopId());
        assertEquals(Integer.valueOf(8), data.getConversations().get(2).getUnreadCount());
        assertNull(data.getConversations().get(1).getLatestMessageContent());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("older", q.get("direction"));
        assertEquals("all", q.get("type"));
        assertEquals("5", q.get("page_size"));
    }

    @Test
    void getOneConversationEndToEnd() {
        ShopeeApiResponse<GetOneConversationResult> resp = new ShopeeChatApi(newClient())
                .getOneConversation(GetOneConversationRequest.builder()
                        .conversationId(310858248266896841L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetOneConversationResult data = resp.requireData();
        assertEquals("310858248266896841", data.getConversationId());
        assertEquals("jsgage", data.getToName());
        assertEquals(Long.valueOf(124966345L), data.getToId());
        assertEquals("text", data.getLatestMessageType());
        assertEquals("thanks for your order", data.getLatestMessageContent().getText());
        assertEquals(Long.valueOf(1668071463120639000L), data.getLastMessageTimestamp());
        assertEquals(Boolean.FALSE, data.getPinned());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("310858248266896841", q.get("conversation_id"));
    }

    @Test
    void deleteConversationEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeChatApi(newClient())
                .deleteConversation(DeleteConversationRequest.builder()
                        .conversationId(310858248266896841L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/sellerchat/delete_conversation", c.path);
        assertTrue(c.body.contains("\"conversation_id\":310858248266896841"), c.body);
    }

    @Test
    void getUnreadConversationCountEndToEnd() {
        ShopeeApiResponse<GetUnreadConversationCountResult> resp = new ShopeeChatApi(newClient())
                .getUnreadConversationCount(GetUnreadConversationCountRequest.builder().build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Integer.valueOf(2), resp.requireData().getTotalUnreadCount());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("business_type"));
    }

    @Test
    void pinConversationEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeChatApi(newClient())
                .pinConversation(PinConversationRequest.builder()
                        .conversationId(430748678307350387L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/pin_conversation", c.path);
        assertTrue(c.body.contains("\"conversation_id\":430748678307350387"), c.body);
    }

    @Test
    void unpinConversationEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeChatApi(newClient())
                .unpinConversation(UnpinConversationRequest.builder()
                        .conversationId(430748678307350387L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/unpin_conversation", c.path);
        assertTrue(c.body.contains("\"conversation_id\":430748678307350387"), c.body);
    }

    @Test
    void readConversationEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeChatApi(newClient())
                .readConversation(ReadConversationRequest.builder()
                        .conversationId(430748678307350387L)
                        .lastReadMessageId("2064780411604648076").build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/read_conversation", c.path);
        assertTrue(c.body.contains("\"conversation_id\":430748678307350387"), c.body);
        assertTrue(c.body.contains("\"last_read_message_id\":\"2064780411604648076\""), c.body);
    }

    @Test
    void unreadConversationEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeChatApi(newClient())
                .unreadConversation(UnreadConversationRequest.builder()
                        .conversationId(430748678307350387L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/unread_conversation", c.path);
        assertTrue(c.body.contains("\"conversation_id\":430748678307350387"), c.body);
    }

    @Test
    void uploadImageEndToEnd() throws IOException {
        File img = tempFile(".png", new byte[] { (byte) 0x89, 'P', 'N', 'G', 1, 2, 3, 4 });
        UploadImageRequest req = UploadImageRequest.builder().filePath(img.getAbsolutePath()).build();
        ShopeeApiResponse<UploadImageResult> resp = new ShopeeChatApi(newClient())
                .uploadImage(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UploadImageResult data = resp.requireData();
        assertEquals("https://cf.shopee.com.my/file/633bfa78283de791d5d6766d0226421c",
                data.getUrl());
        assertEquals("633bfa78283de791d5d6766d0226421c", data.getUrlHash());
        assertEquals(Integer.valueOf(330), data.getThumbWidth());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/sellerchat/upload_image", c.path);
        assertTrue(c.contentType.startsWith("multipart/form-data; boundary="),
                String.valueOf(c.contentType));
        assertTrue(c.body.contains("name=\"file\""), c.body);
        assertTrue(c.body.contains("filename=\"" + img.getName() + "\""), c.body);
        assertTrue(c.body.contains("Content-Type: image/png"), c.body);
    }

    @Test
    void sendAutoreplyMessageEndToEnd() {
        SendAutoreplyMessageRequest.AutoreplyContent content =
                new SendAutoreplyMessageRequest.AutoreplyContent();
        content.setText("Hello, thank you for reaching out!");
        SendAutoreplyMessageRequest req = SendAutoreplyMessageRequest.builder()
                .toId(100747943L).content(content).build();
        ShopeeApiResponse<SendAutoreplyMessageResult> resp = new ShopeeChatApi(newClient())
                .sendAutoreplyMessage(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SendAutoreplyMessageResult data = resp.requireData();
        assertEquals("4174936137354281225", data.getMessageId());
        assertEquals(Long.valueOf(430805642459040423L), data.getConversationId());
        assertEquals("Hello, thank you for reaching out!", data.getContent().getText());

        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/send_autoreply_message", c.path);
        assertTrue(c.body.contains("\"to_id\":100747943"), c.body);
        assertTrue(c.body.contains("\"content\":{\"text\":\"Hello, thank you for reaching out!\"}"),
                c.body);
    }

    @Test
    void muteConversationEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeChatApi(newClient())
                .muteConversation(MuteConversationRequest.builder()
                        .conversationId(430748678307350387L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/mute_conversation", c.path);
        assertTrue(c.body.contains("\"conversation_id\":430748678307350387"), c.body);
    }

    @Test
    void unmuteConversationEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeChatApi(newClient())
                .unmuteConversation(UnmuteConversationRequest.builder()
                        .conversationId(430748678307350387L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/unmute_conversation", c.path);
        assertTrue(c.body.contains("\"conversation_id\":430748678307350387"), c.body);
    }

    @Test
    void deleteMessageEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeChatApi(newClient())
                .deleteMessage(DeleteMessageRequest.builder()
                        .messageId("2065633925008539788")
                        .messageType("text").build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/delete_message", c.path);
        assertTrue(c.body.contains("\"message_id\":\"2065633925008539788\""), c.body);
        assertTrue(c.body.contains("\"message_type\":\"text\""), c.body);
    }

    @Test
    void uploadVideoEndToEnd() throws IOException {
        File vid = tempFile(".mp4", new byte[] { 0, 0, 0, 24, 'f', 't', 'y', 'p' });
        UploadVideoRequest req = UploadVideoRequest.builder().filePath(vid.getAbsolutePath()).build();
        ShopeeApiResponse<UploadVideoResult> resp = new ShopeeChatApi(newClient())
                .uploadVideo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("vid-123456", resp.requireData().getVid());

        CapturedRequest c = captured.get(0);
        assertEquals("/api/v2/sellerchat/upload_video", c.path);
        assertTrue(c.contentType.startsWith("multipart/form-data; boundary="),
                String.valueOf(c.contentType));
        assertTrue(c.body.contains("Content-Type: video/mp4"), c.body);
    }

    @Test
    void getVideoUploadResultEndToEnd() {
        ShopeeApiResponse<GetVideoUploadResultResult> resp = new ShopeeChatApi(newClient())
                .getVideoUploadResult(GetVideoUploadResultRequest.builder()
                        .vid("vid-123456").build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetVideoUploadResultResult data = resp.requireData();
        assertEquals("successful", data.getStatus());
        assertEquals(Integer.valueOf(720), data.getHeight());
        assertEquals(Integer.valueOf(5000), data.getDuration());
        assertEquals("https://cf.shopee.sg/file/video", data.getVideo());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("vid-123456", q.get("vid"));
    }

    @Test
    void getCsatMsgDetailsEndToEnd() {
        ShopeeApiResponse<GetCsatMsgDetailsResult> resp = new ShopeeChatApi(newClient())
                .getCsatMsgDetails(GetCsatMsgDetailsRequest.builder()
                        .csatResult("Bad").pageNo(0L).pageSize(25L)
                        .timeFrom(20250101L).timeTo(20250103L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetCsatMsgDetailsResult data = resp.requireData();
        assertEquals(Long.valueOf(10L), data.getConversationTotalCount());
        assertEquals(Boolean.TRUE, data.getHasMore());
        assertEquals(1, data.getData().size());
        GetCsatMsgDetailsResult.CsatConversationEntry e = data.getData().get(0);
        assertEquals(Long.valueOf(3438828968978327073L), e.getConversationId());
        assertEquals(Long.valueOf(2373579973510742386L), e.getSellerCsatCardMessageId());
        assertEquals(3, e.getMessageIdList().size());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("Bad", q.get("csat_result"));
        assertEquals("0", q.get("page_no"));
        assertEquals("25", q.get("page_size"));
        assertEquals("20250101", q.get("time_from"));
        assertEquals("20250103", q.get("time_to"));
    }

    @Test
    void chatApiRejectsNullClient() {
        assertThrows(IllegalArgumentException.class, () -> new ShopeeChatApi(null));
    }
}