package io.github.liroxlabs.shopee.api.mediaspace;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.mediaspace.model.request.CompleteVideoUploadRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.request.InitVideoUploadRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.request.UploadImageRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.request.UploadVideoPartRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.request.VideoUploadIdRequest;
import io.github.liroxlabs.shopee.api.mediaspace.model.response.GetVideoUploadResult;
import io.github.liroxlabs.shopee.api.mediaspace.model.response.InitVideoUploadResult;
import io.github.liroxlabs.shopee.api.mediaspace.model.response.UploadImageResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the media space module against a local
 * {@link HttpServer}. All fixtures come from the official doc samples
 * (with the doc's {@code "-"} placeholders normalized to {@code ""}).
 */
class ShopeeMediaSpaceApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    private static final String UPLOAD_ID =
            "sg_90ce045e-fd92-4f0b-97a4-eda40546cd9f_000000";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String INIT_VIDEO_UPLOAD_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"2f047a807e0e482188c5dac9b69bf90e\","
                    + "\"response\":{\"video_upload_id\":\"" + UPLOAD_ID + "\"}}";

    private static final String UPLOAD_VIDEO_PART_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"warning\":\"\","
                    + "\"request_id\":\"0d6aac56a64f46d8b6e8b4cbbf23f2ab\"}";

    private static final String COMPLETE_VIDEO_UPLOAD_OK =
            "{\"message\":\"\",\"error\":\"\","
                    + "\"warning\":\"\","
                    + "\"request_id\":\"3bb08579fffbfc13ed9d23cda8bbb46d\"}";

    private static final String GET_VIDEO_UPLOAD_RESULT_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"11f7272477404b9989ba77183656e8b7\","
                    + "\"response\":{\"status\":\"SUCCEEDED\","
                    + "\"message\":\"success\",\"video_info\":{"
                    + "\"video_url_list\":["
                    + "{\"video_url_region\":\"TW\","
                    + "\"video_url\":\"https://cvf.shopee.tw/file/ddb50833eee1c9fda5c522a2e6fc0ea6\"},"
                    + "{\"video_url_region\":\"VN\","
                    + "\"video_url\":\"https://cvf.shopee.vn/file/ddb50833eee1c9fda5c522a2e6fc0ea6\"},"
                    + "{\"video_url_region\":\"PH\","
                    + "\"video_url\":\"https://cvf.shopee.ph/file/ddb50833eee1c9fda5c522a2e6fc0ea6\"},"
                    + "{\"video_url_region\":\"TH\","
                    + "\"video_url\":\"https://cvf.shopee.co.th/file/ddb50833eee1c9fda5c522a2e6fc0ea6\"},"
                    + "{\"video_url_region\":\"ID\","
                    + "\"video_url\":\"https://cvf.shopee.co.id/file/ddb50833eee1c9fda5c522a2e6fc0ea6\"},"
                    + "{\"video_url_region\":\"MY\","
                    + "\"video_url\":\"https://cvf.shopee.com.my/file/ddb50833eee1c9fda5c522a2e6fc0ea6\"},"
                    + "{\"video_url_region\":\"BR\","
                    + "\"video_url\":\"https://cvf.shopee.com.br/file/ddb50833eee1c9fda5c522a2e6fc0ea6\"},"
                    + "{\"video_url_region\":\"SG\","
                    + "\"video_url\":\"https://cvf.shopee.sg/file/ddb50833eee1c9fda5c522a2e6fc0ea6\"}],"
                    + "\"thumbnail_url_list\":["
                    + "{\"image_url_region\":\"TW\","
                    + "\"image_url\":\"https://cf.shopee.tw/file/75eba55932c987851abc39895047dd54\"},"
                    + "{\"image_url_region\":\"VN\","
                    + "\"image_url\":\"https://cf.shopee.vn/file/75eba55932c987851abc39895047dd54\"},"
                    + "{\"image_url_region\":\"PH\","
                    + "\"image_url\":\"https://cf.shopee.ph/file/75eba55932c987851abc39895047dd54\"},"
                    + "{\"image_url_region\":\"TH\","
                    + "\"image_url\":\"https://cf.shopee.co.th/file/75eba55932c987851abc39895047dd54\"},"
                    + "{\"image_url_region\":\"ID\","
                    + "\"image_url\":\"https://cf.shopee.co.id/file/75eba55932c987851abc39895047dd54\"},"
                    + "{\"image_url_region\":\"MY\","
                    + "\"image_url\":\"https://cf.shopee.com.my/file/75eba55932c987851abc39895047dd54\"},"
                    + "{\"image_url_region\":\"BR\","
                    + "\"image_url\":\"https://cf.shopee.com.br/file/75eba55932c987851abc39895047dd54\"},"
                    + "{\"image_url_region\":\"SG\","
                    + "\"image_url\":\"https://cf.shopee.sg/file/75eba55932c987851abc39895047dd54\"}],"
                    + "\"duration\":15}}}";

    private static final String CANCEL_VIDEO_UPLOAD_OK =
            "{\"message\":\"\",\"error\":\"\","
                    + "\"warning\":\"\","
                    + "\"request_id\":\"a30d633fd6b94fe4aa7d3cae15cea586\"}";

    private static final String UPLOAD_IMAGE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"e252543b"
                    + "84f97d784598944a53e41b61\",\"response\":{\"image_info\":{\"image_i"
                    + "d\":\"6cd5662c25964655827057bb2bfa69e2\",\"image_url_list\":[{\"im"
                    + "age_url_region\":\"SG\",\"image_url\":\"https://cf.shopee.sg/file/"
                    + "6cd5662c25964655827057bb2bfa69e2\"}]},\"image_info_list\":[{\"id"
                    + "\":0,\"error\":\"\",\"message\":\"\",\"image_info\":{\"image_id\":\"6cd566"
                    + "2c25964655827057bb2bfa69e2\",\"image_url_list\":[{\"image_url_re"
                    + "gion\":\"SG\",\"image_url\":\"https://cf.shopee.sg/file/6cd5662c25"
                    + "964655827057bb2bfa69e2\"}]}}]}}";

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
    private Path pngFile;
    private final List<CapturedRequest> captured = new ArrayList<CapturedRequest>();
    private final Map<String, String> cannedBodies = new HashMap<String, String>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        pngFile = Files.createTempFile("media", ".png");
        Files.write(pngFile, new byte[]{
                (byte) 0x89, (byte) 0x50, (byte) 0x4E, (byte) 0x47, 0x0D, 0x0A, 0x1A, 0x0A,
                0x00, 0x00, 0x00, 0x0D, 0x49, 0x48, 0x44, 0x52});
        cannedBodies.put("/api/v2/media_space/init_video_upload",
                INIT_VIDEO_UPLOAD_OK);
        cannedBodies.put("/api/v2/media_space/upload_video_part",
                UPLOAD_VIDEO_PART_OK);
        cannedBodies.put("/api/v2/media_space/complete_video_upload",
                COMPLETE_VIDEO_UPLOAD_OK);
        cannedBodies.put("/api/v2/media_space/get_video_upload_result",
                GET_VIDEO_UPLOAD_RESULT_OK);
        cannedBodies.put("/api/v2/media_space/cancel_video_upload",
                CANCEL_VIDEO_UPLOAD_OK);
        cannedBodies.put("/api/v2/media_space/upload_image", UPLOAD_IMAGE_OK);
    }

    @AfterEach
    void stopServer() throws IOException {
        if (server != null) {
            server.stop(0);
        }
        if (pngFile != null) {
            Files.deleteIfExists(pngFile);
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

    private ShopeeMediaSpaceApi api() {
        return new ShopeeMediaSpaceApi(newClient());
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
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    // ------------------------------------------------------------------
    // endpoints
    // ------------------------------------------------------------------

    @Test
    void initVideoUploadEndToEnd() {
        InitVideoUploadRequest req = InitVideoUploadRequest.builder()
                .fileMd5("2abf0b6e5ff90ff24437a0808f171a93")
                .fileSize(1261876L)
                .build();
        ShopeeApiResponse<InitVideoUploadResult> resp =
                api().initVideoUpload(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(UPLOAD_ID, resp.requireData().getVideoUploadId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media_space/init_video_upload", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"file_md5\":\"2abf0b6e5ff90ff24437a0808f171a93\""),
                c.body);
        assertTrue(c.body.contains("\"file_size\":1261876"), c.body);
    }

    @Test
    void uploadVideoPartEndToEnd() throws IOException {
        UploadVideoPartRequest req = UploadVideoPartRequest.builder()
                .videoUploadId(UPLOAD_ID)
                .partSeq(0L)
                .contentMd5("3bb08579fffbfc13ed9d23cda8bbb46d")
                .fileBytes(new byte[]{(byte) 0xAB, (byte) 0xCD, (byte) 0xEF, 0x01})
                .fileName("part0.bin")
                .build();
        ShopeeApiResponse<Void> resp =
                api().uploadVideoPart(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media_space/upload_video_part", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.contentType.startsWith("multipart/form-data"),
                String.valueOf(c.contentType));
        assertTrue(c.body.contains("name=\"video_upload_id\""), c.body);
        assertTrue(c.body.contains(UPLOAD_ID), c.body);
        assertTrue(c.body.contains("name=\"part_seq\""), c.body);
        assertTrue(c.body.contains("name=\"content_md5\""), c.body);
        assertTrue(c.body.contains("3bb08579fffbfc13ed9d23cda8bbb46d"), c.body);
        assertTrue(c.body.contains("name=\"part_content\""), c.body);
        assertTrue(c.body.contains("part0.bin"), c.body);
    }

    @Test
    void completeVideoUploadEndToEnd() {
        CompleteVideoUploadRequest.ReportDataEntry report =
                new CompleteVideoUploadRequest.ReportDataEntry();
        report.setUploadCost(11832L);

        CompleteVideoUploadRequest req = CompleteVideoUploadRequest.builder()
                .videoUploadId(UPLOAD_ID)
                .partSeqList(Arrays.asList(0L, 1L, 2L))
                .reportData(report)
                .build();
        ShopeeApiResponse<Void> resp =
                api().completeVideoUpload(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media_space/complete_video_upload", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"video_upload_id\":\"" + UPLOAD_ID + "\""), c.body);
        assertTrue(c.body.contains("\"part_seq_list\":[0,1,2]"), c.body);
        assertTrue(c.body.contains("\"upload_cost\":11832"), c.body);
    }

    @Test
    void getVideoUploadResultEndToEnd() {
        VideoUploadIdRequest req =
                VideoUploadIdRequest.builder().videoUploadId(UPLOAD_ID).build();
        ShopeeApiResponse<GetVideoUploadResult> resp =
                api().getVideoUploadResult(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetVideoUploadResult data = resp.requireData();
        assertEquals("SUCCEEDED", data.getStatus());
        assertEquals("success", data.getMessage());
        assertEquals(Long.valueOf(15L), data.getVideoInfo().getDuration());
        assertEquals(8, data.getVideoInfo().getVideoUrlList().size());
        assertEquals("TW", data.getVideoInfo().getVideoUrlList().get(0)
                .getVideoUrlRegion());
        assertEquals("https://cvf.shopee.tw/file/ddb50833eee1c9fda5c522a2e6fc0ea6",
                data.getVideoInfo().getVideoUrlList().get(0).getVideoUrl());
        assertEquals(8, data.getVideoInfo().getThumbnailUrlList().size());
        assertEquals("SG", data.getVideoInfo().getThumbnailUrlList().get(7)
                .getImageUrlRegion());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/media_space/get_video_upload_result", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(UPLOAD_ID, q.get("video_upload_id"));
    }

    @Test
    void cancelVideoUploadEndToEnd() {
        VideoUploadIdRequest req =
                VideoUploadIdRequest.builder().videoUploadId(UPLOAD_ID).build();
        ShopeeApiResponse<Void> resp =
                api().cancelVideoUpload(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media_space/cancel_video_upload", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"video_upload_id\":\"" + UPLOAD_ID + "\""), c.body);
    }

    @Test
    void uploadImageEndToEnd() {
        UploadImageRequest req = UploadImageRequest.builder()
                .filePath(pngFile.toString())
                .scene("normal")
                .ratio("1:1")
                .build();
        ShopeeApiResponse<UploadImageResult> resp =
                api().uploadImage(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UploadImageResult data = resp.requireData();
        assertEquals("6cd5662c25964655827057bb2bfa69e2",
                data.getImageInfo().getImageId());
        assertEquals("SG", data.getImageInfo().getImageUrlList().get(0)
                .getImageUrlRegion());
        assertEquals(1, data.getImageInfoList().size());
        assertEquals(Integer.valueOf(0), data.getImageInfoList().get(0).getId());
        assertEquals("", data.getImageInfoList().get(0).getError());
        assertEquals("6cd5662c25964655827057bb2bfa69e2",
                data.getImageInfoList().get(0).getImageInfo().getImageId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media_space/upload_image", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.contentType.startsWith("multipart/form-data"),
                String.valueOf(c.contentType));
        assertTrue(c.body.contains("name=\"scene\""), c.body);
        assertTrue(c.body.contains("normal"), c.body);
        assertTrue(c.body.contains("name=\"ratio\""), c.body);
        assertTrue(c.body.contains("1:1"), c.body);
        assertTrue(c.body.contains("name=\"image\""), c.body);
        assertTrue(c.body.contains("media"), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void initVideoUploadRejectsOversizedFile() {
        assertThrows(IllegalArgumentException.class, () ->
                InitVideoUploadRequest.builder()
                        .fileMd5("2abf0b6e5ff90ff24437a0808f171a93")
                        .fileSize(InitVideoUploadRequest.MAX_FILE_SIZE + 1L)
                        .build());
    }

    @Test
    void uploadVideoPartRejectsNegativeSeq() {
        assertThrows(IllegalArgumentException.class, () ->
                UploadVideoPartRequest.builder()
                        .videoUploadId(UPLOAD_ID)
                        .partSeq(-1L)
                        .contentMd5("3bb08579fffbfc13ed9d23cda8bbb46d")
                        .fileBytes(new byte[]{0x01})
                        .build());
    }

    @Test
    void completeVideoUploadRejectsEmptyPartList() {
        assertThrows(IllegalArgumentException.class, () ->
                CompleteVideoUploadRequest.builder()
                        .videoUploadId(UPLOAD_ID)
                        .partSeqList(Collections.<Long>emptyList())
                        .build());
    }

    @Test
    void uploadImageRejectsInvalidScene() {
        assertThrows(IllegalArgumentException.class, () ->
                UploadImageRequest.builder()
                        .fileBytes(new byte[]{0x01})
                        .fileName("a.png")
                        .scene("bogus")
                        .ratio("1:1")
                        .build());
    }

    @Test
    void videoUploadIdRequestRejectsMissingId() {
        assertThrows(IllegalArgumentException.class, () ->
                VideoUploadIdRequest.builder().videoUploadId("  ").build());
    }
}