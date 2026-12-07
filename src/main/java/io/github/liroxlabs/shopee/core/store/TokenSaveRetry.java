package io.github.liroxlabs.shopee.core.store;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import io.github.liroxlabs.shopee.core.shop.ShopConfig;
import io.github.liroxlabs.shopee.core.shop.ShopRegistry;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Bounded backoff retry for a failed {@link TokenStore#save} that happened
 * right after a <b>successful</b> token refresh.
 *
 * <p>The refresh itself succeeded and the in-memory token is already up to
 * date; only persistence failed. In multi-instance deployments a store that
 * stays stale means the other instances cannot pick up the new tokens, so
 * the save is retried with backoff (1s / 5s / 30s by default) and given up
 * on with a WARN after the last attempt.
 *
 * <p>Anti-regression guard: every retry first compares the captured access
 * token with the registry's current value. If a newer refresh happened in
 * the meantime, the retry is skipped - the newer value is what should be
 * persisted, and saving the older pair over it would be a regression.
 *
 * <p>This class never throws; a broken store only degrades to the original
 * "WARN and move on" behaviour.
 */
public final class TokenSaveRetry {

    private static final Logger log = LoggerFactory.getLogger(TokenSaveRetry.class);

    static final long[] DEFAULT_DELAYS_MS = {1_000L, 5_000L, 30_000L};

    private static final ScheduledExecutorService EXECUTOR = new ScheduledThreadPoolExecutor(1,
            r -> {
                Thread t = new Thread(r, "shopee-token-save-retry");
                t.setDaemon(true);
                return t;
            });

    private TokenSaveRetry() {
    }

    /**
     * Schedules the bounded retry for a failed save. Safe to call from the
     * API-calling thread; returns immediately.
     */
    public static void schedule(TokenStore store, ShopRegistry registry, long shopId,
                                String accessToken, String refreshToken, Long expireAtEpochSec) {
        schedule(store, registry, shopId, accessToken, refreshToken, expireAtEpochSec,
                EXECUTOR, DEFAULT_DELAYS_MS);
    }

    /** Package-visible overload with an injectable executor/delays (tests). */
    static void schedule(TokenStore store, ShopRegistry registry, long shopId,
                         final String accessToken, final String refreshToken,
                         final Long expireAtEpochSec,
                         ScheduledExecutorService executor, final long[] delaysMs) {
        try {
            executor.schedule(
                    () -> attempt(store, registry, shopId, accessToken, refreshToken,
                            expireAtEpochSec, executor, delaysMs, 1),
                    delaysMs[0], TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            log.warn("TokenStore save retry not started for shopId={} (executor shutting down)",
                    shopId);
        }
    }

    private static void attempt(TokenStore store, ShopRegistry registry, long shopId,
                                final String accessToken, final String refreshToken,
                                final Long expireAtEpochSec,
                                ScheduledExecutorService executor, final long[] delaysMs,
                                final int attempt) {
        try {
            if (!registry.hasShop(shopId)) {
                return; // shop vanished since the refresh; nothing to persist
            }
            ShopConfig current = registry.require(shopId);
            if (!Objects.equals(accessToken, current.getAccessToken())) {
                return; // a newer refresh took over; persisting the old pair would regress
            }
            store.save(shopId, accessToken, refreshToken, expireAtEpochSec);
            log.info("TokenStore save recovered for shopId={} on retry {}", shopId, attempt);
        } catch (Exception e) {
            if (attempt < delaysMs.length) {
                try {
                    executor.schedule(
                            () -> attempt(store, registry, shopId, accessToken, refreshToken,
                                    expireAtEpochSec, executor, delaysMs, attempt + 1),
                            delaysMs[attempt], TimeUnit.MILLISECONDS);
                } catch (RejectedExecutionException re) {
                    log.warn("TokenStore save retry chain aborted for shopId={} (executor shutting down)",
                            shopId);
                }
            } else {
                log.warn("TokenStore save gave up after {} retries for shopId={}; in-memory "
                        + "tokens are up to date, but other instances may not see them until "
                        + "the next refresh", attempt, shopId, e);
            }
        }
    }
}