package io.github.liroxlabs.shopee.core.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Properties;

import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.store.TokenStoreSpec;

class ShopeePropertiesTest {

    private Properties base() {
        Properties p = new Properties();
        p.setProperty("shopee.partner-id", "1");
        p.setProperty("shopee.api-partner-key", "k");
        p.setProperty("shopee.shops[0].name", "s");
        p.setProperty("shopee.shops[0].shop-id", "1");
        p.setProperty("shopee.shops[0].site", "international");
        p.setProperty("shopee.shops[0].access-token", "t");
        return p;
    }

    @Test
    void tokenStoreSpecAbsent() {
        assertNull(ShopeeProperties.parse(base()).tokenStore());
    }

    @Test
    void tokenStoreSpecParses() {
        Properties p = base();
        p.setProperty("shopee.token-store.type", "redis");
        p.setProperty("shopee.token-store.db.table", "my_tokens");
        p.setProperty("shopee.token-store.redis.host", "10.0.0.1");
        p.setProperty("shopee.token-store.redis.port", "6380");
        p.setProperty("shopee.token-store.redis.password", "pw");
        p.setProperty("shopee.token-store.redis.database", "2");
        p.setProperty("shopee.token-store.redis.key-prefix", "app:tok:");
        p.setProperty("shopee.token-store.redis.timeout-ms", "5000");

        TokenStoreSpec s = ShopeeProperties.parse(p).tokenStore();
        assertNotNull(s);
        assertEquals("redis", s.getType());
        assertEquals("my_tokens", s.getDbTable());
        assertEquals("10.0.0.1", s.getRedisHost());
        assertEquals(6380, s.getRedisPort());
        assertEquals("pw", s.getRedisPassword());
        assertEquals(2, s.getRedisDatabase());
        assertEquals("app:tok:", s.getRedisKeyPrefix());
        assertEquals(5000, s.getRedisTimeoutMs());
    }

    @Test
    void unknownTokenTypeRejectedOnBuild() {
        Properties p = base();
        p.setProperty("shopee.token-store.type", "memcached");
        assertThrows(ShopeeApiException.class,
                () -> ShopeeClientBuilder.fromProperties(p).build());
    }

    @Test
    void databaseTypeRequiresDataSource() {
        Properties p = base();
        p.setProperty("shopee.token-store.type", "database");
        assertThrows(ShopeeApiException.class,
                () -> ShopeeClientBuilder.fromProperties(p).build());
    }

    @Test
    void legacyFileTypeNowRejected() {
        // the "file" mode was removed: "no store" is now expressed by omitting
        // shopee.token-store.type entirely
        Properties p = base();
        p.setProperty("shopee.token-store.type", "file");
        assertThrows(ShopeeApiException.class,
                () -> ShopeeClientBuilder.fromProperties(p).build());
    }

    @Test
    void renamedLegacyPartnerKeyRejected() {
        // shopee.partner-key was renamed to shopee.api-partner-key (Open API and
        // Push Mechanism now use separate keys); the old name must fail with a
        // migration hint instead of being silently ignored
        Properties p = new Properties();
        p.setProperty("shopee.partner-id", "1");
        p.setProperty("shopee.partner-key", "legacy");
        p.setProperty("shopee.shops[0].name", "s");
        p.setProperty("shopee.shops[0].shop-id", "1");
        p.setProperty("shopee.shops[0].site", "international");
        ShopeeApiException e = assertThrows(ShopeeApiException.class,
                () -> ShopeeProperties.parse(p));
        assertEquals("config_parse_error", e.getErrorCode());
        assertTrue(e.getMessage().contains("api-partner-key"));

        // even with the new key also present, the stale old key is rejected
        p.setProperty("shopee.api-partner-key", "k");
        assertThrows(ShopeeApiException.class, () -> ShopeeProperties.parse(p));
    }

    @Test
    void pushPartnerKeyParsesWhenPresent() {
        Properties p = base();
        p.setProperty("shopee.push-partner-key", "push-k");
        assertEquals("push-k", ShopeeProperties.parse(p).pushPartnerKey());
    }

    @Test
    void pushPartnerKeyIsOptional() {
        assertNull(ShopeeProperties.parse(base()).pushPartnerKey());
    }

    @Test
    void pushPartnerKeyRelaxedBinding() {
        Properties p = base();
        p.setProperty("shopee.push_partner_key", "push-k");
        assertEquals("push-k", ShopeeProperties.parse(p).pushPartnerKey());
    }

    @Test
    void pushPartnerKeyWorksWithoutShops() {
        // push-only setup: parse() alone does not require partner credentials
        // or shops - the application reads pushPartnerKey() for the PushReceiver
        Properties p = new Properties();
        p.setProperty("shopee.push-partner-key", "push-k");
        assertEquals("push-k", ShopeeProperties.parse(p).pushPartnerKey());
    }
}
