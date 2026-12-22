package io.github.liroxlabs.shopee.core.shop;

/**
 * Callback invoked after a shop's tokens are updated in place - typically
 * by the client's transparent auto-refresh when Shopee reports
 * {@code common.error_auth}.
 *
 * <p>Shopee <b>rotates</b> the refresh token on every refresh (and access
 * tokens only live ~4 hours), so a static configuration file cannot be the
 * long-term source of truth. Implement this listener to persist the fresh
 * tokens (e.g. into your database) and, at application startup, build the
 * {@link ShopeeShopRegistry} from your store instead of the original file values.
 *
 * <p>Implementation notes:
 * <ul>
 *   <li>invoked on the API-calling thread - keep it fast (async work
 *       off-thread if persistence is slow)</li>
 *   <li>exceptions thrown by the listener are caught and logged; they never
 *       break the API call that triggered the refresh</li>
 * </ul>
 */
public interface ShopeeTokenUpdateListener {

    /**
     * @param shopId       the shop (or merchant) whose tokens were updated
     * @param accessToken  the new access token
     * @param refreshToken the new refresh token, or null when Shopee did not
     *                     return one (the previous refresh token is kept)
     */
    void onTokensUpdated(long shopId, String accessToken, String refreshToken);

    /**
     * Same as {@link #onTokensUpdated(long, String, String)} but with the
     * absolute expiry of the new access token (from the refresh response's
     * {@code expire_in}), so listeners that persist an expiry can store it.
     *
     * <p>Default implementation delegates to the 3-arg overload, so existing
     * implementations (including lambdas) are unaffected.
     *
     * @param expireAtEpochSec the expiry of the new access token in epoch
     *                         seconds, or null when unknown
     */
    default void onTokensUpdated(long shopId, String accessToken, String refreshToken,
                                 Long expireAtEpochSec) {
        onTokensUpdated(shopId, accessToken, refreshToken);
    }
}