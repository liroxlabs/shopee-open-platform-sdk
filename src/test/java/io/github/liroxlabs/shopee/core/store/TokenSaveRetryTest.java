package io.github.liroxlabs.shopee.core.store;

import io.github.liroxlabs.shopee.core.shop.ShopeeShopConfig;
import io.github.liroxlabs.shopee.core.shop.ShopeeShopRegistry;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Backoff retry for a failed token-save after a successful refresh:
 * recovery, skip-on-newer-refresh (anti-regression), and give-up.
 */
class TokenSaveRetryTest {

    private static final long SHOP_ID = 777L;

    private static final class CountingStoreShopee implements ShopeeTokenStore {
        final List<String> savedAccessTokens = new ArrayList<String>();
        volatile int saveCount;
        volatile int failFirstN = 0;
        volatile boolean alwaysFail = false;

        @Override
        public ShopeeTokenPair load(long shopId) {
            return null;
        }

        @Override
        public void save(long shopId, String accessToken, String refreshToken) {
            save(shopId, accessToken, refreshToken, null);
        }

        @Override
        public synchronized void save(long shopId, String accessToken, String refreshToken,
                                      Long expireAtEpochSec) {
            saveCount++;
            if (alwaysFail || saveCount <= failFirstN) {
                throw new IllegalStateException("simulated store outage");
            }
            savedAccessTokens.add(accessToken);
        }
    }

    private ScheduledExecutorService executor;
    private CountingStoreShopee store;
    private ShopeeShopRegistry registry;

    @BeforeEach
    void setUp() {
        executor = new ScheduledThreadPoolExecutor(1, r -> {
            Thread t = new Thread(r, "token-save-retry-test");
            t.setDaemon(true);
            return t;
        });
        store = new CountingStoreShopee();
        registry = ShopeeShopRegistry.builder()
                .partnerId(1L)
                .apiPartnerKey("k")
                .shop(ShopeeShopConfig.of("s", "http://h", SHOP_ID, "at-1", "rt-1"))
                .build();
    }

    @AfterEach
    void tearDown() {
        executor.shutdownNow();
    }

    private void awaitTrue(BooleanSupplier condition, String message) throws InterruptedException {
        long deadline = System.currentTimeMillis() + 2_000L;
        while (System.currentTimeMillis() < deadline) {
            if (condition.getAsBoolean()) {
                return;
            }
            Thread.sleep(10L);
        }
        assertTrue(condition.getAsBoolean(), message + " (timeout 2s)");
    }

    @Test
    void recoversAfterTransientFailure() throws Exception {
        // the initial save (done by the caller, not here) already failed; make
        // retry #1 fail too so the chain actually exercises the backoff
        store.failFirstN = 1;

        TokenSaveRetry.schedule(store, registry, SHOP_ID, "at-1", "rt-1", 1_234L,
                executor, new long[] {10L, 20L, 40L});

        awaitTrue(() -> store.saveCount >= 2, "expected the retry to eventually save");
        assertEquals(2, store.saveCount); // retry 1 (fail), retry 2 (success)
        assertEquals("at-1", store.savedAccessTokens.get(0));
    }

    @Test
    void skipsStaleRetryWhenNewerRefreshTookOver() throws Exception {
        // a newer refresh already updated the registry after our save failed:
        // persisting the captured (older) pair would be a regression
        registry.updateTokens(SHOP_ID, "at-2", "rt-2");

        TokenSaveRetry.schedule(store, registry, SHOP_ID, "at-1", "rt-1", null,
                executor, new long[] {10L, 20L, 40L});

        Thread.sleep(150L); // let all three retries fire
        assertEquals(0, store.saveCount, "stale retry must not save over the newer tokens");
    }

    @Test
    void givesUpAfterAllRetries() throws Exception {
        store.alwaysFail = true;

        TokenSaveRetry.schedule(store, registry, SHOP_ID, "at-1", "rt-1", null,
                executor, new long[] {10L, 20L, 40L});

        awaitTrue(() -> store.saveCount >= 3, "expected all three retries to run");
        Thread.sleep(80L); // give a hypothetical 4th attempt a chance (there must not be one)
        assertEquals(3, store.saveCount, "exactly one attempt per configured delay");
        assertTrue(store.savedAccessTokens.isEmpty());
    }
}