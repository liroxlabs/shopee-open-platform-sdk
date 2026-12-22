package io.github.liroxlabs.shopee.core.store;

/**
 * Pluggable long-term storage for shop access/refresh tokens.
 *
 * <p>Why a store is needed: Shopee rotates the refresh token on every
 * refresh and access tokens only live ~4 hours, so the values in the
 * properties file become stale after the first automatic refresh. With a
 * token store:
 *
 * <ol>
 *   <li>at startup the <b>latest</b> tokens are loaded from the store and
 *       override the properties file values (null from the store keeps the
 *       file values - the first run)</li>
 *   <li>every automatic refresh writes the fresh token pair back into the
 *       store (failure is logged and never breaks the API call)</li>
 * </ol>
 *
 * <p>Built-in implementations: {@link ShopeeDatabaseTokenStore} (JDBC, any
 * {@code java.sql.DataSource}) and {@link ShopeeRedisTokenStore} (Lettuce). When
 * no store is configured, tokens come from the application's configuration
 * only (refreshed tokens then live in memory until the next restart).
 * Custom stores are accepted via
 * {@link io.github.liroxlabs.shopee.core.ShopeeClientBuilder#tokenStore(ShopeeTokenStore)}.
 *
 * <p>Implementations may throw (runtime) exceptions; the SDK catches and
 * logs them. {@code load} is called once per shop at startup, {@code save}
 * on every token refresh.
 */
public interface ShopeeTokenStore {

    /**
     * @param shopId the shop (or merchant) scope id
     * @return the stored token pair, or null when nothing is stored yet
     */
    ShopeeTokenPair load(long shopId);

    /**
     * Persists a freshly refreshed token pair.
     *
     * @param accessToken  the new access token
     * @param refreshToken the new refresh token, or null when the previous
     *                     one must be kept
     */
    void save(long shopId, String accessToken, String refreshToken);

    /**
     * Same as {@link #save(long, String, String)} but with the absolute
     * expiry of the new access token, so stores that persist an expiry
     * (e.g. a {@link ShopeeRedisTokenStore} with a custom
     * {@link ShopeeRedisTokenCodec}) can store it.
     *
     * <p>Default implementation delegates to the 3-arg overload, so existing
     * implementations are unaffected.
     *
     * @param expireAtEpochSec the expiry of the new access token in epoch
     *                         seconds, or null when unknown
     */
    default void save(long shopId, String accessToken, String refreshToken, Long expireAtEpochSec) {
        save(shopId, accessToken, refreshToken);
    }
}