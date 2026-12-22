package io.github.liroxlabs.shopee.core.store;

import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;

import java.time.Duration;

/**
 * Token store backed by Redis, implemented with the Lettuce client.
 *
 * <p>Lettuce is an <b>optional</b> dependency of this SDK - add
 * {@code io.lettuce:lettuce-core} to your project (it is not pulled in
 * transitively). {@link #create(ShopeeTokenStoreSpec)} fails fast with a clear
 * error when Lettuce is not on the classpath.
 *
 * <p>A config-driven store always uses the built-in
 * {@link ShopeeDefaultRedisTokenCodec} (two plain-value keys
 * {@code <prefix><shopId>:access} / {@code <prefix><shopId>:refresh}).
 * An existing token cache in another key/value layout is wired in code via
 * a custom {@link ShopeeRedisTokenCodec} (see
 * {@link #of(io.lettuce.core.api.StatefulRedisConnection, ShopeeRedisTokenCodec)}).
 *
 * <p>Connection model: a single multiplexed, thread-safe Netty connection
 * (Lettuce's default model). Both the {@link StatefulRedisConnection} and
 * its sync command proxy are safe to share across threads, so there is no
 * per-call connection checkout (unlike the previous Jedis-pool
 * implementation). {@code redis.timeout-ms} maps to Lettuce's command
 * timeout.
 */
public final class ShopeeRedisTokenStore implements ShopeeTokenStore {

    private final StatefulRedisConnection<String, String> connection;
    private final RedisCommands<String, String> commands;
    private final ShopeeRedisTokenCodec codec;
    /** The client we created ourselves; non-null only for {@link #create(ShopeeTokenStoreSpec)}. */
    private final RedisClient ownedClient;

    private ShopeeRedisTokenStore(StatefulRedisConnection<String, String> connection,
                                  ShopeeRedisTokenCodec codec, RedisClient ownedClient) {
        this.connection = connection;
        this.commands = connection.sync();
        this.codec = codec;
        this.ownedClient = ownedClient;
    }

    /** Builds a store from the parsed {@code shopee.token-store.redis.*} configuration. */
    public static ShopeeRedisTokenStore create(ShopeeTokenStoreSpec spec) {
        try {
            Class.forName("io.lettuce.core.RedisClient");
        } catch (ClassNotFoundException e) {
            throw new ShopeeApiException("config_parse_error",
                    "shopee.token-store.type=redis requires the optional dependency "
                            + "'io.lettuce:lettuce-core' on your classpath", (String) null);
        }
        RedisURI.Builder uri = RedisURI.builder()
                .withHost(spec.getRedisHost())
                .withPort(spec.getRedisPort())
                .withDatabase(spec.getRedisDatabase())
                .withTimeout(Duration.ofMillis(spec.getRedisTimeoutMs()));
        if (spec.getRedisPassword() != null && !spec.getRedisPassword().isEmpty()) {
            // CharSequence overload: withPassword(String) is deprecated in Lettuce 6.9
            CharSequence password = spec.getRedisPassword();
            uri.withPassword(password);
        }
        RedisClient client = RedisClient.create(uri.build());
        StatefulRedisConnection<String, String> connection = client.connect();
        return new ShopeeRedisTokenStore(
                connection, new ShopeeDefaultRedisTokenCodec(spec.getRedisKeyPrefix()), client);
    }

    /**
     * Creates a store around an existing connection (e.g. a Spring-managed
     * Lettuce connection, or a test double) using the default two-key layout
     * with the given prefix. The caller owns the connection's lifecycle -
     * {@link #close()} on this store does NOT close a caller-provided
     * connection.
     */
    public static ShopeeRedisTokenStore of(StatefulRedisConnection<String, String> connection,
                                           String keyPrefix) {
        return of(connection, new ShopeeDefaultRedisTokenCodec(keyPrefix));
    }

    /**
     * Creates a store around an existing connection with a custom
     * {@link ShopeeRedisTokenCodec} - e.g. to read from / write to an existing
     * token cache in any key/value layout. The caller owns the connection's
     * lifecycle - {@link #close()} on this store does NOT close a
     * caller-provided connection.
     */
    public static ShopeeRedisTokenStore of(StatefulRedisConnection<String, String> connection,
                                           ShopeeRedisTokenCodec codec) {
        if (codec == null) {
            throw new IllegalArgumentException("codec is required");
        }
        return new ShopeeRedisTokenStore(connection, codec, null);
    }

    /** @return the codec in use (introspection / tests). */
    public ShopeeRedisTokenCodec getCodec() {
        return codec;
    }

    @Override
    public ShopeeTokenPair load(long shopId) {
        return codec.load(commands, shopId);
    }

    @Override
    public void save(long shopId, String accessToken, String refreshToken) {
        save(shopId, accessToken, refreshToken, null);
    }

    @Override
    public void save(long shopId, String accessToken, String refreshToken, Long expireAtEpochSec) {
        codec.save(commands, shopId, accessToken, refreshToken, expireAtEpochSec);
    }

    /**
     * Closes the connection. Only closes resources this store created itself
     * ({@link #create(ShopeeTokenStoreSpec)}); a caller-provided connection
     * ({@link #of(StatefulRedisConnection, String)} /
     * {@link #of(StatefulRedisConnection, ShopeeRedisTokenCodec)}) is left open.
     */
    public void close() {
        if (ownedClient != null) {
            ownedClient.shutdown();
        } else {
            connection.close();
        }
    }
}