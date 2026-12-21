package io.github.liroxlabs.shopee.core.shop;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.github.liroxlabs.shopee.core.ShopeeApiException;
import io.github.liroxlabs.shopee.core.store.TokenStoreSpec;

/**
 * Parser for the SDK's {@code .properties} configuration.
 *
 * <p>When this SDK is used as a jar, <b>the configuration belongs to the
 * consuming application</b> - e.g. its Spring Boot
 * {@code application.properties} - and the SDK jar ships no configuration.
 *
 * <p>Example (default prefix {@code shopee}):
 * <pre>
 * shopee.partner-id=80001
 * shopee.api-partner-key=${SHOPEE_API_PARTNER_KEY}
 * shopee.push-partner-key=${SHOPEE_PUSH_PARTNER_KEY}
 * shopee.host=https://partner.shopeemobile.com
 * shopee.auto-refresh-tokens=true
 *
 * shopee.shops[0].name=sg-main-shop
 * shopee.shops[0].shop-id=1001094
 * shopee.shops[0].site=international
 * shopee.shops[0].access-token=${SHOPEE_SG_ACCESS_TOKEN}
 * shopee.shops[0].refresh-token=${SHOPEE_SG_REFRESH_TOKEN}
 *
 * shopee.shops[1].name=cn-cross-shop
 * shopee.shops[1].shop-id=209920
 * shopee.shops[1].site=china
 * shopee.shops[1].access-token=${SHOPEE_CN_ACCESS_TOKEN}
 * </pre>
 *
 * <p>Conventions:
 * <ul>
 *   <li>relaxed binding: {@code partner-id} / {@code partnerId} /
 *       {@code partner_id} are equivalent (dashes/underscores ignored,
 *       case-insensitive)</li>
 *   <li>shop index as {@code shops[0].x} or {@code shops.0.x}</li>
 *   <li>{@code site} accepts {@code international} / {@code china} /
 *       {@code sandbox} or a full {@code http(s)://...} gateway URL</li>
 *   <li>string values may use {@code ${ENV_VAR}} placeholders (unset
 *       variables expand to the empty string), so secrets never need to
 *       land in the file</li>
 * </ul>
 */
public final class ShopeeProperties {

    /** Default property prefix. */
    public static final String DEFAULT_PREFIX = "shopee";

    private static final String K_PARTNER_ID = norm("partner-id");
    /**
     * Legacy key ({@code partner-key}), renamed to {@code api-partner-key}
     * because Open API and Push Mechanism now use separate keys. Kept only
     * to detect the old name and fail with a migration hint.
     */
    private static final String K_OLD_PARTNER_KEY = norm("partner-key");
    private static final String K_API_PARTNER_KEY = norm("api-partner-key");
    /** Optional: the push mechanism key (Console &gt; Push Mechanism); the
     *  application reads it for the PushReceiver - the SDK never validates it. */
    private static final String K_PUSH_PARTNER_KEY = norm("push-partner-key");
    private static final String K_AUTO_REFRESH = norm("auto-refresh-tokens");
    private static final String K_HOST = norm("host");
    private static final String K_CONNECT_TIMEOUT = norm("connect-timeout-ms");
    private static final String K_READ_TIMEOUT = norm("read-timeout-ms");

    private static final String K_NAME = norm("name");
    private static final String K_SHOP_ID = norm("shop-id");
    private static final String K_SITE = norm("site");
    private static final String K_ACCESS_TOKEN = norm("access-token");
    private static final String K_REFRESH_TOKEN = norm("refresh-token");

    private static final String K_TOKEN_STORE = "token-store";

    private static final Pattern SHOP_BRACKET = Pattern.compile("^shops\\[(\\d+)\\]\\.([^.\\[]+)$");
    private static final Pattern SHOP_DOT = Pattern.compile("^shops\\.(\\d+)\\.(.+.)$");

    private final long partnerId;
    private final String apiPartnerKey;
    private final String pushPartnerKey;
    private final boolean autoRefreshTokens;
    private final String host;
    private final Integer connectTimeoutMs;
    private final Integer readTimeoutMs;
    private final List<ShopConfig> shops;
    private final TokenStoreSpec tokenStore;

    private ShopeeProperties(long partnerId, String apiPartnerKey, String pushPartnerKey,
                             boolean autoRefreshTokens, String host, Integer connectTimeoutMs,
                             Integer readTimeoutMs, List<ShopConfig> shops,
                             TokenStoreSpec tokenStore) {
        this.partnerId = partnerId;
        this.apiPartnerKey = apiPartnerKey;
        this.pushPartnerKey = pushPartnerKey;
        this.autoRefreshTokens = autoRefreshTokens;
        this.host = host;
        this.connectTimeoutMs = connectTimeoutMs;
        this.readTimeoutMs = readTimeoutMs;
        this.shops = shops;
        this.tokenStore = tokenStore;
    }

    public static ShopeeProperties parse(Properties props) {
        return parse(props, DEFAULT_PREFIX);
    }

    public static ShopeeProperties parse(Properties props, String prefix) {
        if (props == null) {
            throw new IllegalArgumentException("props is required");
        }
        String p = prefix == null ? "" : prefix;
        while (p.endsWith(".")) {
            p = p.substring(0, p.length() - 1);
        }

        // ---- top-level values (single segment after the prefix) ----
        Map<String, String> top = new LinkedHashMap<String, String>();
        Map<String, String> storeCfg = new LinkedHashMap<String, String>();
        for (Map.Entry<Object, Object> e : props.entrySet()) {
            String key = String.valueOf(e.getKey());
            if (!key.startsWith(p + ".")) {
                continue;
            }
            String rest = key.substring(p.length() + 1);
            if (rest.indexOf('.') == -1 && rest.indexOf('[') == -1) {
                top.putIfAbsent(norm(rest), String.valueOf(e.getValue()));
            }
            if (rest.startsWith(K_TOKEN_STORE + ".") && rest.indexOf('[') == -1) {
                storeCfg.putIfAbsent(rest.substring(K_TOKEN_STORE.length() + 1).toLowerCase(),
                        String.valueOf(e.getValue()));
            }
        }
        TokenStoreSpec tokenStore = storeCfg.isEmpty() ? null : buildStoreSpec(storeCfg);

        long partnerId = 0;
        String partnerIdRaw = top.get(K_PARTNER_ID);
        if (partnerIdRaw != null && !partnerIdRaw.isEmpty()) {
            try {
                partnerId = Long.parseLong(partnerIdRaw.trim());
            } catch (NumberFormatException nfe) {
                throw configError("Invalid 'partner-id': " + partnerIdRaw);
            }
        }
        if (top.containsKey(K_OLD_PARTNER_KEY)) {
            throw configError("'" + p + ".partner-key' has been renamed to '" + p
                    + ".api-partner-key' (Open API and Push Mechanism now use separate "
                    + "keys); the old key is no longer read - please migrate");
        }
        String apiPartnerKey = top.get(K_API_PARTNER_KEY);
        if (apiPartnerKey != null) {
            apiPartnerKey = ShopRegistry.placeholder(apiPartnerKey);
        }
        // optional push key: never validated here - the application hands it
        // to the PushReceiver (push signatures use it, not the API key)
        String pushPartnerKey = top.get(K_PUSH_PARTNER_KEY);
        if (pushPartnerKey != null) {
            pushPartnerKey = ShopRegistry.placeholder(pushPartnerKey);
        }
        String autoRefreshRaw = top.get(K_AUTO_REFRESH);
        boolean autoRefresh = autoRefreshRaw == null || Boolean.parseBoolean(autoRefreshRaw.trim());
        // same conventions as shop 'site': a site name or a full http(s) URL;
        // null keeps the builder's hard-coded default (INTERNATIONAL)
        String host = resolveHostQuietly(top.get(K_HOST), "host");
        Integer connectTimeout = parseInt(top.get(K_CONNECT_TIMEOUT), "connect-timeout-ms");
        Integer readTimeout = parseInt(top.get(K_READ_TIMEOUT), "read-timeout-ms");

        // ---- shop entries ----
        Map<Integer, Map<String, String>> shopFields = new LinkedHashMap<Integer, Map<String, String>>();
        for (Map.Entry<Object, Object> e : props.entrySet()) {
            String key = String.valueOf(e.getKey());
            if (!key.startsWith(p + ".")) {
                continue;
            }
            String rest = key.substring(p.length() + 1);
            Matcher m = SHOP_BRACKET.matcher(rest);
            if (!m.matches()) {
                m = SHOP_DOT.matcher(rest);
            }
            if (m.matches()) {
                int index = Integer.parseInt(m.group(1));
                String field = norm(m.group(2));
                Map<String, String> f = shopFields.get(index);
                if (f == null) {
                    f = new LinkedHashMap<String, String>();
                    shopFields.put(index, f);
                }
                f.putIfAbsent(field, String.valueOf(e.getValue()));
            }
        }

        List<ShopConfig> shops = new ArrayList<ShopConfig>();
        for (Map.Entry<Integer, Map<String, String>> entry : shopFields.entrySet()) {
            Map<String, String> f = entry.getValue();
            String name = f.get(K_NAME);
            String site = f.get(K_SITE) != null ? f.get(K_SITE) : f.get(K_HOST);
            String accessToken = ShopRegistry.placeholder(f.get(K_ACCESS_TOKEN));
            String refreshToken = ShopRegistry.placeholder(f.get(K_REFRESH_TOKEN));
            long scopeId = 0;
            String shopIdRaw = f.get(K_SHOP_ID);
            if (shopIdRaw != null && !shopIdRaw.isEmpty()) {
                try {
                    scopeId = Long.parseLong(shopIdRaw.trim());
                } catch (NumberFormatException nfe) {
                    throw configError("Invalid 'shop-id' for shop #" + entry.getKey() + ": " + shopIdRaw);
                }
            }
            if (name == null || name.trim().isEmpty()) {
                throw configError("Shop #" + entry.getKey() + " is missing 'name'");
            }
            name = name.trim();
            if (scopeId <= 0) {
                throw configError("Shop '" + name + "' is missing a valid 'shop-id'");
            }
            String resolvedHost = resolveHostQuietly(site, "Shop '" + name + "' 'site'");
            if (resolvedHost == null) {
                throw configError("Shop '" + name + "' is missing 'site' "
                        + "(international / china / americas / sandbox / sandbox-china "
                        + "or a full http(s) URL)");
            }
            shops.add(ShopConfig.of(name, resolvedHost, scopeId,
                    emptyToNull(accessToken), emptyToNull(refreshToken)));
        }

        return new ShopeeProperties(partnerId, apiPartnerKey, pushPartnerKey, autoRefresh, host,
                connectTimeout, readTimeout, shops, tokenStore);
    }

    /**
     * Builds a {@link ShopRegistry} from the parsed values.
     *
     * @throws ShopeeApiException when partner credentials or at least one shop are missing
     */
    public ShopRegistry buildRegistry() {
        if (partnerId <= 0) {
            throw configError("'partner-id' is required");
        }
        if (apiPartnerKey == null || apiPartnerKey.isEmpty()) {
            throw configError("'api-partner-key' is required (or set the matching ${ENV_VAR})");
        }
        if (shops.isEmpty()) {
            throw configError("No shops configured (add at least one '"
                    + DEFAULT_PREFIX + ".shops[0].*' entry)");
        }
        ShopRegistry.Builder b = ShopRegistry.builder()
                .partnerId(partnerId)
                .apiPartnerKey(apiPartnerKey)
                .autoRefreshTokens(autoRefreshTokens);
        for (ShopConfig s : shops) {
            b.shop(s);
        }
        return b.build();
    }

    public long partnerId() {
        return partnerId;
    }

    public String apiPartnerKey() {
        return apiPartnerKey;
    }

    /**
     * The push mechanism partner key ({@code push-partner-key}), or null when
     * not configured. Optional: the API client does not use it - hand it to
     * the {@code PushReceiver} that verifies inbound pushes (push signatures
     * are verified with this key, not with the API key).
     */
    public String pushPartnerKey() {
        return pushPartnerKey;
    }

    public boolean autoRefreshTokens() {
        return autoRefreshTokens;
    }

    /** Client default host (nullable - the builder keeps its default). */
    public String host() {
        return host;
    }

    public Integer connectTimeoutMs() {
        return connectTimeoutMs;
    }

    public Integer readTimeoutMs() {
        return readTimeoutMs;
    }

    /** Parsed shop entries (may be empty for a credential-only client). */
    public List<ShopConfig> shops() {
        return shops;
    }

    /** Parsed {@code shopee.token-store.*} configuration, or null when absent. */
    public TokenStoreSpec tokenStore() {
        return tokenStore;
    }

    // ------------------------------------------------------------------
    // helpers
    // ------------------------------------------------------------------

    /** Lowercases and strips dashes/underscores so all binding styles match. */
    static String norm(String s) {
        return s == null ? "" : s.toLowerCase().replace("-", "").replace("_", "");
    }

    private static TokenStoreSpec buildStoreSpec(Map<String, String> cfg) {
        TokenStoreSpec s = new TokenStoreSpec();
        if (cfg.containsKey("type")) {
            s.setType(cfg.get("type"));
        }
        if (cfg.containsKey("db.table")) {
            s.setDbTable(cfg.get("db.table"));
        }
        if (cfg.containsKey("redis.host")) {
            s.setRedisHost(cfg.get("redis.host"));
        }
        if (cfg.containsKey("redis.port")) {
            s.setRedisPort(parseInt(cfg.get("redis.port"), "token-store.redis.port"));
        }
        if (cfg.containsKey("redis.password")) {
            s.setRedisPassword(ShopRegistry.placeholder(cfg.get("redis.password")));
        }
        if (cfg.containsKey("redis.database")) {
            s.setRedisDatabase(parseInt(cfg.get("redis.database"), "token-store.redis.database"));
        }
        if (cfg.containsKey("redis.key-prefix")) {
            s.setRedisKeyPrefix(cfg.get("redis.key-prefix"));
        }
        if (cfg.containsKey("redis.timeout-ms")) {
            s.setRedisTimeoutMs(parseInt(cfg.get("redis.timeout-ms"), "token-store.redis.timeout-ms"));
        }
        return s;
    }

    /**
     * Resolves a host/site configuration value via {@link SiteEnum#resolveHost}
     * and converts unknown-site errors into a config parse error.
     */
    private static String resolveHostQuietly(String siteOrHost, String what) {
        try {
            return SiteEnum.resolveHost(siteOrHost);
        } catch (IllegalArgumentException iae) {
            throw configError("Invalid " + what + ": " + siteOrHost
                    + " (international / china / americas / sandbox / sandbox-china "
                    + "or a full http(s) URL)");
        }
    }

    private static Integer parseInt(String raw, String name) {
        if (raw == null || raw.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException nfe) {
            throw configError("Invalid '" + name + "': " + raw);
        }
    }

    private static String emptyToNull(String v) {
        return (v == null || v.isEmpty()) ? null : v;
    }

    private static ShopeeApiException configError(String message) {
        return new ShopeeApiException("config_parse_error", message);
    }
}
