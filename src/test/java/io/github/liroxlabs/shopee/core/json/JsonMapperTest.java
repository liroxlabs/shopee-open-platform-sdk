package io.github.liroxlabs.shopee.core.json;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.api.order.model.response.GetOrderListResult;
import io.github.liroxlabs.shopee.core.auth.model.TokenResult;

class JsonMapperTest {

    private final JsonMapper json = new JsonMapper();

    @Test
    void snakeCaseDeserialization() {
        String jsonText = "{\"access_token\":\"abc\",\"refresh_token\":\"def\","
                + "\"expire_in\":14400,\"request_id\":\"r1\"}";
        TokenResult r = json.readValue(jsonText, TokenResult.class);
        assertEquals("abc", r.getAccessToken());
        assertEquals("def", r.getRefreshToken());
        assertEquals(Long.valueOf(14400L), r.getExpireIn());
        assertEquals("r1", r.getRequestId());
    }

    @Test
    void unknownFieldsAreIgnored() {
        String jsonText = "{\"more\":true,\"next_cursor\":\"20\","
                + "\"order_list\":[{\"order_sn\":\"X\",\"future_field\":123}],\"brand_new\":true}";
        GetOrderListResult r = json.readValue(jsonText, GetOrderListResult.class);
        assertEquals(true, r.isMore());
        assertEquals("20", r.getNextCursor());
        assertEquals("X", r.getOrderList().get(0).getOrderSn());
    }

    @Test
    void nullsAreOmittedOnSerialize() {
        String s = json.writeValueAsString(Collections.singletonMap("a", (Object) null));
        assertEquals("{}", s);
    }

    @Test
    void snakeCaseSerialization() {
        TokenResult r = new TokenResult();
        r.setAccessToken("abc");
        r.setShopId(42L);
        String s = json.writeValueAsString(r);
        // nulls omitted, snake_case keys
        assertEquals("{\"access_token\":\"abc\",\"shop_id\":42}", s);
    }
}
