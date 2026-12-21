package io.github.liroxlabs.shopee.api.media;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.media.model.request.CancelVideoUploadRequest;
import io.github.liroxlabs.shopee.api.media.model.request.CompleteVideoUploadRequest;
import io.github.liroxlabs.shopee.api.media.model.request.GetVideoUploadResultRequest;
import io.github.liroxlabs.shopee.api.media.model.request.InitVideoUploadRequest;
import io.github.liroxlabs.shopee.api.media.model.request.UploadImageRequest;
import io.github.liroxlabs.shopee.api.media.model.request.UploadVideoPartRequest;
import io.github.liroxlabs.shopee.api.media.model.response.GetVideoUploadResultResult;
import io.github.liroxlabs.shopee.api.media.model.response.InitVideoUploadResult;
import io.github.liroxlabs.shopee.api.media.model.response.UploadImageResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the Media (v2.media.*) module against a local
 * {@link HttpServer}. Fixtures come from the official doc samples in
 * {@link MediaFixtures}.
 *
 * <p>These endpoints are <b>public</b>: the common parameters are only
 * {@code partner_id}, {@code timestamp} and {@code sign} - no shop/user
 * scope and no access token.
 */
class ShopeeMediaApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;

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
        cannedBodies.put("/api/v2/media/upload_image", MediaFixtures.UPLOAD_IMAGE_OK);
        cannedBodies.put("/api/v2/media/init_video_upload", MediaFixtures.INIT_VIDEO_UPLOAD_OK);
        cannedBodies.put("/api/v2/media/upload_video_part", MediaFixtures.UPLOAD_VIDEO_PART_OK);
        cannedBodies.put("/api/v2/media/complete_video_upload",
                MediaFixtures.COMPLETE_VIDEO_UPLOAD_OK);
        cannedBodies.put("/api/v2/media/get_video_upload_result",
                MediaFixtures.GET_VIDEO_UPLOAD_RESULT_OK);
        cannedBodies.put("/api/v2/media/cancel_video_upload", MediaFixtures.CANCEL_VIDEO_UPLOAD_OK);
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

    private ShopeeMediaApi api() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
        return new ShopeeMediaApi(client);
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

    /** Public endpoints: partner_id + timestamp + sign only (no scope). */
    private static Map<String, String> commonParams(Map<String, String> q) {
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        assertNull(q.get("shop_id"));
        assertNull(q.get("user_id"));
        assertNull(q.get("merchant_id"));
        assertNull(q.get("access_token"));
        return q;
    }

    // ------------------------------------------------------------------
    // v2.media.upload_image (multipart)
    // ------------------------------------------------------------------

    @Test
    void uploadImageEndToEnd() {
        UploadImageRequest req = UploadImageRequest.builder()
                .business(2)
                .scene(1)
                .fileName("proof.png")
                .fileBytes(new byte[] { 1, 2, 3, 4 })
                .build();
        ShopeeApiResponse<UploadImageResult> resp = api().uploadImage(req);

        assertTrue(resp.isSuccess());
        UploadImageResult data = resp.requireData();
        assertEquals(1, data.getImageList().size());
        assertEquals("test_image_id", data.getImageList().get(0).getImageId());
        assertEquals("test_image_url", data.getImageList().get(0).getImageUrl());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media/upload_image", c.path);
        assertTrue(c.contentType.startsWith("multipart/form-data"));
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("name=\"business\""));
        assertTrue(c.body.contains("name=\"scene\""));
        assertTrue(c.body.contains("name=\"images\""));
        assertTrue(c.body.contains("filename=\"proof.png\""));
    }

    // ------------------------------------------------------------------
    // v2.media.init_video_upload
    // ------------------------------------------------------------------

    @Test
    void initVideoUploadEndToEnd() {
        InitVideoUploadRequest req = InitVideoUploadRequest.builder()
                .business(3)
                .scene(1)
                .fileName("my_video.mp4")
                .fileSize(26214400L)
                .duration(6)
                .build();
        ShopeeApiResponse<InitVideoUploadResult> resp = api().initVideoUpload(req);

        assertTrue(resp.isSuccess());
        InitVideoUploadResult data = resp.requireData();
        assertEquals("sg-11110201-6kh48-mepm7a0ttcw3c3", data.getVideoUploadId());
        assertEquals(Long.valueOf(10485760L), data.getPartSize());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media/init_video_upload", c.path);
        assertTrue(c.contentType.startsWith("application/json"));
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"business\":3"));
        assertTrue(c.body.contains("\"scene\":1"));
        assertTrue(c.body.contains("\"file_name\":\"my_video.mp4\""));
        assertTrue(c.body.contains("\"file_size\":26214400"));
        assertTrue(c.body.contains("\"duration\":6"));
    }

    // ------------------------------------------------------------------
    // v2.media.upload_video_part (multipart)
    // ------------------------------------------------------------------

    @Test
    void uploadVideoPartEndToEnd() {
        UploadVideoPartRequest req = UploadVideoPartRequest.builder()
                .videoUploadId("sg-11110201-6kh48-mepm7a0ttcw3c3")
                .partSeq(0)
                .partMd5("995bbc002c3ef797addcb010f64626ea")
                .partFileName("part_0.bin")
                .partContentBytes(new byte[] { 9, 9, 9 })
                .build();
        ShopeeApiResponse<Void> resp = api().uploadVideoPart(req);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media/upload_video_part", c.path);
        assertTrue(c.contentType.startsWith("multipart/form-data"));
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("name=\"video_upload_id\""));
        assertTrue(c.body.contains("name=\"part_seq\""));
        assertTrue(c.body.contains("name=\"part_md5\""));
        assertTrue(c.body.contains("name=\"part_content\""));
        assertTrue(c.body.contains("sg-11110201-6kh48-mepm7a0ttcw3c3"));
        assertTrue(c.body.contains("995bbc002c3ef797addcb010f64626ea"));
    }

    // ------------------------------------------------------------------
    // v2.media.complete_video_upload
    // ------------------------------------------------------------------

    @Test
    void completeVideoUploadEndToEnd() {
        CompleteVideoUploadRequest req = CompleteVideoUploadRequest.builder()
                .videoUploadId("sg-11110201-6kh48-mepm7a0ttcw3c3")
                .build();
        ShopeeApiResponse<Void> resp = api().completeVideoUpload(req);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media/complete_video_upload", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"video_upload_id\":\"sg-11110201-6kh48-mepm7a0ttcw3c3\""));
    }

    // ------------------------------------------------------------------
    // v2.media.get_video_upload_result
    // ------------------------------------------------------------------

    @Test
    void getVideoUploadResultEndToEnd() {
        GetVideoUploadResultRequest req = GetVideoUploadResultRequest.builder()
                .videoUploadId("sg-11110201-6kh48-mepm7a0ttcw3c3")
                .build();
        ShopeeApiResponse<GetVideoUploadResultResult> resp = api().getVideoUploadResult(req);

        assertTrue(resp.isSuccess());
        GetVideoUploadResultResult data = resp.requireData();
        assertEquals("SUCCEEDED", data.getStatus());
        assertEquals(Long.valueOf(1758018336L), data.getUpdateTime());
        GetVideoUploadResultResult.VideoInfoEntry info = data.getVideoInfo();
        assertEquals("http://play-src.vod.shopee.com/api/v4/11110201/mms/"
                + "sg-11110201-6kh48-mepm7a0ttcw3c3.", info.getVideoUrl());
        assertEquals("http://img.sp.mms.shopee.sg/sg-11110201-6kh48-mepm7a0ttcw3c3_cover",
                info.getVideoThumbnailUrl());
        assertEquals(Integer.valueOf(1920), info.getThumbnailWidth());
        assertEquals(Integer.valueOf(1080), info.getThumbnailHeight());
        assertEquals(Integer.valueOf(105), info.getDuration());
        assertEquals("960x540", info.getResolution());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/media/get_video_upload_result", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("sg-11110201-6kh48-mepm7a0ttcw3c3", q.get("video_upload_id"));
        assertEquals(4, q.size());
    }

    // ------------------------------------------------------------------
    // v2.media.cancel_video_upload
    // ------------------------------------------------------------------

    @Test
    void cancelVideoUploadEndToEnd() {
        CancelVideoUploadRequest req = CancelVideoUploadRequest.builder()
                .videoUploadId("sg-11110201-6kh48-mepm7a0ttcw3c3")
                .build();
        ShopeeApiResponse<Void> resp = api().cancelVideoUpload(req);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/media/cancel_video_upload", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"video_upload_id\":\"sg-11110201-6kh48-mepm7a0ttcw3c3\""));
    }

    // ------------------------------------------------------------------
    // request validation
    // ------------------------------------------------------------------

    @Test
    void uploadImageValidatesRequiredFields() {
        assertThrows(IllegalArgumentException.class,
                () -> UploadImageRequest.builder().scene(1).fileBytes(new byte[] { 1 }).build());
        assertThrows(IllegalArgumentException.class,
                () -> UploadImageRequest.builder().business(2).fileBytes(new byte[] { 1 }).build());
        assertThrows(IllegalArgumentException.class,
                () -> UploadImageRequest.builder().business(2).scene(1).build());
        UploadImageRequest ok = UploadImageRequest.builder()
                .business(2).scene(1).fileBytes(new byte[] { 1 }).build();
        assertNotNull(ok.toMultipart());
    }

    @Test
    void initVideoUploadValidatesRequiredFields() {
        InitVideoUploadRequest.Builder base = InitVideoUploadRequest.builder()
                .business(3).scene(1).fileName("v.mp4").fileSize(100L).duration(1);
        assertNotNull(base.build());
        assertThrows(IllegalArgumentException.class,
                () -> InitVideoUploadRequest.builder()
                        .scene(1).fileName("v.mp4").fileSize(100L).duration(1).build());
        assertThrows(IllegalArgumentException.class,
                () -> InitVideoUploadRequest.builder()
                        .business(3).fileName("v.mp4").fileSize(100L).duration(1).build());
        assertThrows(IllegalArgumentException.class,
                () -> InitVideoUploadRequest.builder()
                        .business(3).scene(1).fileSize(100L).duration(1).build());
        assertThrows(IllegalArgumentException.class,
                () -> InitVideoUploadRequest.builder()
                        .business(3).scene(1).fileName("v.mp4").fileSize(0L).duration(1).build());
        assertThrows(IllegalArgumentException.class,
                () -> InitVideoUploadRequest.builder()
                        .business(3).scene(1).fileName("v.mp4").fileSize(100L).build());
    }

    @Test
    void uploadVideoPartValidatesRequiredFields() {
        assertThrows(IllegalArgumentException.class,
                () -> UploadVideoPartRequest.builder()
                        .partSeq(0)
                        .partMd5("995bbc002c3ef797addcb010f64626ea")
                        .partContentBytes(new byte[] { 1 })
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> UploadVideoPartRequest.builder()
                        .videoUploadId("id")
                        .partSeq(-1)
                        .partMd5("995bbc002c3ef797addcb010f64626ea")
                        .partContentBytes(new byte[] { 1 })
                        .build());
        assertThrows(IllegalArgumentException.class,
                () -> UploadVideoPartRequest.builder()
                        .videoUploadId("id")
                        .partSeq(0)
                        .partMd5("not-a-md5")
                        .partContentBytes(new byte[] { 1 })
                        .build());
        UploadVideoPartRequest ok = UploadVideoPartRequest.builder()
                .videoUploadId("id")
                .partSeq(0)
                .partMd5("995bbc002c3ef797addcb010f64626ea")
                .partContentBytes(new byte[] { 1 })
                .build();
        assertNotNull(ok.toMultipart());
    }

    @Test
    void singleIdRequestsValidateId() {
        assertThrows(IllegalArgumentException.class,
                () -> CompleteVideoUploadRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> GetVideoUploadResultRequest.builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> CancelVideoUploadRequest.builder().build());
        assertNotNull(CompleteVideoUploadRequest.builder().videoUploadId("x").build().toPayload());
        assertNotNull(GetVideoUploadResultRequest.builder().videoUploadId("x").build().toQueryParams());
        assertNotNull(CancelVideoUploadRequest.builder().videoUploadId("x").build().toPayload());
    }

    @Test
    void payloadShapes() {
        Map<String, Object> init = InitVideoUploadRequest.builder()
                .business(3).scene(1).fileName("v.mp4").fileSize(10L).duration(1)
                .build().toPayload();
        assertEquals(5, init.size());
        assertEquals(3, init.get("business"));
        assertEquals(10L, init.get("file_size"));
        assertEquals(1, init.get("duration"));
    }
}