package io.github.liroxlabs.shopee.core.store;

import io.github.liroxlabs.shopee.core.ShopeeApiException;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Token store backed by any relational database through the JDK
 * {@link DataSource} - the SDK ships <b>no</b> JDBC driver or connection
 * pool; pass your application's own DataSource (HikariCP / Druid / ...).
 *
 * <p>Expected table (create it once; any RDBMS with standard SQL works):
 *
 * <pre>
 * CREATE TABLE shopee_shop_token (
 *     shop_id       BIGINT PRIMARY KEY,
 *     access_token  VARCHAR(255) NOT NULL,
 *     refresh_token VARCHAR(255),
 *     updated_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
 * );
 * </pre>
 *
 * <p>Save strategy: {@code UPDATE} by {@code shop_id}; when the row does
 * not exist yet it is {@code INSERT}ed.
 */
public final class ShopeeDatabaseTokenStore implements ShopeeTokenStore {

    private final DataSource dataSource;
    private final String table;

    public ShopeeDatabaseTokenStore(DataSource dataSource, String table) {
        if (dataSource == null) {
            throw new IllegalArgumentException("dataSource is required");
        }
        if (table == null || !table.matches("[A-Za-z_][A-Za-z0-9_]*(\\.[A-Za-z_][A-Za-z0-9_]*)?")) {
            throw new IllegalArgumentException("Invalid table name: " + table);
        }
        this.dataSource = dataSource;
        this.table = table;
    }

    /** The configured table name (for diagnostics). */
    public String table() {
        return table;
    }

    @Override
    public ShopeeTokenPair load(long shopId) {
        String sql = "SELECT access_token, refresh_token FROM " + table + " WHERE shop_id = ?";
        try (Connection c = dataSource.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, shopId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ShopeeTokenPair(rs.getString(1), rs.getString(2));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new ShopeeApiException("token_store_error",
                    "TokenStore load failed for shopId " + shopId + ": " + e.getMessage(),
                    (String) null, e);
        }
    }

    @Override
    public void save(long shopId, String accessToken, String refreshToken) {
        try (Connection c = dataSource.getConnection()) {
            int updated;
            try (PreparedStatement ps = c.prepareStatement(
                    "UPDATE " + table + " SET access_token = ?, refresh_token = ? WHERE shop_id = ?")) {
                ps.setString(1, accessToken);
                ps.setString(2, refreshToken);
                ps.setLong(3, shopId);
                updated = ps.executeUpdate();
            }
            if (updated == 0) {
                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO " + table + " (shop_id, access_token, refresh_token) VALUES (?, ?, ?)")) {
                    ps.setLong(1, shopId);
                    ps.setString(2, accessToken);
                    ps.setString(3, refreshToken);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new ShopeeApiException("token_store_error",
                    "TokenStore save failed for shopId " + shopId + ": " + e.getMessage(),
                    (String) null, e);
        }
    }
}