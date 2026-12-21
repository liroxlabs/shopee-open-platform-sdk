package io.github.liroxlabs.shopee.core.sign;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.request.ApiType;

/**
 * Golden vectors computed independently with .NET
 * {@code System.Security.Cryptography.HMACSHA256} - the same primitive Shopee
 * uses in its official examples (hmac-sha256, lowercase hex).
 */
class ShopeeSignerTest {

    private static final String SHOP_KEY = "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final String GENERIC_KEY = "0123456789abcdef0123456789abcdef";

    @Test
    void shopApiGoldenVector() {
        // base = "80001" + "/api/v2/order/get_order_list" + "1607235072"
        //        + "6a55746e6e61746f7075796276637464" + "1001094"
        ShopeeSigner signer = new ShopeeSigner(SHOP_KEY);
        String sign = signer.sign(ApiType.SHOP, "/api/v2/order/get_order_list", 80001L,
                1607235072L, "6a55746e6e61746f7075796276637464", 1001094L);
        assertEquals("33565a165383e27ac221d737225a58598169e59ca82b3cf773a7db642c998720", sign);
    }

    @Test
    void publicApiGoldenVector() {
        // base = "80801" + "/api/v2/auth/token/get" + "1657263479"
        ShopeeSigner signer = new ShopeeSigner(GENERIC_KEY);
        String sign = signer.sign(ApiType.PUBLIC, "/api/v2/auth/token/get", 80801L,
                1657263479L, null, null);
        assertEquals("3e94afae62401bb6a8737e9ea275a4c5338457f2c5e87661718657bace90d3f8", sign);
    }

    @Test
    void merchantApiGoldenVector() {
        // base = "80801" + "/api/v2/merchant/get_merchant_info" + "1700000000"
        //        + "7a5970754768697552654a466f425573" + "45719"
        ShopeeSigner signer = new ShopeeSigner(GENERIC_KEY);
        String sign = signer.sign(ApiType.MERCHANT, "/api/v2/merchant/get_merchant_info",
                80801L, 1700000000L, "7a5970754768697552654a466f425573", 45719L);
        assertEquals("3c1d7f54381c9fe93c27012671b419b693acce1231b46ef915e91e799565a5b7", sign);
    }

    @Test
    void signIs64CharLowercaseHex() {
        ShopeeSigner signer = new ShopeeSigner(SHOP_KEY);
        String sign = signer.sign(ApiType.SHOP, "/api/v2/shop/get_shop_info", 1L, 123L, "tok", 42L);
        assertTrue(sign.matches("[0-9a-f]{64}"),
                "sign must be 64 lowercase hex chars, was: " + sign);
    }

    @Test
    void rejectsEmptyPartnerKey() {
        assertThrows(IllegalArgumentException.class, () -> new ShopeeSigner(""));
        assertThrows(IllegalArgumentException.class, () -> new ShopeeSigner(null));
    }

    @Test
    void hotSwapChangesSignatureToTheNewKey() {
        String newKey = "fedcba9876543210fedcba9876543210";
        ShopeeSigner signer = new ShopeeSigner(SHOP_KEY);
        String before = signer.sign(ApiType.SHOP, "/api/v2/order/get_order_list", 80001L,
                1607235072L, "6a55746e6e61746f7075796276637464", 1001094L);

        signer.updateApiPartnerKey(newKey);

        assertEquals(newKey, signer.getApiPartnerKey());
        String after = signer.sign(ApiType.SHOP, "/api/v2/order/get_order_list", 80001L,
                1607235072L, "6a55746e6e61746f7075796276637464", 1001094L);
        assertFalse(before.equals(after), "signature must change after a key hot-swap");
        assertEquals(new ShopeeSigner(newKey).sign(ApiType.SHOP, "/api/v2/order/get_order_list",
                        80001L, 1607235072L, "6a55746e6e61746f7075796276637464", 1001094L),
                after, "hot-swapped signer must equal a fresh signer with the new key");
    }

    @Test
    void updateRejectsEmptyKeysAndKeepsCurrent() {
        ShopeeSigner signer = new ShopeeSigner(SHOP_KEY);
        assertThrows(IllegalArgumentException.class, () -> signer.updateApiPartnerKey(null));
        assertThrows(IllegalArgumentException.class, () -> signer.updateApiPartnerKey(""));
        assertEquals(SHOP_KEY, signer.getApiPartnerKey());
    }
}
