package io.github.liroxlabs.shopee.core.store;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Parsed {@code shopee.token-store.*} configuration values.
 *
 * <pre>
 * shopee.token-store.type=database
 * shopee.token-store.db.table=shopee_shop_token
 *
 * shopee.token-store.redis.host=127.0.0.1
 * shopee.token-store.redis.port=6379
 * shopee.token-store.redis.password=
 * shopee.token-store.redis.database=0
 * shopee.token-store.redis.key-prefix=shopee:token:
 * shopee.token-store.redis.timeout-ms=2000
 * </pre>
 *
 * <p>{@code toString()} intentionally omits the redis password.
 *
 * <p>A config-driven redis store always uses the built-in
 * {@link ShopeeDefaultRedisTokenCodec} (two plain-value keys). An existing token
 * cache in another key/value layout is wired in code via
 * {@link ShopeeRedisTokenStore#of(io.lettuce.core.api.StatefulRedisConnection, ShopeeRedisTokenCodec)}
 * + {@code ShopeeClientBuilder.tokenStore(...)}.
 */
@Setter
@Getter
@ToString(exclude = "redisPassword")
public final class ShopeeTokenStoreSpec {

    public static final String TYPE_DATABASE = "database";
    public static final String TYPE_REDIS = "redis";

    public static final String DEFAULT_DB_TABLE = "shopee_shop_token";
    public static final String DEFAULT_REDIS_KEY_PREFIX = "shopee:token:";

    /** database / redis. Null or empty = no store (tokens only from configuration). */
    private String type;
    private String dbTable = DEFAULT_DB_TABLE;
    private String redisHost = "127.0.0.1";
    private int redisPort = 6379;
    private String redisPassword;
    private int redisDatabase = 0;
    private String redisKeyPrefix = DEFAULT_REDIS_KEY_PREFIX;
    private int redisTimeoutMs = 2000;

}