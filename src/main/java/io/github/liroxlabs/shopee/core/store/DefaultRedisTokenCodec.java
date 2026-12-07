package io.github.liroxlabs.shopee.core.store;

import io.lettuce.core.api.sync.RedisCommands;

/**
 * The historical Redis layout used by {@link RedisTokenStore}: two
 * plain-string keys per shop,
 *
 * <pre>
 * &lt;keyPrefix&gt;&lt;shopId&gt;:access   -> the access token verbatim
 * &lt;keyPrefix&gt;&lt;shopId&gt;:refresh  -> the refresh token verbatim
 * </pre>
 *
 * <p>Values are the raw token strings (no envelope). {@code expireAtEpochSec}
 * is ignored - this layout has no place for an expiry.
 *
 * @see TokenStoreSpec#DEFAULT_REDIS_KEY_PREFIX
 */
public final class DefaultRedisTokenCodec implements RedisTokenCodec {

    private final String keyPrefix;

    public DefaultRedisTokenCodec() {
        this(TokenStoreSpec.DEFAULT_REDIS_KEY_PREFIX);
    }

    public DefaultRedisTokenCodec(String keyPrefix) {
        if (keyPrefix == null || keyPrefix.isEmpty()) {
            throw new IllegalArgumentException("keyPrefix is required");
        }
        this.keyPrefix = keyPrefix;
    }

    /** @return the configured key prefix, e.g. {@code shopee:token:}. */
    public String getKeyPrefix() {
        return keyPrefix;
    }

    @Override
    public TokenPair load(RedisCommands<String, String> commands, long shopId) {
        String at = commands.get(keyPrefix + shopId + ":access");
        String rt = commands.get(keyPrefix + shopId + ":refresh");
        if (at == null && rt == null) {
            return null;
        }
        return new TokenPair(at, rt);
    }

    @Override
    public void save(RedisCommands<String, String> commands, long shopId,
                     String accessToken, String refreshToken, Long expireAtEpochSec) {
        if (accessToken != null) {
            commands.set(keyPrefix + shopId + ":access", accessToken);
        }
        if (refreshToken != null) {
            commands.set(keyPrefix + shopId + ":refresh", refreshToken);
        }
    }
}