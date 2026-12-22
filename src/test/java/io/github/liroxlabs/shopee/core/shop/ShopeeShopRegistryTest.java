package io.github.liroxlabs.shopee.core.shop;

import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.constants.HostConstants;
import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class ShopeeShopRegistryTest {

    @Test
    void lookupByShopIdAndAlias() {
        ShopeeShopConfig sg = ShopeeShopConfig.of("sg-main-shop", ShopeeSiteEnum.INTERNATIONAL,
                1001094L, "token-1", "refresh-1");
        ShopeeShopConfig my = ShopeeShopConfig.of("my-shop-1", ShopeeSiteEnum.CHINA, 209920L, "token-2");
        ShopeeShopRegistry reg = ShopeeShopRegistry.builder()
                .partnerId(80801L)
                .apiPartnerKey("key")
                .shop(sg)
                .shop(my)
                .build();

        assertEquals("sg-main-shop", reg.require(1001094L).getName());
        assertEquals(209920L, reg.require("my-shop-1").getScopeId());
        assertEquals(2, reg.allShops().size());

        ShopTarget t = reg.target("sg-main-shop");
        assertEquals(HostConstants.INTERNATIONAL, t.getHost());
        assertEquals("token-1", t.getAccessToken());
        assertEquals("refresh-1", t.getRefreshToken());

        assertThrows(IllegalArgumentException.class, () -> reg.require(999L));
        assertThrows(IllegalArgumentException.class, () -> reg.require("nope"));
    }

    @Test
    void updateTokensInPlace() {
        ShopeeShopConfig sg = ShopeeShopConfig.of("sg", ShopeeSiteEnum.SANDBOX, 1L, "old", "old-r");
        ShopeeShopRegistry reg = ShopeeShopRegistry.builder()
                .partnerId(1L)
                .apiPartnerKey("k")
                .shop(sg)
                .build();
        reg.updateTokens(1L, "new", "new-r");
        assertEquals("new", reg.target(1L).getAccessToken());
        assertEquals("new-r", reg.target(1L).getRefreshToken());
    }

    @Test
    void updateTokensNotifiesListenerWithExpireAt() {
        ShopeeShopConfig sg = ShopeeShopConfig.of("sg", ShopeeSiteEnum.SANDBOX, 1L, "old", "old-r");
        ShopeeShopRegistry reg = ShopeeShopRegistry.builder()
                .partnerId(1L)
                .apiPartnerKey("k")
                .shop(sg)
                .build();
        final Long[] expireSeen = new Long[1];
        final int[] threeArgCalls = new int[1];
        reg.setTokenUpdateListener(new ShopeeTokenUpdateListener() {
            @Override
            public void onTokensUpdated(long shopId, String accessToken, String refreshToken) {
                threeArgCalls[0]++;
            }

            @Override
            public void onTokensUpdated(long shopId, String accessToken, String refreshToken,
                                        Long expireAtEpochSec) {
                expireSeen[0] = expireAtEpochSec;
            }
        });

        reg.updateTokens(1L, "new", "new-r", 1234567L);
        assertEquals("new", reg.target(1L).getAccessToken());
        assertEquals(Long.valueOf(1234567L), expireSeen[0]);
        assertEquals(0, threeArgCalls[0]);

        // 3-arg overload keeps working and passes a null expiry
        reg.updateTokens(1L, "new2", "new2-r");
        assertNull(expireSeen[0]);
    }

    @Test
    void updateTokensWithExpireReachesThreeArgListenerViaDefaultMethod() {
        ShopeeShopConfig sg = ShopeeShopConfig.of("sg", ShopeeSiteEnum.SANDBOX, 1L, "old", "old-r");
        ShopeeShopRegistry reg = ShopeeShopRegistry.builder()
                .partnerId(1L)
                .apiPartnerKey("k")
                .shop(sg)
                .build();
        final String[] atSeen = new String[1];
        reg.setTokenUpdateListener((shopId, at, rt) -> atSeen[0] = at);

        reg.updateTokens(1L, "via-default", "r", 999L);

        assertEquals("via-default", atSeen[0]);
    }

    @Test
    void fromPropertiesParsesPartnerAndShops() {
        Properties p = new Properties();
        p.setProperty("shopee.partner-id", "777001");
        p.setProperty("shopee.api-partner-key", "key123");
        p.setProperty("shopee.auto-refresh-tokens", "false");
        p.setProperty("shopee.host", HostConstants.CHINA);
        // shop 1: bracket index + kebab-case keys
        p.setProperty("shopee.shops[0].name", "sg-shop");
        p.setProperty("shopee.shops[0].shop-id", "111");
        p.setProperty("shopee.shops[0].site", "international");
        p.setProperty("shopee.shops[0].access-token", "t-111");
        // shop 2: dot index + camelCase / snake_case key styles
        p.setProperty("shopee.shops.1.name", "cn-shop");
        p.setProperty("shopee.shops.1.shopId", "222");
        p.setProperty("shopee.shops[1].site", "china");
        p.setProperty("shopee.shops[1].access_token", "t-222");
        p.setProperty("shopee.shops[1].refreshToken", "r-222");
        // an unrelated key must be ignored
        p.setProperty("other.partner-id", "1");

        ShopeeShopRegistry reg = ShopeeShopRegistry.fromProperties(p);
        assertEquals(777001L, reg.partnerId());
        assertEquals("key123", reg.apiPartnerKey());
        assertEquals(false, reg.isAutoRefreshTokens());
        assertEquals(2, reg.allShops().size());
        assertEquals(HostConstants.INTERNATIONAL, reg.require("sg-shop").getHost());
        assertEquals(111L, reg.require("sg-shop").getScopeId());
        assertEquals("t-111", reg.require(111L).getAccessToken());
        assertEquals(HostConstants.CHINA, reg.require("cn-shop").getHost());
        assertEquals(222L, reg.require("cn-shop").getScopeId());
        assertEquals("t-222", reg.require(222L).getAccessToken());
        assertEquals("r-222", reg.require(222L).getRefreshToken());
    }

    @Test
    void fromPropertiesSupportsCustomPrefix() {
        Properties p = new Properties();
        p.setProperty("myapp.shopee.partnerId", "9");
        p.setProperty("myapp.shopee.api_partner_key", "k");
        p.setProperty("myapp.shopee.shops.0.name", "s");
        p.setProperty("myapp.shopee.shops.0.shop_id", "1");
        p.setProperty("myapp.shopee.shops.0.site", "sandbox");
        p.setProperty("myapp.shopee.shops.0.access-token", "t");

        ShopeeShopRegistry reg = ShopeeShopRegistry.fromProperties(p, "myapp.shopee");
        assertEquals(9L, reg.partnerId());
        assertEquals("k", reg.apiPartnerKey());
        assertEquals(HostConstants.SANDBOX, reg.require("s").getHost());
        // default prefix must NOT pick up myapp.* keys
        assertEquals(0L, io.github.liroxlabs.shopee.core.shop.ShopeeProperties
                .parse(p).partnerId());
    }

    @Test
    void fromPropertiesValidates() {
        Properties missingKey = new Properties();
        missingKey.setProperty("shopee.partner-id", "1");
        assertThrows(ShopeeApiException.class, () -> ShopeeShopRegistry.fromProperties(missingKey));

        Properties noShops = new Properties();
        noShops.setProperty("shopee.partner-id", "1");
        noShops.setProperty("shopee.api-partner-key", "k");
        assertThrows(ShopeeApiException.class, () -> ShopeeShopRegistry.fromProperties(noShops));

        Properties badShopId = new Properties();
        badShopId.setProperty("shopee.partner-id", "1");
        badShopId.setProperty("shopee.api-partner-key", "k");
        badShopId.setProperty("shopee.shops[0].name", "x");
        badShopId.setProperty("shopee.shops[0].site", "international");
        assertThrows(ShopeeApiException.class, () -> ShopeeShopRegistry.fromProperties(badShopId));

        Properties badPartnerId = new Properties();
        badPartnerId.setProperty("shopee.partner-id", "abc");
        badPartnerId.setProperty("shopee.api-partner-key", "k");
        badPartnerId.setProperty("shopee.shops[0].name", "x");
        badPartnerId.setProperty("shopee.shops[0].shop-id", "1");
        badPartnerId.setProperty("shopee.shops[0].site", "international");
        assertThrows(ShopeeApiException.class, () -> ShopeeShopRegistry.fromProperties(badPartnerId));
    }

    @Test
    void placeholderSubstitution() {
        assertEquals("plain", ShopeeShopRegistry.placeholder("plain"));
        assertEquals("", ShopeeShopRegistry.placeholder("${SHOPEE_SDK_UNSET_VAR_XYZ}"));
        assertEquals("x-", ShopeeShopRegistry.placeholder("x-${SHOPEE_SDK_UNSET_VAR_XYZ}"));
        assertNull(ShopeeShopRegistry.placeholder(null));
    }

    @Test
    void builderRequiresPartnerAndShops() {
        assertThrows(IllegalArgumentException.class,
                () -> ShopeeShopRegistry.builder().apiPartnerKey("k").build());
        assertThrows(IllegalArgumentException.class,
                () -> ShopeeShopRegistry.builder().partnerId(1L).apiPartnerKey("k").build());
    }

    @Test
    void siteEnumResolvesNamesAndFullUrls() {
        assertEquals(HostConstants.INTERNATIONAL, ShopeeSiteEnum.resolveHost("international"));
        assertEquals(HostConstants.CHINA, ShopeeSiteEnum.resolveHost("CHINA"));
        assertEquals(HostConstants.AMERICAS, ShopeeSiteEnum.resolveHost("americas"));
        assertEquals(HostConstants.SANDBOX, ShopeeSiteEnum.resolveHost("sandbox"));
        assertEquals(HostConstants.SANDBOX_CHINA, ShopeeSiteEnum.resolveHost("sandbox-china"));
        assertEquals("https://my.custom.gateway.com",
                ShopeeSiteEnum.resolveHost("https://my.custom.gateway.com"));
        assertEquals(null, ShopeeSiteEnum.resolveHost(null));
        assertThrows(IllegalArgumentException.class, () -> ShopeeSiteEnum.resolveHost("nowhere"));
    }

    @Test
    void fromPropertiesResolvesHostSiteNames() {
        Properties p = new Properties();
        p.setProperty("shopee.partner-id", "1");
        p.setProperty("shopee.api-partner-key", "k");
        // client-level host accepts a site name too
        p.setProperty("shopee.host", "china");
        p.setProperty("shopee.shops[0].name", "s");
        p.setProperty("shopee.shops[0].shop-id", "1");
        p.setProperty("shopee.shops[0].site", "sandbox-china");
        p.setProperty("shopee.shops[0].access-token", "t");

        ShopeeShopRegistry reg = ShopeeShopRegistry.fromProperties(p);
        assertEquals(HostConstants.SANDBOX_CHINA, reg.require("s").getHost());
        assertEquals(HostConstants.CHINA, ShopeeProperties.parse(p).host());

        // an unknown site name is a config parse error
        p.setProperty("shopee.host", "moonbase");
        assertThrows(ShopeeApiException.class, () -> ShopeeShopRegistry.fromProperties(p));
    }
}