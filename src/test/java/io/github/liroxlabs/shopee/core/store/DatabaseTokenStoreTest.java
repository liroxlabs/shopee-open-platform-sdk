package io.github.liroxlabs.shopee.core.store;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.h2.jdbcx.JdbcDataSource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DatabaseTokenStoreTest {

    private JdbcDataSource ds;
    private Connection conn;

    @BeforeEach
    void setUp() throws Exception {
        ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:mem:shopee_" + System.nanoTime() + ";DB_CLOSE_DELAY=-1");
        conn = ds.getConnection();
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE shopee_shop_token ("
                    + "shop_id BIGINT PRIMARY KEY, access_token VARCHAR(255) NOT NULL, "
                    + "refresh_token VARCHAR(255), updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
        }
    }

    @AfterEach
    void tearDown() throws Exception {
        if (conn != null) {
            conn.close();
        }
    }

    @Test
    void loadReturnsNullWhenEmpty() {
        DatabaseTokenStore store = new DatabaseTokenStore(ds, "shopee_shop_token");
        assertNull(store.load(42L));
    }

    @Test
    void saveThenLoad() {
        DatabaseTokenStore store = new DatabaseTokenStore(ds, "shopee_shop_token");
        store.save(42L, "at-1", "rt-1");
        TokenPair p = store.load(42L);
        assertNotNull(p);
        assertEquals("at-1", p.getAccessToken());
        assertEquals("rt-1", p.getRefreshToken());
    }

    @Test
    void saveUpdatesExistingRowWithoutDuplicates() throws Exception {
        DatabaseTokenStore store = new DatabaseTokenStore(ds, "shopee_shop_token");
        store.save(7L, "at-old", "rt-old");
        store.save(7L, "at-new", "rt-new");

        TokenPair p = store.load(7L);
        assertEquals("at-new", p.getAccessToken());
        assertEquals("rt-new", p.getRefreshToken());

        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT COUNT(*) FROM shopee_shop_token WHERE shop_id = 7")) {
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                assertEquals(1, rs.getInt(1));
            }
        }
    }

    @Test
    void rejectsInvalidTableNameOrNullDataSource() {
        assertThrows(IllegalArgumentException.class,
                () -> new DatabaseTokenStore(ds, "bad; DROP TABLE x"));
        assertThrows(IllegalArgumentException.class, () -> new DatabaseTokenStore(null, "t"));
    }
}