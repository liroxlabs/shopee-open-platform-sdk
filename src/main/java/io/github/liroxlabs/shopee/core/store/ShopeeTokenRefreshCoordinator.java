package io.github.liroxlabs.shopee.core.store;

/**
 * Optional multi-instance mutual exclusion for token refresh.
 *
 * <p>When several application instances share one token store, they may all
 * notice an expired access_token at the same time and race to refresh. This
 * coordinator makes sure at most one instance actually calls the refresh
 * endpoint per refresh episode: the winner refreshes and persists the new
 * pair; the losers wait for the store to change and only re-acquire the lock
 * (or refresh without it) if the store does not update in time.
 *
 * <p>Single-instance deployments leave the coordinator unset (null = no-op).
 * Built-ins: {@link DatabaseShopeeTokenRefreshCoordinator} (lock table, any RDBMS)
 * and {@link RedisShopeeTokenRefreshCoordinator} (SET NX + TTL).
 *
 * <p>Implementations must be thread-safe and must tolerate failure: the SDK
 * catches exceptions from these methods and degrades to an unlocked refresh.
 *
 * @see io.github.liroxlabs.shopee.core.ShopeeClientBuilder#refreshCoordinator(ShopeeTokenRefreshCoordinator)
 */
public interface ShopeeTokenRefreshCoordinator {

    /**
     * Tries to acquire the refresh lock for a shop.
     *
     * @param shopId the shop (or merchant) scope id
     * @return true when this instance may call the refresh endpoint
     */
    boolean tryBeginRefresh(long shopId);

    /**
     * Releases the lock. Idempotent and called even when the refresh failed
     * (the SDK runs it in a {@code finally} block). Implementations should
     * not throw for an already-released / expired lock.
     *
     * @param shopId the shop (or merchant) scope id
     */
    void endRefresh(long shopId);
}