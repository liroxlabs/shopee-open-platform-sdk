package io.github.liroxlabs.shopee.core;

import io.github.liroxlabs.shopee.core.constants.HostConstants;
import io.github.liroxlabs.shopee.core.http.HttpExecutor;
import io.github.liroxlabs.shopee.core.json.JsonMapper;
import io.github.liroxlabs.shopee.core.shop.*;
import io.github.liroxlabs.shopee.core.sign.ShopeeSigner;
import io.github.liroxlabs.shopee.core.store.*;
import lombok.extern.slf4j.Slf4j;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Proxy;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.function.LongSupplier;

/**
 * Fluent builder for {@link ShopeeClient}.
 *
 * <p>Four ways to configure (when this SDK is used as a jar, the
 * configuration belongs to the <b>consuming application</b>):
 * <ul>
 *   <li><b>configuration file (recommended)</b>: {@link #fromProperties(Properties)},
 *       {@link #fromPropertiesFile(String)} or {@link #fromClasspathProperties(String)}
 *       for {@code .properties}; {@link #fromYaml(String)},
 *       {@link #fromYamlFile(String)} or {@link #fromClasspathYaml(String)} for
 *       {@code .yml}/{@code .yaml} (same {@code shopee} prefix keys in YAML
 *       syntax, requires the optional {@code org.yaml:snakeyaml} dependency -
 *       Spring Boot includes it).</li>
 *   <li>single-shop / explicit tokens: set {@code partnerId} + {@code apiPartnerKey}
 *       (+ optional host) and pass the access token per call</li>
 *   <li>multi-shop hard-coded, value by value: call {@link #addShop} for each
 *       shop, with {@code partnerId} / {@code apiPartnerKey} / {@code host} set
 *       the same way as in the properties file - everything that
 *       {@code shopee.*} / {@code shopee.shops[N].*} accepts is available as
 *       a fluent setter. Each fluent setter also exists in JavaBean form
 *       ({@code setXxx}, e.g. {@code setPartnerId}) so the builder can be
 *       bound directly by DI containers such as Spring's
 *       {@code @ConfigurationProperties}</li>
 *   <li>multi-shop via a prebuilt registry: set {@link #registry(ShopeeShopRegistry)}
 *       - partner credentials are taken from the registry (any explicitly set
 *       credentials must match)</li>
 * </ul>
 */
@Slf4j
public final class ShopeeClientBuilder {

    private long partnerId;
    private String apiPartnerKey;
    private ApiPartnerKeyProvider apiPartnerKeyProvider;
    private String host = HostConstants.INTERNATIONAL;
    private int connectTimeoutMs = 15000;
    private int readTimeoutMs = 30000;
    private Proxy proxy;
    private boolean ignoreSslCheck = false;
    private boolean autoRefreshTokens = true;
    private ShopeeShopRegistry registry;
    private final List<ShopeeShopConfig> shops = new ArrayList<ShopeeShopConfig>();
    private ShopeeTokenUpdateListener shopeeTokenUpdateListener;
    private DataSource dataSource;
    private ShopeeTokenStore shopeeTokenStore;
    private ShopeeTokenStoreSpec tokenStoreSpec;
    private ShopeeTokenRefreshCoordinator refreshCoordinator;
    private LongSupplier clock = new LongSupplier() {
        @Override
        public long getAsLong() {
            return System.currentTimeMillis() / 1000L;
        }
    };

    // ------------------------------------------------------------------
    // properties entry points (the jar-friendly way)
    // ------------------------------------------------------------------

    /**
     * Configures this builder from the consuming application's properties
     * using the default prefix {@code shopee}. With shop entries a
     * {@link ShopeeShopRegistry} is attached; without them a credential-only
     * client is produced (pass the access token per call).
     */
    public static ShopeeClientBuilder fromProperties(Properties props) {
        return fromProperties(props, ShopeeProperties.DEFAULT_PREFIX);
    }

    public static ShopeeClientBuilder fromProperties(Properties props, String prefix) {
        ShopeeProperties sp = ShopeeProperties.parse(props, prefix);
        ShopeeClientBuilder b = new ShopeeClientBuilder()
                .partnerId(sp.partnerId())
                .apiPartnerKey(sp.apiPartnerKey())
                .autoRefreshTokens(sp.autoRefreshTokens());
        if (sp.host() != null && !sp.host().isEmpty()) {
            b.host(sp.host());
        }
        if (sp.connectTimeoutMs() != null) {
            b.connectTimeoutMs(sp.connectTimeoutMs());
        }
        if (sp.readTimeoutMs() != null) {
            b.readTimeoutMs(sp.readTimeoutMs());
        }
        if (!sp.shops().isEmpty()) {
            b.registry(sp.buildRegistry());
        }
        if (sp.tokenStore() != null) {
            b.tokenStoreSpec(sp.tokenStore());
        }
        return b;
    }

    /**
     * Loads a {@code .properties} file from a filesystem path (UTF-8) and
     * configures this builder from it.
     */
    public static ShopeeClientBuilder fromPropertiesFile(String path) {
        return fromPropertiesFile(path, ShopeeProperties.DEFAULT_PREFIX);
    }

    public static ShopeeClientBuilder fromPropertiesFile(String path, String prefix) {
        return fromProperties(loadPropertiesFile(path), prefix);
    }

    /**
     * Loads a {@code .properties} resource from the consuming application's
     * classpath (e.g. {@code application.properties}) and configures this
     * builder from it.
     */
    public static ShopeeClientBuilder fromClasspathProperties(String resource) {
        return fromClasspathProperties(resource, ShopeeProperties.DEFAULT_PREFIX);
    }

    public static ShopeeClientBuilder fromClasspathProperties(String resource, String prefix) {
        String normalized = resource.startsWith("/") ? resource.substring(1) : resource;
        ClassLoader tcl = Thread.currentThread().getContextClassLoader();
        InputStream in = tcl != null ? tcl.getResourceAsStream(normalized) : null;
        if (in == null) {
            in = ShopeeClientBuilder.class.getClassLoader().getResourceAsStream(normalized);
        }
        if (in == null) {
            throw new ShopeeApiException("config_not_found",
                    "Cannot find classpath resource: " + resource
                            + " (place your .properties file on the classpath of your application)",
                    (String) null);
        }
        try {
            Properties props = new Properties();
            props.load(new InputStreamReader(in, StandardCharsets.UTF_8));
            return fromProperties(props, prefix);
        } catch (IOException e) {
            throw new ShopeeApiException("config_read_error",
                    "Cannot read classpath resource " + resource + ": " + e.getMessage(), e);
        } finally {
            try {
                in.close();
            } catch (IOException ignored) {
                // nothing to do
            }
        }
    }

    private static Properties loadPropertiesFile(String path) {
        try (InputStream in = Files.newInputStream(Paths.get(path))) {
            Properties props = new Properties();
            props.load(new InputStreamReader(in, StandardCharsets.UTF_8));
            return props;
        } catch (IOException e) {
            throw new ShopeeApiException("config_read_error",
                    "Cannot read properties file " + path + ": " + e.getMessage(), e);
        }
    }

    // ------------------------------------------------------------------
    // YAML entry points (same shopee.* keys in YAML syntax; optional snakeyaml)
    // ------------------------------------------------------------------

    /**
     * Configures this builder from a Shopee configuration document in YAML
     * syntax - the same {@code shopee.*} keys as the properties entries,
     * nested in YAML (lists become {@code shops[0].*} etc. automatically).
     * Requires the optional {@code org.yaml:snakeyaml} dependency
     * (Spring Boot already includes it).
     */
    public static ShopeeClientBuilder fromYaml(String yaml) {
        return fromProperties(YamlConfig.load(yaml));
    }

    public static ShopeeClientBuilder fromYaml(String yaml, String prefix) {
        return fromProperties(YamlConfig.load(yaml), prefix);
    }

    /**
     * Loads a Shopee YAML configuration file from a filesystem path (UTF-8),
     * e.g. {@code application.yml} next to your application.
     */
    public static ShopeeClientBuilder fromYamlFile(String path) {
        return fromYamlFile(path, ShopeeProperties.DEFAULT_PREFIX);
    }

    public static ShopeeClientBuilder fromYamlFile(String path, String prefix) {
        String text;
        try {
            text = new String(Files.readAllBytes(Paths.get(path)), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ShopeeApiException("config_read_error",
                    "Cannot read YAML file " + path + ": " + e.getMessage(), e);
        }
        return fromYaml(text, prefix);
    }

    /**
     * Loads a Shopee YAML configuration resource from the consuming
     * application's classpath (e.g. {@code application.yml}).
     */
    public static ShopeeClientBuilder fromClasspathYaml(String resource) {
        return fromClasspathYaml(resource, ShopeeProperties.DEFAULT_PREFIX);
    }

    public static ShopeeClientBuilder fromClasspathYaml(String resource, String prefix) {
        String normalized = resource.startsWith("/") ? resource.substring(1) : resource;
        ClassLoader tcl = Thread.currentThread().getContextClassLoader();
        InputStream in = tcl != null ? tcl.getResourceAsStream(normalized) : null;
        if (in == null) {
            in = ShopeeClientBuilder.class.getClassLoader().getResourceAsStream(normalized);
        }
        if (in == null) {
            throw new ShopeeApiException("config_not_found",
                    "Cannot find classpath resource: " + resource
                            + " (place your .yml/.yaml file on the classpath of your application)",
                    (String) null);
        }
        try (InputStreamReader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
            StringBuilder sb = new StringBuilder();
            char[] buf = new char[4096];
            int n;
            while ((n = reader.read(buf)) != -1) {
                sb.append(buf, 0, n);
            }
            return fromYaml(sb.toString(), prefix);
        } catch (IOException e) {
            throw new ShopeeApiException("config_read_error",
                    "Cannot read classpath resource " + resource + ": " + e.getMessage(), e);
        }
    }

    // ------------------------------------------------------------------
    // fluent setters
    // ------------------------------------------------------------------

    public ShopeeClientBuilder partnerId(long partnerId) {
        this.partnerId = partnerId;
        return this;
    }

    /** JavaBean-style alias of {@link #partnerId(long)}. */
    public ShopeeClientBuilder setPartnerId(long partnerId) {
        return partnerId(partnerId);
    }

    public ShopeeClientBuilder apiPartnerKey(String apiPartnerKey) {
        this.apiPartnerKey = apiPartnerKey;
        return this;
    }

    /** JavaBean-style alias of {@link #apiPartnerKey(String)}. */
    public ShopeeClientBuilder setApiPartnerKey(String apiPartnerKey) {
        return apiPartnerKey(apiPartnerKey);
    }

    /**
     * Rotation source for the API partner key. The SDK consults it only on
     * partner-key errors (one failed call per instance, then a retry) and on
     * explicit {@link ShopeeClient#reloadApiPartnerKey()} - never per request.
     * With a registry or {@code addShop(...)} the static key stays the
     * initial one; without both, the initial key is pulled from this provider
     * at build time. See {@link ApiPartnerKeyProvider}.
     */
    public ShopeeClientBuilder apiPartnerKeyProvider(ApiPartnerKeyProvider apiPartnerKeyProvider) {
        this.apiPartnerKeyProvider = apiPartnerKeyProvider;
        return this;
    }

    /** JavaBean-style alias of {@link #apiPartnerKeyProvider(ApiPartnerKeyProvider)}. */
    public ShopeeClientBuilder setApiPartnerKeyProvider(ApiPartnerKeyProvider apiPartnerKeyProvider) {
        return apiPartnerKeyProvider(apiPartnerKeyProvider);
    }

    /** Gateway host; defaults to the international site. */
    public ShopeeClientBuilder host(String host) {
        this.host = host;
        return this;
    }

    /** JavaBean-style alias of {@link #host(String)}. */
    public ShopeeClientBuilder setHost(String host) {
        return host(host);
    }

    public ShopeeClientBuilder connectTimeoutMs(int connectTimeoutMs) {
        this.connectTimeoutMs = connectTimeoutMs;
        return this;
    }

    /** JavaBean-style alias of {@link #connectTimeoutMs(int)}. */
    public ShopeeClientBuilder setConnectTimeoutMs(int connectTimeoutMs) {
        return connectTimeoutMs(connectTimeoutMs);
    }

    public ShopeeClientBuilder readTimeoutMs(int readTimeoutMs) {
        this.readTimeoutMs = readTimeoutMs;
        return this;
    }

    /** JavaBean-style alias of {@link #readTimeoutMs(int)}. */
    public ShopeeClientBuilder setReadTimeoutMs(int readTimeoutMs) {
        return readTimeoutMs(readTimeoutMs);
    }

    public ShopeeClientBuilder proxy(Proxy proxy) {
        this.proxy = proxy;
        return this;
    }

    /** JavaBean-style alias of {@link #proxy(Proxy)}. */
    public ShopeeClientBuilder setProxy(Proxy proxy) {
        return proxy(proxy);
    }

    /** Disables SSL certificate verification - security-sensitive, off by default. */
    public ShopeeClientBuilder ignoreSslCheck(boolean ignoreSslCheck) {
        this.ignoreSslCheck = ignoreSslCheck;
        return this;
    }

    /** JavaBean-style alias of {@link #ignoreSslCheck(boolean)}. */
    public ShopeeClientBuilder setIgnoreSslCheck(boolean ignoreSslCheck) {
        return ignoreSslCheck(ignoreSslCheck);
    }

    /**
     * Enables transparent access-token refresh on {@code common.error_auth}:
     * the client calls {@code /auth/access_token/get} and writes the new pair
     * back to the {@link ShopeeTokenStore}. Does NOT gate the store-reload self-heal:
     * on auth errors the client still re-loads a newer pair from the store and
     * retries once, even when auto-refresh is disabled.
     */
    public ShopeeClientBuilder autoRefreshTokens(boolean autoRefreshTokens) {
        this.autoRefreshTokens = autoRefreshTokens;
        return this;
    }

    /** JavaBean-style alias of {@link #autoRefreshTokens(boolean)}. */
    public ShopeeClientBuilder setAutoRefreshTokens(boolean autoRefreshTokens) {
        return autoRefreshTokens(autoRefreshTokens);
    }

    /** Multi-shop configuration; partner credentials come from the registry. */
    public ShopeeClientBuilder registry(ShopeeShopRegistry registry) {
        this.registry = registry;
        return this;
    }

    /** JavaBean-style alias of {@link #registry(ShopeeShopRegistry)}. */
    public ShopeeClientBuilder setRegistry(ShopeeShopRegistry registry) {
        return registry(registry);
    }

    // ------------------------------------------------------------------
    // manual multi-shop (same values as shopee.shops[N].*, set in code)
    // ------------------------------------------------------------------

    /**
     * Adds one manually configured shop (equivalent of a
     * {@code shopee.shops[N].*} block). Use together with
     * {@link #partnerId} / {@link #apiPartnerKey} / {@link #host}; do not mix
     * with {@link #registry(ShopeeShopRegistry)}.
     */
    public ShopeeClientBuilder addShop(ShopeeShopConfig shop) {
        if (shop == null) {
            throw new IllegalArgumentException("shop is required");
        }
        shops.add(shop);
        return this;
    }

    /**
     * Manual shop with an explicit site enum.
     *
     * @param name         alias for lookups, e.g. {@code "sg-main-shop"}
     * @param shopId       shopId (or merchantId)
     * @param site         gateway site for this shop
     * @param accessToken  initial access token, or null for the first run
     * @param refreshToken initial refresh token, or null
     */
    public ShopeeClientBuilder addShop(String name, long shopId, ShopeeSiteEnum site,
                                       String accessToken, String refreshToken) {
        if (site == null) {
            throw new IllegalArgumentException("site is required");
        }
        return addShop(ShopeeShopConfig.of(name, site, shopId, accessToken, refreshToken));
    }

    /**
     * Manual shop where the site is given as a configuration-style string:
     * a site name ({@code international / china / americas / sandbox /
     * sandbox-china}, case/delimiter-insensitive) or a full
     * {@code http(s)://...} URL. Null/empty uses the client default host
     * ({@link #host}) as of the call.
     */
    public ShopeeClientBuilder addShop(String name, long shopId, String siteOrHost,
                                       String accessToken, String refreshToken) {
        String host = ShopeeSiteEnum.resolveHost(siteOrHost);
        if (host == null) {
            host = this.host;
        }
        return addShop(ShopeeShopConfig.of(name, host, shopId, accessToken, refreshToken));
    }

    /**
     * Callback fired whenever a shop's tokens are updated in the registry
     * (e.g. after an automatic refresh) - use it to persist the fresh tokens
     * into your own store. Requires {@link #registry(ShopeeShopRegistry)}.
     */
    public ShopeeClientBuilder tokenUpdateListener(ShopeeTokenUpdateListener shopeeTokenUpdateListener) {
        this.shopeeTokenUpdateListener = shopeeTokenUpdateListener;
        return this;
    }

    /** JavaBean-style alias of {@link #tokenUpdateListener(ShopeeTokenUpdateListener)}. */
    public ShopeeClientBuilder setTokenUpdateListener(ShopeeTokenUpdateListener shopeeTokenUpdateListener) {
        return tokenUpdateListener(shopeeTokenUpdateListener);
    }

    /**
     * JDBC DataSource for {@code shopee.token-store.type=database} - pass
     * your application's own DataSource (HikariCP / Druid / ...); the SDK
     * ships no driver or pool.
     */
    public ShopeeClientBuilder dataSource(DataSource dataSource) {
        this.dataSource = dataSource;
        return this;
    }

    /** JavaBean-style alias of {@link #dataSource(DataSource)}. */
    public ShopeeClientBuilder setDataSource(DataSource dataSource) {
        return dataSource(dataSource);
    }

    /**
     * Explicit custom {@link ShopeeTokenStore} - wins over the
     * {@code shopee.token-store.type} configuration. Use it for stores the
     * SDK does not ship (e.g. your own cache, Nacos, ...).
     */
    public ShopeeClientBuilder tokenStore(ShopeeTokenStore shopeeTokenStore) {
        this.shopeeTokenStore = shopeeTokenStore;
        return this;
    }

    /** JavaBean-style alias of {@link #tokenStore(ShopeeTokenStore)}. */
    public ShopeeClientBuilder setTokenStore(ShopeeTokenStore shopeeTokenStore) {
        return tokenStore(shopeeTokenStore);
    }

    /**
     * Parsed {@code shopee.token-store.*} configuration. Normally set by
     * {@link #fromProperties}; only needed when reusing a builder manually.
     */
    public ShopeeClientBuilder tokenStoreSpec(ShopeeTokenStoreSpec tokenStoreSpec) {
        this.tokenStoreSpec = tokenStoreSpec;
        return this;
    }

    /** JavaBean-style alias of {@link #tokenStoreSpec(ShopeeTokenStoreSpec)}. */
    public ShopeeClientBuilder setTokenStoreSpec(ShopeeTokenStoreSpec tokenStoreSpec) {
        return tokenStoreSpec(tokenStoreSpec);
    }

    /**
     * Optional multi-instance refresh lock (see
     * {@link ShopeeTokenRefreshCoordinator}). When several instances share one
     * token store, this makes sure at most one of them calls the refresh
     * endpoint per refresh episode; the others wait for the store to
     * change. Leave unset for single-instance deployments (no-op).
     */
    public ShopeeClientBuilder refreshCoordinator(ShopeeTokenRefreshCoordinator refreshCoordinator) {
        this.refreshCoordinator = refreshCoordinator;
        return this;
    }

    /** JavaBean-style alias of {@link #refreshCoordinator(ShopeeTokenRefreshCoordinator)}. */
    public ShopeeClientBuilder setRefreshCoordinator(ShopeeTokenRefreshCoordinator refreshCoordinator) {
        return refreshCoordinator(refreshCoordinator);
    }

    /** Injectable clock (unix seconds) - mainly for testing. */
    public ShopeeClientBuilder clock(LongSupplier clock) {
        this.clock = clock;
        return this;
    }

    /** JavaBean-style alias of {@link #clock(LongSupplier)}. */
    public ShopeeClientBuilder setClock(LongSupplier clock) {
        return clock(clock);
    }

    public ShopeeClient build() {
        if (registry != null && !shops.isEmpty()) {
            throw new IllegalArgumentException(
                    "Cannot mix registry(...) with addShop(...): pick one way to configure shops");
        }
        if (registry == null && !shops.isEmpty()) {
            if (partnerId <= 0) {
                throw new IllegalArgumentException("partnerId is required when using addShop(...)");
            }
            if (apiPartnerKey == null || apiPartnerKey.isEmpty()) {
                throw new IllegalArgumentException("apiPartnerKey is required when using addShop(...)");
            }
            ShopeeShopRegistry.Builder rb = ShopeeShopRegistry.builder()
                    .partnerId(partnerId)
                    .apiPartnerKey(apiPartnerKey)
                    .autoRefreshTokens(autoRefreshTokens);
            for (ShopeeShopConfig c : shops) {
                rb.shop(c);
            }
            registry = rb.build();
        }
        if (registry != null) {
            if (partnerId == 0 && apiPartnerKey == null) {
                partnerId = registry.partnerId();
                apiPartnerKey = registry.apiPartnerKey();
            } else if (partnerId != registry.partnerId()
                    || !safeEquals(apiPartnerKey, registry.apiPartnerKey())) {
                throw new IllegalArgumentException(
                        "Builder credentials do not match the ShopRegistry credentials");
            }
        }
        ShopeeTokenStore store = shopeeTokenStore;
        if (store == null && tokenStoreSpec != null) {
            store = createStoreFromSpec(tokenStoreSpec);
        }
        if (store != null && registry == null) {
            throw new ShopeeApiException("config_parse_error",
                    "A token store is configured but no shops are present "
                            + "(add at least one shop via shopee.shops[0].* or addShop(...))");
        }
        if (store != null) {
            loadTokensIntoRegistry(store, registry);
            final ShopeeTokenStore persistStore = store;
            final ShopeeTokenUpdateListener userListener = shopeeTokenUpdateListener;
            registry.setTokenUpdateListener(new ShopeeTokenUpdateListener() {
                @Override
                public void onTokensUpdated(long shopId, String accessToken, String refreshToken) {
                    onTokensUpdated(shopId, accessToken, refreshToken, null);
                }

                @Override
                public void onTokensUpdated(long shopId, String accessToken, String refreshToken,
                                            Long expireAtEpochSec) {
                    try {
                        persistStore.save(shopId, accessToken, refreshToken, expireAtEpochSec);
                    } catch (Exception e) {
                        log.warn("TokenStore save failed for shopId={}; in-memory tokens are up "
                                + "to date, retrying with backoff", shopId, e);
                        TokenSaveRetry.schedule(persistStore, registry, shopId, accessToken,
                                refreshToken, expireAtEpochSec);
                    }
                    if (userListener != null) {
                        userListener.onTokensUpdated(shopId, accessToken, refreshToken, expireAtEpochSec);
                    }
                }
            });
        } else if (shopeeTokenUpdateListener != null) {
            registry.setTokenUpdateListener(shopeeTokenUpdateListener);
        }
        if (partnerId <= 0) {
            throw new IllegalArgumentException("partnerId is required (or provide a ShopRegistry)");
        }
        if (registry == null && (apiPartnerKey == null || apiPartnerKey.isEmpty())
                && apiPartnerKeyProvider != null) {
            // provider-only setup: no static key and no registry - pull the
            // initial key from the provider (it then also drives rotation)
            String fromProvider = apiPartnerKeyProvider.currentApiPartnerKey();
            if (fromProvider != null && !fromProvider.isEmpty()) {
                apiPartnerKey = fromProvider;
            }
        }
        if (apiPartnerKey == null || apiPartnerKey.isEmpty()) {
            throw new IllegalArgumentException(
                    "apiPartnerKey is required (or provide a ShopRegistry / apiPartnerKeyProvider)");
        }
        if (host == null || host.isEmpty()) {
            throw new IllegalArgumentException("host is required");
        }

        HttpExecutor http = new HttpExecutor();
        http.setConnectTimeoutMs(connectTimeoutMs);
        http.setReadTimeoutMs(readTimeoutMs);
        http.setProxy(proxy);
        http.setIgnoreSslCheck(ignoreSslCheck);

        boolean autoRefresh = autoRefreshTokens
                && (registry == null || registry.isAutoRefreshTokens());
        return new ShopeeClient(partnerId, host, new ShopeeSigner(apiPartnerKey), http,
                new JsonMapper(), registry, store, refreshCoordinator, autoRefresh, clock,
                apiPartnerKeyProvider);
    }

    private ShopeeTokenStore createStoreFromSpec(ShopeeTokenStoreSpec spec) {
        String type = spec.getType() == null ? "" : spec.getType().trim();
        if (type.isEmpty()) {
            // no store configured: tokens come from the configuration only and
            // refreshed tokens live in memory until the next restart
            return null;
        }
        if (ShopeeTokenStoreSpec.TYPE_DATABASE.equalsIgnoreCase(type)) {
            if (dataSource == null) {
                throw new ShopeeApiException("config_parse_error",
                        "shopee.token-store.type=database requires a DataSource: call "
                                + "ShopeeClientBuilder.dataSource(...) with your application's DataSource");
            }
            return new ShopeeDatabaseTokenStore(dataSource, spec.getDbTable());
        }
        if (ShopeeTokenStoreSpec.TYPE_REDIS.equalsIgnoreCase(type)) {
            return ShopeeRedisTokenStore.create(spec);
        }
        throw new ShopeeApiException("config_parse_error",
                "Unknown shopee.token-store.type '" + spec.getType() + "' "
                        + "(expected database / redis; omit the key to use no store)");
    }

    private static void loadTokensIntoRegistry(ShopeeTokenStore store, ShopeeShopRegistry registry) {
        for (ShopeeShopConfig c : registry.allShops()) {
            try {
                ShopeeTokenPair p = store.load(c.getScopeId());
                if (p != null) {
                    c.setTokens(p.getAccessToken(), p.getRefreshToken());
                    log.info("Loaded tokens for shopId={} from TokenStore", c.getScopeId());
                }
            } catch (Exception e) {
                log.warn("TokenStore load failed for shopId={}; keeping configured tokens",
                        c.getScopeId(), e);
            }
        }
    }

    private static boolean safeEquals(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }
}
