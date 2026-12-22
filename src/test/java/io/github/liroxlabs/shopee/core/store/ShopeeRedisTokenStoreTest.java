package io.github.liroxlabs.shopee.core.store;

import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ShopeeRedisTokenStore} against a mocked Lettuce
 * connection - no real Redis server required.
 */
class ShopeeRedisTokenStoreTest {

    private StatefulRedisConnection<String, String> connection;
    private RedisCommands<String, String> commands;
    private ShopeeRedisTokenStore store;

    @BeforeEach
    void setUp() {
        connection = mock(StatefulRedisConnection.class);
        commands = mock(RedisCommands.class);
        when(connection.sync()).thenReturn(commands);
        store = ShopeeRedisTokenStore.of(connection, "shopee:token:");
    }

    @Test
    void loadReturnsNullWhenBothKeysMissing() {
        when(commands.get("shopee:token:100:access")).thenReturn(null);
        when(commands.get("shopee:token:100:refresh")).thenReturn(null);

        assertNull(store.load(100));
    }

    @Test
    void loadReturnsPairWhenBothKeysPresent() {
        when(commands.get("shopee:token:100:access")).thenReturn("at-1");
        when(commands.get("shopee:token:100:refresh")).thenReturn("rt-1");

        ShopeeTokenPair pair = store.load(100);

        assertNotNull(pair);
        assertEquals("at-1", pair.getAccessToken());
        assertEquals("rt-1", pair.getRefreshToken());
    }

    @Test
    void loadReturnsPairWithPartialValues() {
        when(commands.get("shopee:token:7:access")).thenReturn("at-only");

        ShopeeTokenPair pair = store.load(7);

        assertNotNull(pair);
        assertEquals("at-only", pair.getAccessToken());
        assertNull(pair.getRefreshToken());
    }

    @Test
    void saveWritesBothKeys() {
        store.save(42, "at-42", "rt-42");

        verify(commands).set("shopee:token:42:access", "at-42");
        verify(commands).set("shopee:token:42:refresh", "rt-42");
    }

    @Test
    void saveSkipsNullValues() {
        store.save(42, "at-only", null);

        verify(commands).set("shopee:token:42:access", "at-only");
        verify(commands, never()).set(eq("shopee:token:42:refresh"), any());
    }

    @Test
    void customKeyPrefixIsUsed() {
        ShopeeRedisTokenStore custom = ShopeeRedisTokenStore.of(connection, "tok:");
        when(commands.get("tok:5:access")).thenReturn("a");

        assertNotNull(custom.load(5));

        custom.save(5, null, "r");
        verify(commands).set("tok:5:refresh", "r");
        verify(commands, never()).set(eq("shopee:token:5:access"), any());
    }

    /** A trivial custom codec (one plain key) standing in for an existing cache layout. */
    private static final class TestCodecShopee implements ShopeeRedisTokenCodec {
        @Override
        public ShopeeTokenPair load(RedisCommands<String, String> commands, long shopId) {
            String v = commands.get("cache:token:" + shopId);
            if (v == null || v.isEmpty()) {
                return null;
            }
            String[] p = v.split("\\|");
            return new ShopeeTokenPair(p[0], p.length > 1 ? p[1] : null);
        }

        @Override
        public void save(RedisCommands<String, String> commands, long shopId,
                         String accessToken, String refreshToken, Long expireAtEpochSec) {
            String v = commands.get("cache:token:" + shopId);
            String[] old = (v != null) ? v.split("\\|") : new String[0];
            if (accessToken == null && old.length > 0) { accessToken = old[0]; }
            if (refreshToken == null && old.length > 1) { refreshToken = old[1]; }
            StringBuilder sb = new StringBuilder();
            if (accessToken != null) { sb.append(accessToken); }
            if (refreshToken != null) { sb.append('|').append(refreshToken); }
            if (expireAtEpochSec != null) { sb.append('|').append(expireAtEpochSec); }
            commands.set("cache:token:" + shopId, sb.toString());
        }
    }

    @Test
    void customCodecIsUsedForKeyAndValue() {
        ShopeeRedisTokenStore custom = ShopeeRedisTokenStore.of(connection, new TestCodecShopee());

        when(commands.get("cache:token:9")).thenReturn("a9|r9|123");

        ShopeeTokenPair pair = custom.load(9);
        assertNotNull(pair);
        assertEquals("a9", pair.getAccessToken());
        assertEquals("r9", pair.getRefreshToken());
        verify(commands, never()).get("shopee:token:9:access");
    }

    @Test
    void saveWithExpireDelegatesToCodec() {
        ShopeeRedisTokenStore custom = ShopeeRedisTokenStore.of(connection, new TestCodecShopee());

        custom.save(9, "a-new", "r-new", 100000L);

        verify(commands).set("cache:token:9", "a-new|r-new|100000");
    }

    @Test
    void saveWithoutExpireOmitsField() {
        ShopeeRedisTokenStore custom = ShopeeRedisTokenStore.of(connection, new TestCodecShopee());

        custom.save(9, "a-only", "r-only"); // 3-arg overload -> null expiry

        verify(commands).set("cache:token:9", "a-only|r-only");
    }

    @Test
    void codecIsExposedForIntrospection() {
        ShopeeRedisTokenCodec codec = new TestCodecShopee();
        ShopeeRedisTokenStore store = ShopeeRedisTokenStore.of(connection, codec);

        assertSame(codec, store.getCodec());
    }
}