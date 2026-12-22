package io.github.liroxlabs.shopee.core.store;

import io.lettuce.core.ScriptOutputType;
import io.lettuce.core.SetArgs;
import io.lettuce.core.api.sync.RedisCommands;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * SET NX + Lua compare-and-delete refresh mutual exclusion (mocked Lettuce).
 */
class RedisShopeeTokenRefreshCoordinatorTest {

    @SuppressWarnings("unchecked")
    private static RedisCommands<String, String> mockCommands() {
        return mock(RedisCommands.class);
    }

    @Test
    void setOkAcquiresLock() {
        RedisCommands<String, String> commands = mockCommands();
        when(commands.set(eq("shopee:token:lock:42"), eq("host-a"), any(SetArgs.class)))
                .thenReturn("OK");

        RedisShopeeTokenRefreshCoordinator coord =
                new RedisShopeeTokenRefreshCoordinator(commands, "host-a");

        assertTrue(coord.tryBeginRefresh(42L));
        verify(commands).set(eq("shopee:token:lock:42"), eq("host-a"), any(SetArgs.class));
    }

    @Test
    void setBusyDeclines() {
        RedisCommands<String, String> commands = mockCommands();
        when(commands.set(anyString(), anyString(), any(SetArgs.class))).thenReturn(null);

        RedisShopeeTokenRefreshCoordinator coord =
                new RedisShopeeTokenRefreshCoordinator(commands, "host-a");

        assertFalse(coord.tryBeginRefresh(42L));
    }

    @Test
    void releaseIsLuaCompareAndDel() {
        RedisCommands<String, String> commands = mockCommands();
        RedisShopeeTokenRefreshCoordinator coord =
                new RedisShopeeTokenRefreshCoordinator(commands, "host-a");

        coord.endRefresh(42L);

        verify(commands).eval(
                ArgumentMatchers.<String>argThat(
                        s -> s.contains("KEYS[1]") && s.contains("ARGV[1]")),
                eq(ScriptOutputType.INTEGER),
                eq(new String[] {"shopee:token:lock:42"}),
                eq("host-a"));
    }

    @Test
    void releaseSwallowsConnectionFailure() {
        RedisCommands<String, String> commands = mockCommands();
        when(commands.eval(anyString(), eq(ScriptOutputType.INTEGER), any(String[].class),
                anyString()))
                .thenThrow(new IllegalStateException("connection closed"));
        RedisShopeeTokenRefreshCoordinator coord =
                new RedisShopeeTokenRefreshCoordinator(commands, "host-a");

        coord.endRefresh(42L); // must not throw: the TTL expires the lock anyway
    }

    @Test
    void customPrefixAndHolder() {
        RedisCommands<String, String> commands = mockCommands();
        when(commands.set(eq("my:lock:7"), eq("pod-2"), any(SetArgs.class))).thenReturn("OK");

        RedisShopeeTokenRefreshCoordinator coord =
                new RedisShopeeTokenRefreshCoordinator(commands, "my:lock:", "pod-2");

        assertTrue(coord.tryBeginRefresh(7L));
    }

    @Test
    void rejectsBlankArguments() {
        RedisCommands<String, String> commands = mockCommands();
        assertThrows(IllegalArgumentException.class,
                () -> new RedisShopeeTokenRefreshCoordinator(null, "host-a"));
        assertThrows(IllegalArgumentException.class,
                () -> new RedisShopeeTokenRefreshCoordinator(commands, ""));
        assertThrows(IllegalArgumentException.class,
                () -> new RedisShopeeTokenRefreshCoordinator(commands, "   "));
    }
}