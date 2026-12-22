package io.github.liroxlabs.shopee.core.store;

import io.lettuce.core.api.sync.RedisCommands;

/**
 * Controls how a {@link ShopeeRedisTokenStore} maps a shop's token pair to and from
 * Redis keys and values.
 *
 * <p>Built-in codec: {@link ShopeeDefaultRedisTokenCodec} - two plain-value keys
 * {@code <prefix><shopId>:access} and {@code <prefix><shopId>:refresh}.
 *
 * <p>Implement this interface (public no-arg constructor not required -
 * instances are passed directly) to read from / write to an existing token
 * cache in any other key layout or value format. The implementation only
 * needs the Lettuce types this interface references, which are already
 * required by {@link ShopeeRedisTokenStore} itself.
 *
 * <p>Implementations may throw (runtime) exceptions: {@code load} failures at
 * startup are logged per shop (the configured tokens are kept), {@code save}
 * failures after a refresh are logged and never break the API call - the same
 * contract as {@link ShopeeTokenStore} itself.
 *
 * <p>Pass a custom instance via
 * {@link ShopeeRedisTokenStore#of(io.lettuce.core.api.StatefulRedisConnection, ShopeeRedisTokenCodec)}
 * and wire it with {@code ShopeeClientBuilder.tokenStore(...)}; a
 * config-driven store always uses the built-in codec.
 */
public interface ShopeeRedisTokenCodec {

    /**
     * Reads the stored token pair for one shop.
     *
     * @return the stored pair, or null when nothing is stored yet (first run)
     */
    ShopeeTokenPair load(RedisCommands<String, String> commands, long shopId);

    /**
     * Persists a freshly refreshed token pair.
     *
     * @param accessToken  the new access token, or null when the previous
     *                     one must be kept (codecs then read the stored value)
     * @param refreshToken the new refresh token, or null when the previous
     *                     one must be kept
     * @param expireAtEpochSec the absolute expiry of the new access token in
     *                         epoch seconds, or null when unknown - codecs
     *                         that need it decide their fallback (e.g. keep
     *                         the stored value)
     */
    void save(RedisCommands<String, String> commands, long shopId,
              String accessToken, String refreshToken, Long expireAtEpochSec);
}