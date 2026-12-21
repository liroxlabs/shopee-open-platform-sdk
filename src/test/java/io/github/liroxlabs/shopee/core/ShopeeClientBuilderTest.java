package io.github.liroxlabs.shopee.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.constants.HostConstants;
import io.github.liroxlabs.shopee.core.shop.ShopConfig;
import io.github.liroxlabs.shopee.core.shop.ShopRegistry;
import io.github.liroxlabs.shopee.core.shop.SiteEnum;

class ShopeeClientBuilderTest {

    @Test
    void manualAddShopBuildsRegistry() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(80001L)
                .apiPartnerKey("k")
                .addShop("sg", 1001094L, SiteEnum.INTERNATIONAL, "at1", "rt1")
                .addShop("cn", 209920L, HostConstants.CHINA, "at2", null)
                .build();
        ShopRegistry r = client.registry();
        assertTrue(r.hasShop("sg"));
        assertTrue(r.hasShop(209920L));
        assertEquals(HostConstants.CHINA, r.target(209920L).getHost());
        assertEquals("at1", r.target("sg").getAccessToken());
        assertEquals("rt1", r.target("sg").getRefreshToken());
        assertEquals(80001L, r.partnerId());
        assertEquals("k", r.apiPartnerKey());
    }

    @Test
    void manualAddShopResolvesSiteNames() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(1L).apiPartnerKey("k")
                .addShop("a", 1L, "china", "t", null)
                .addShop("b", 2L, "sandbox-china", "t", null)
                .build();
        assertEquals(HostConstants.CHINA, client.registry().target(1L).getHost());
        assertEquals(HostConstants.SANDBOX_CHINA, client.registry().target(2L).getHost());
    }

    @Test
    void manualAddShopBlankSiteFallsBackToClientHost() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(1L).apiPartnerKey("k")
                .host("http://127.0.0.1:1")
                .addShop("a", 1L, (String) null, "t", null)   // null site -> client default host
                .build();
        assertEquals("http://127.0.0.1:1", client.registry().target(1L).getHost());
    }

    @Test
    void manualAddShopAcceptsShopConfigInstance() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(1L).apiPartnerKey("k")
                .addShop(ShopConfig.of("s", SiteEnum.AMERICAS, 5L, "at", "rt"))
                .build();
        assertEquals(HostConstants.AMERICAS, client.registry().target(5L).getHost());
        assertEquals("rt", client.registry().target(5L).getRefreshToken());
    }

    @Test
    void manualAddShopRequiresPartnerCredentials() {
        assertThrows(IllegalArgumentException.class,
                () -> new ShopeeClientBuilder()
                        .apiPartnerKey("k")
                        .addShop("a", 1L, SiteEnum.INTERNATIONAL, "t", null).build());
        assertThrows(IllegalArgumentException.class,
                () -> new ShopeeClientBuilder()
                        .partnerId(1L)
                        .addShop("a", 1L, SiteEnum.INTERNATIONAL, "t", null).build());
    }

    @Test
    void mixingRegistryAndAddShopRejected() {
        ShopRegistry r = ShopRegistry.builder()
                .partnerId(1L).apiPartnerKey("k")
                .shop(ShopConfig.of("x", SiteEnum.INTERNATIONAL, 9L, "t"))
                .build();
        assertThrows(IllegalArgumentException.class,
                () -> new ShopeeClientBuilder()
                        .partnerId(1L).apiPartnerKey("k")
                        .registry(r)
                        .addShop("y", 2L, SiteEnum.INTERNATIONAL, "t", null).build());
    }

    @Test
    void manualClientWithoutShopsStaysCredentialOnly() {
        ShopeeClient client = new ShopeeClientBuilder()
                .partnerId(1L).apiPartnerKey("k")
                .build();
        // no registry: explicit-token mode still works
        assertEquals(1L, client.partnerId());
    }

    @Test
    void setXxxAliasesBehaveLikeFluentSetters() {
        ShopeeClient client = new ShopeeClientBuilder()
                .setPartnerId(80001L)
                .setApiPartnerKey("k")
                .setHost(HostConstants.CHINA)
                .setConnectTimeoutMs(1234)
                .setReadTimeoutMs(5678)
                .setIgnoreSslCheck(false)
                .setAutoRefreshTokens(false)
                .build();
        assertEquals(80001L, client.partnerId());
        assertEquals(HostConstants.CHINA, client.host());
        assertTrue(!client.isAutoRefreshTokens());
    }
}