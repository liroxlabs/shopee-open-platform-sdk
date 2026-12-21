package io.github.liroxlabs.shopee.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import io.github.liroxlabs.shopee.api.order.ShopeeOrderApi;
import io.github.liroxlabs.shopee.api.order.model.request.GetOrderListRequest;
import io.github.liroxlabs.shopee.api.order.model.response.GetOrderListResult;
import io.github.liroxlabs.shopee.api.common.TimeRangeField;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class YamlConfigTest {

    private HttpServer server;
    private String host;

    private void startServer(String responseJson) throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        final byte[] body = responseJson.getBytes(StandardCharsets.UTF_8);
        server.createContext("/", exchange -> {
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(body);
            }
        });
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
    }

    @AfterEach
    void tearDown() {
        if (server != null) {
            server.stop(0);
        }
    }

    private static final String ORDER_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"b937c04e554847789cbf3fe33a0ad5f1\","
                    + "\"response\":{\"more\":true,\"next_cursor\":\"20\","
                    + "\"order_list\":[{\"order_sn\":\"201218V2Y6E59M\",\"order_status\":\"UNPAID\"},"
                    + "{\"order_sn\":\"201218V2W2SG1E\",\"order_status\":\"UNPAID\"}]}}";

    @Test
    void fromYamlParsesFullDocument() {
        String yaml = "shopee:\n"
                + "  partner-id: 80001\n"
                + "  api-partner-key: yaml-key\n"
                + "  host: china\n"
                + "  shops:\n"
                + "    - name: sg-shop\n"
                + "      shop-id: 1001094\n"
                + "      site: international\n"
                + "      access-token: at-1\n"
                + "      refresh-token: rt-1\n"
                + "    - name: cn-shop\n"
                + "      shop-id: 209920\n"
                + "      site: china\n"
                + "      access-token: at-2\n";
        // no token-store configured: tokens come from this document only

        ShopeeClient client = ShopeeClientBuilder.fromYaml(yaml).build();
        assertEquals(80001L, client.partnerId());
        assertEquals("at-1", client.registry().target(1001094L).getAccessToken());
        assertEquals("rt-1", client.registry().target(1001094L).getRefreshToken());
        // site names resolved to gateway hosts
        assertEquals("https://partner.shopeemobile.com",
                client.registry().target(1001094L).getHost());
        assertEquals("https://openplatform.shopee.cn", client.registry().target(209920L).getHost());
    }

    @Test
    void fromYamlFileEndToEnd() throws IOException {
        startServer(ORDER_LIST_OK);

        Path tmp = Files.createTempFile("shopee-yaml", ".yml");
        Files.write(tmp, ("shopee:\n"
                + "  partner-id: 80001\n"
                + "  api-partner-key: e2e-key\n"
                + "  host: " + host + "\n"
                + "  shops:\n"
                + "    - name: yml-shop\n"
                + "      shop-id: 555\n"
                + "      site: " + host + "\n"
                + "      access-token: t-yml\n")
                .getBytes(StandardCharsets.UTF_8));

        ShopeeClient client = ShopeeClientBuilder.fromYamlFile(tmp.toString()).build();
        long now = System.currentTimeMillis() / 1000;
        GetOrderListRequest req = GetOrderListRequest.builder()
                .timeRangeField(TimeRangeField.CREATE_TIME)
                .timeFrom(now - 3600)
                .timeTo(now)
                .pageSize(50)
                .build();
        ShopeeApiResponse<GetOrderListResult> resp =
                new ShopeeOrderApi(client).getOrderList(req, "yml-shop");
        assertTrue(resp.isSuccess());
        assertEquals("201218V2Y6E59M", resp.getData().getOrderList().get(0).getOrderSn());
        Files.delete(tmp);
    }

    @Test
    void fromClasspathYamlLoadsTestResource() {
        ShopeeClient client = ShopeeClientBuilder.fromClasspathYaml("shopee-test.yml").build();
        assertEquals(80001L, client.partnerId());
        assertEquals("t-cs", client.registry().target(555L).getAccessToken());
        assertEquals("r-cs", client.registry().target(555L).getRefreshToken());
        assertTrue(client.registry().hasShop("cs-shop"));
    }

    @Test
    void yamlTopLevelMustBeMapping() {
        assertThrows(ShopeeApiException.class, () -> ShopeeClientBuilder.fromYaml("- a\n- b\n"));
    }

    @Test
    void emptyYamlYieldsCredentialErrorNotNpe() {
        assertThrows(IllegalArgumentException.class,
                () -> ShopeeClientBuilder.fromYaml("").build());
    }

    @Test
    void missingYamlFileGivesClearError() {
        ShopeeApiException e = assertThrows(ShopeeApiException.class,
                () -> ShopeeClientBuilder.fromYamlFile("no/such/file.yml").build());
        assertEquals("config_read_error", e.getErrorCode());
    }
}