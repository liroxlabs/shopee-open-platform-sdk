package io.github.liroxlabs.shopee.core.store;

import org.h2.jdbcx.JdbcDataSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Lock-table based refresh mutual exclusion (any RDBMS; H2 here).
 */
class DatabaseShopeeTokenRefreshCoordinatorTest {

    private static final long SHOP_ID = 42L;

    private static final class ManualClock extends Clock {
        private long millis;

        ManualClock(long millis) {
            this.millis = millis;
        }

        void advance(long ms) {
            millis += ms;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }

        @Override
        public ZoneId getZone() {
            return ZoneId.of("UTC");
        }

        @Override
        public Instant instant() {
            return Instant.ofEpochMilli(millis);
        }

        @Override
        public long millis() {
            return millis;
        }
    }

    private JdbcDataSource ds;
    private ManualClock clock;

    @BeforeEach
    void setUp() throws Exception {
        ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:mem:shopee_lock_" + System.nanoTime() + ";DB_CLOSE_DELAY=-1");
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE shopee_token_lock (shop_id BIGINT PRIMARY KEY, "
                    + "holder VARCHAR(64) NOT NULL, expires_at TIMESTAMP NOT NULL)");
        }
        clock = new ManualClock(1_000_000L);
    }

    private DatabaseShopeeTokenRefreshCoordinator coord(String holder) {
        return new DatabaseShopeeTokenRefreshCoordinator(ds, "shopee_token_lock", holder, clock, 100L);
    }

    private String currentHolder() throws Exception {
        try (Connection c = ds.getConnection(); Statement st = c.createStatement()) {
            try (ResultSet rs = st.executeQuery(
                    "SELECT holder FROM shopee_token_lock WHERE shop_id = " + SHOP_ID)) {
                return rs.next() ? rs.getString(1) : null;
            }
        }
    }

    @Test
    void firstAcquireWins() {
        assertTrue(coord("a").tryBeginRefresh(SHOP_ID));
    }

    @Test
    void secondHolderBlockedWhileHeld() throws Exception {
        assertTrue(coord("a").tryBeginRefresh(SHOP_ID));
        assertFalse(coord("b").tryBeginRefresh(SHOP_ID));
        assertEquals("a", currentHolder());
    }

    @Test
    void releaseAllowsOtherInstance() throws Exception {
        DatabaseShopeeTokenRefreshCoordinator a = coord("a");
        assertTrue(a.tryBeginRefresh(SHOP_ID));
        a.endRefresh(SHOP_ID);
        assertTrue(coord("b").tryBeginRefresh(SHOP_ID));
        assertEquals("b", currentHolder());
    }

    @Test
    void expiredLockIsTakenOver() throws Exception {
        assertTrue(coord("a").tryBeginRefresh(SHOP_ID));
        assertFalse(coord("b").tryBeginRefresh(SHOP_ID));

        clock.advance(150L); // past the 100ms TTL (crashed holder)

        assertTrue(coord("b").tryBeginRefresh(SHOP_ID));
        assertEquals("b", currentHolder());
    }

    @Test
    void releaseByWrongHolderIsNoop() throws Exception {
        DatabaseShopeeTokenRefreshCoordinator a = coord("a");
        DatabaseShopeeTokenRefreshCoordinator b = coord("b");
        assertTrue(a.tryBeginRefresh(SHOP_ID));

        b.endRefresh(SHOP_ID); // b does not hold the lock: must not delete it
        assertEquals("a", currentHolder());

        a.endRefresh(SHOP_ID);
        assertEquals(null, currentHolder());
    }

    @Test
    void endRefreshIsIdempotent() {
        DatabaseShopeeTokenRefreshCoordinator a = coord("a");
        a.tryBeginRefresh(SHOP_ID);
        a.endRefresh(SHOP_ID);
        a.endRefresh(SHOP_ID); // no exception, no row
    }

    @Test
    void invalidLockTableRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DatabaseShopeeTokenRefreshCoordinator(ds, "bad;table", "a"));
        assertThrows(IllegalArgumentException.class,
                () -> new DatabaseShopeeTokenRefreshCoordinator(ds, "shopee_token_lock", " "));
    }
}