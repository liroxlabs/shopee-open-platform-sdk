package io.github.liroxlabs.shopee.core.store;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;

import io.github.liroxlabs.shopee.core.store.RedisTokenRefreshCoordinator;

import io.lettuce.core.ScriptOutputType;
import io.lettuce.core.SetArgs;
import io.lettuce.core.api.sync.RedisCommands;

/**
 * SET NX + Lua compare-and-delete refresh mutual exclusion (mocked Lettuce).
 */
class RedisTokenRefreshCoordinatorTest {

    @SuppressWarnings("unchecked")
    private static RedisCommands<String, String> mockCommands() {
        return mock(RedisCommands.class);
    }

    @Test
    void setOkAcquiresLock() {
        RedisCommands<String, String> commands = mockCommands();
        when(commands.set(eq("shopee:token:lock:42"), eq("host-a"), any(SetArgs.class)))
                .thenReturn("OK");

        RedisTokenRefreshCoordinator coord =
                new RedisTokenRefreshCoordinator(commands, "host-a");

        assertTrue(coord.tryBeginRefresh(42L));
        verify(commands).set(eq("shopee:token:lock:42"), eq("host-a"), any(SetArgs.class));
    }

    @Test
    void setBusyDeclines() {
        RedisCommands<String, String> commands = mockCommands();
        when(commands.set(anyString(), anyString(), any(SetArgs.class))).thenReturn(null);

        RedisTokenRefreshCoordinator coord =
                new RedisTokenRefreshCoordinator(commands, "host-a");

        assertFalse(coord.tryBeginRefresh(42L));
    }

    @Test
    void releaseIsLuaCompareAndDel() {
        RedisCommands<String, String> commands = mockCommands();
        RedisTokenRefreshCoordinator coord =
                new RedisTokenRefreshCoordinator(commands, "host-a");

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
        RedisTokenRefreshCoordinator coord =
                new RedisTokenRefreshCoordinator(commands, "host-a");

        coord.endRefresh(42L); // must not throw: the TTL expires the lock anyway
    }

    @Test
    void customPrefixAndHolder() {
        RedisCommands<String, String> commands = mockCommands();
        when(commands.set(eq("my:lock:7"), eq("pod-2"), any(SetArgs.class))).thenReturn("OK");

        RedisTokenRefreshCoordinator coord =
                new RedisTokenRefreshCoordinator(commands, "my:lock:", "pod-2");

        assertTrue(coord.tryBeginRefresh(7L));
    }

    @Test
    void rejectsBlankArguments() {
        RedisCommands<String, String> commands = mockCommands();
        assertThrows(IllegalArgumentException.class,
                () -> new RedisTokenRefreshCoordinator(null, "host-a"));
        assertThrows(IllegalArgumentException.class,
                () -> new RedisTokenRefreshCoordinator(commands, ""));
        assertThrows(IllegalArgumentException.class,
                () -> new RedisTokenRefreshCoordinator(commands, "   "));
    }
}