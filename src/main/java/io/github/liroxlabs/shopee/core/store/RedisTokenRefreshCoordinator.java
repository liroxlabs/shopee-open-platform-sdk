package io.github.liroxlabs.shopee.core.store;

import io.lettuce.core.ScriptOutputType;
import io.lettuce.core.SetArgs;
import io.lettuce.core.api.sync.RedisCommands;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * {@link TokenRefreshCoordinator} backed by Redis:
 * {@code SET <prefix><shopId> <holder> NX PX <ttl>}. Release is a Lua
 * compare-and-delete so a stale release can never remove another holder's
 * lock. The TTL (default 10s) bounds how long a crashed holder can block the
 * other instances.
 *
 * <p>Lettuce is an <b>optional</b> dependency of this SDK; the commands
 * object is passed in (e.g. from the same Lettuce connection used by a
 * {@link RedisTokenStore#of(io.lettuce.core.api.StatefulRedisConnection, String)}
 * store), so this class adds no dependency of its own.
 */
public final class RedisTokenRefreshCoordinator implements TokenRefreshCoordinator {

    private static final Logger log =
            LoggerFactory.getLogger(RedisTokenRefreshCoordinator.class);

    public static final String DEFAULT_KEY_PREFIX = "shopee:token:lock:";
    public static final long DEFAULT_TTL_MILLIS = 10_000L;

    private static final String RELEASE_LUA =
            "if redis.call('get', KEYS[1]) == ARGV[1] then return redis.call('del', KEYS[1]) "
                    + "else return 0 end";

    private final RedisCommands<String, String> commands;
    private final String keyPrefix;
    private final String holderId;
    private final long ttlMillis;

    public RedisTokenRefreshCoordinator(RedisCommands<String, String> commands, String holderId) {
        this(commands, DEFAULT_KEY_PREFIX, holderId, DEFAULT_TTL_MILLIS);
    }

    public RedisTokenRefreshCoordinator(RedisCommands<String, String> commands, String keyPrefix,
                                        String holderId) {
        this(commands, keyPrefix, holderId, DEFAULT_TTL_MILLIS);
    }

    /** Package-visible constructor with an injectable TTL (tests). */
    RedisTokenRefreshCoordinator(RedisCommands<String, String> commands, String keyPrefix,
                                 String holderId, long ttlMillis) {
        if (commands == null) {
            throw new IllegalArgumentException("commands is required");
        }
        if (keyPrefix == null || keyPrefix.isEmpty()) {
            throw new IllegalArgumentException("keyPrefix is required");
        }
        if (holderId == null || holderId.trim().isEmpty()) {
            throw new IllegalArgumentException("holderId is required");
        }
        this.commands = commands;
        this.keyPrefix = keyPrefix;
        this.holderId = holderId;
        this.ttlMillis = ttlMillis;
    }

    @Override
    public boolean tryBeginRefresh(long shopId) {
        String key = keyPrefix + shopId;
        String result = commands.set(key, holderId, SetArgs.Builder.nx().px(ttlMillis));
        return "OK".equals(result);
    }

    @Override
    public void endRefresh(long shopId) {
        try {
            commands.eval(RELEASE_LUA, ScriptOutputType.INTEGER,
                    new String[] { keyPrefix + shopId }, holderId);
        } catch (RuntimeException e) {
            // release is best-effort: the TTL expires the lock either way
            log.warn("Token refresh lock release failed for shopId={} (the lock TTL will expire it)",
                    shopId, e);
        }
    }
}