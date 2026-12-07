package io.github.liroxlabs.shopee.core.store;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Timestamp;
import java.time.Clock;
import java.time.Instant;

import javax.sql.DataSource;

import io.github.liroxlabs.shopee.core.ShopeeApiException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * {@link TokenRefreshCoordinator} backed by a lock table in any relational
 * database - the same {@link DataSource} as a {@link DatabaseTokenStore}
 * works fine.
 *
 * <p>Expected table (create it once; plain SQL that works on MySQL /
 * PostgreSQL / SQL Server / H2):
 *
 * <pre>
 * CREATE TABLE shopee_token_lock (
 *     shop_id    BIGINT PRIMARY KEY,
 *     holder     VARCHAR(64) NOT NULL,
 *     expires_at TIMESTAMP  NOT NULL
 * );
 * </pre>
 *
 * <p>Acquire = {@code INSERT} (fresh row wins) or, when the row already
 * exists, one atomic {@code UPDATE} that takes over an <em>expired</em>
 * lock; release = {@code DELETE ... AND holder = <me>}. The TTL (default
 * 10s) bounds how long a crashed holder can block the other instances.
 *
 * <p>Pass a per-instance {@code holderId} (host name, Pod name, UUID, ...);
 * it is only compared for release, never logged with secrets.
 */
public final class DatabaseTokenRefreshCoordinator implements TokenRefreshCoordinator {

    private static final Logger log =
            LoggerFactory.getLogger(DatabaseTokenRefreshCoordinator.class);

    public static final String DEFAULT_LOCK_TABLE = "shopee_token_lock";
    public static final long DEFAULT_TTL_MILLIS = 10_000L;

    private final DataSource dataSource;
    private final String lockTable;
    private final String holderId;
    private final long ttlMillis;
    private final Clock clock;

    public DatabaseTokenRefreshCoordinator(DataSource dataSource, String holderId) {
        this(dataSource, DEFAULT_LOCK_TABLE, holderId, Clock.systemUTC(), DEFAULT_TTL_MILLIS);
    }

    public DatabaseTokenRefreshCoordinator(DataSource dataSource, String lockTable,
                                           String holderId) {
        this(dataSource, lockTable, holderId, Clock.systemUTC(), DEFAULT_TTL_MILLIS);
    }

    /** Package-visible constructor with an injectable clock/TTL (tests). */
    DatabaseTokenRefreshCoordinator(DataSource dataSource, String lockTable, String holderId,
                                    Clock clock, long ttlMillis) {
        if (dataSource == null) {
            throw new IllegalArgumentException("dataSource is required");
        }
        if (holderId == null || holderId.trim().isEmpty()) {
            throw new IllegalArgumentException("holderId is required");
        }
        if (lockTable == null || !lockTable.matches("[A-Za-z_][A-Za-z0-9_]*(\\.[A-Za-z_][A-Za-z0-9_]*)?")) {
            throw new IllegalArgumentException("Invalid lock table name: " + lockTable);
        }
        this.dataSource = dataSource;
        this.lockTable = lockTable;
        this.holderId = holderId;
        this.clock = clock;
        this.ttlMillis = ttlMillis;
    }

    @Override
    public boolean tryBeginRefresh(long shopId) {
        long now = clock.millis();
        Timestamp nowTs = Timestamp.from(Instant.ofEpochMilli(now));
        Timestamp expires = Timestamp.from(Instant.ofEpochMilli(now + ttlMillis));
        try (Connection c = dataSource.getConnection()) {
            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO " + lockTable + " (shop_id, holder, expires_at) VALUES (?, ?, ?)")) {
                ps.setLong(1, shopId);
                ps.setString(2, holderId);
                ps.setTimestamp(3, expires);
                ps.executeUpdate();
                return true; // fresh row = lock acquired
            } catch (SQLIntegrityConstraintViolationException e) {
                // row exists: take over only when the current lock has expired
                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE " + lockTable + " SET holder = ?, expires_at = ? "
                                + "WHERE shop_id = ? AND expires_at < ?")) {
                    ps.setString(1, holderId);
                    ps.setTimestamp(2, expires);
                    ps.setLong(3, shopId);
                    ps.setTimestamp(4, nowTs);
                    return ps.executeUpdate() == 1;
                }
            }
        } catch (SQLException e) {
            throw new ShopeeApiException("refresh_lock_error",
                    "Token refresh lock acquire failed for shopId " + shopId + ": " + e.getMessage(),
                    (String) null, e);
        }
    }

    @Override
    public void endRefresh(long shopId) {
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "DELETE FROM " + lockTable + " WHERE shop_id = ? AND holder = ?")) {
            ps.setLong(1, shopId);
            ps.setString(2, holderId);
            ps.executeUpdate();
        } catch (SQLException e) {
            // release is best-effort: the TTL expires the lock either way
            log.warn("Token refresh lock release failed for shopId={} (the lock TTL will expire it)",
                    shopId, e);
        }
    }
}