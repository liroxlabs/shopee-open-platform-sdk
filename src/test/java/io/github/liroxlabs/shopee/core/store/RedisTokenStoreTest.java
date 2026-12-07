package io.github.liroxlabs.shopee.core.store;

import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for {@link RedisTokenStore} against a mocked Lettuce
 * connection - no real Redis server required.
 */
class RedisTokenStoreTest {

    private StatefulRedisConnection<String, String> connection;
    private RedisCommands<String, String> commands;
    private RedisTokenStore store;

    @BeforeEach
    void setUp() {
        connection = mock(StatefulRedisConnection.class);
        commands = mock(RedisCommands.class);
        when(connection.sync()).thenReturn(commands);
        store = RedisTokenStore.of(connection, "shopee:token:");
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

        TokenPair pair = store.load(100);

        assertNotNull(pair);
        assertEquals("at-1", pair.getAccessToken());
        assertEquals("rt-1", pair.getRefreshToken());
    }

    @Test
    void loadReturnsPairWithPartialValues() {
        when(commands.get("shopee:token:7:access")).thenReturn("at-only");

        TokenPair pair = store.load(7);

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
        RedisTokenStore custom = RedisTokenStore.of(connection, "tok:");
        when(commands.get("tok:5:access")).thenReturn("a");

        assertNotNull(custom.load(5));

        custom.save(5, null, "r");
        verify(commands).set("tok:5:refresh", "r");
        verify(commands, never()).set(eq("shopee:token:5:access"), any());
    }

    /** A trivial custom codec (one plain key) standing in for an existing cache layout. */
    private static final class TestCodec implements RedisTokenCodec {
        @Override
        public TokenPair load(RedisCommands<String, String> commands, long shopId) {
            String v = commands.get("cache:token:" + shopId);
            if (v == null || v.isEmpty()) {
                return null;
            }
            String[] p = v.split("\\|");
            return new TokenPair(p[0], p.length > 1 ? p[1] : null);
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
        RedisTokenStore custom = RedisTokenStore.of(connection, new TestCodec());

        when(commands.get("cache:token:9")).thenReturn("a9|r9|123");

        TokenPair pair = custom.load(9);
        assertNotNull(pair);
        assertEquals("a9", pair.getAccessToken());
        assertEquals("r9", pair.getRefreshToken());
        verify(commands, never()).get("shopee:token:9:access");
    }

    @Test
    void saveWithExpireDelegatesToCodec() {
        RedisTokenStore custom = RedisTokenStore.of(connection, new TestCodec());

        custom.save(9, "a-new", "r-new", 100000L);

        verify(commands).set("cache:token:9", "a-new|r-new|100000");
    }

    @Test
    void saveWithoutExpireOmitsField() {
        RedisTokenStore custom = RedisTokenStore.of(connection, new TestCodec());

        custom.save(9, "a-only", "r-only"); // 3-arg overload -> null expiry

        verify(commands).set("cache:token:9", "a-only|r-only");
    }

    @Test
    void codecIsExposedForIntrospection() {
        RedisTokenCodec codec = new TestCodec();
        RedisTokenStore store = RedisTokenStore.of(connection, codec);

        assertSame(codec, store.getCodec());
    }
}