package io.github.liroxlabs.shopee.core.shop;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

import io.github.liroxlabs.shopee.core.ShopTarget;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Partner-level credentials plus all shops managed by this partner.
 *
 * <p>Two ways to obtain an instance:
 * <ul>
 *   <li>from the consuming application's {@code .properties} file via
 *       {@link #fromProperties(Properties)} / {@link #fromProperties(Properties, String)};
 *       values may use {@code ${ENV_VAR}} placeholders so secrets never
 *       land in the file</li>
 *   <li>programmatically via {@link #builder()} (hard-coded)</li>
 * </ul>
 *
 * <p>Example properties (prefix {@code shopee}):
 * <pre>
 * shopee.partner-id=80001
 * shopee.api-partner-key=${SHOPEE_API_PARTNER_KEY}
 * shopee.auto-refresh-tokens=true
 *
 * shopee.shops[0].name=sg-main-shop
 * shopee.shops[0].shop-id=1001094
 * shopee.shops[0].site=international
 * shopee.shops[0].access-token=...
 * shopee.shops[0].refresh-token=...
 * </pre>
 */
public final class ShopRegistry {

    private static final Logger log = LoggerFactory.getLogger(ShopRegistry.class);

    private final long partnerId;
    private final String apiPartnerKey;
    private final boolean autoRefreshTokens;
    private final Map<Long, ShopConfig> shopsById = new LinkedHashMap<Long, ShopConfig>();
    private final Map<String, ShopConfig> shopsByName = new LinkedHashMap<String, ShopConfig>();
    private volatile TokenUpdateListener tokenUpdateListener;

    private ShopRegistry(long partnerId, String apiPartnerKey, boolean autoRefreshTokens) {
        this.partnerId = partnerId;
        this.apiPartnerKey = apiPartnerKey;
        this.autoRefreshTokens = autoRefreshTokens;
    }

    public static Builder builder() {
        return new Builder();
    }

    public long partnerId() {
        return partnerId;
    }

    public String apiPartnerKey() {
        return apiPartnerKey;
    }

    public boolean isAutoRefreshTokens() {
        return autoRefreshTokens;
    }

    public Collection<ShopConfig> allShops() {
        return Collections.unmodifiableCollection(shopsById.values());
    }

    public ShopConfig require(long scopeId) {
        ShopConfig c = shopsById.get(scopeId);
        if (c == null) {
            throw new IllegalArgumentException("No shop configured for scopeId " + scopeId);
        }
        return c;
    }

    public ShopConfig require(String name) {
        ShopConfig c = shopsByName.get(name);
        if (c == null) {
            throw new IllegalArgumentException("No shop configured with name '" + name + "'");
        }
        return c;
    }

    public boolean hasShop(long scopeId) {
        return shopsById.containsKey(scopeId);
    }

    public boolean hasShop(String name) {
        return shopsByName.containsKey(name);
    }

    /** Execution target for the client: per-shop host + current tokens. */
    public ShopTarget target(long scopeId) {
        ShopConfig c = require(scopeId);
        return new ShopTarget(c.getScopeId(), c.getHost(), c.getAccessToken(), c.getRefreshToken());
    }

    public ShopTarget target(String name) {
        ShopConfig c = require(name);
        return new ShopTarget(c.getScopeId(), c.getHost(), c.getAccessToken(), c.getRefreshToken());
    }

    /**
     * Registers the callback fired after {@link #updateTokens} (e.g. after
     * an automatic token refresh). May be null to disable. Also settable via
     * {@link io.github.liroxlabs.shopee.core.ShopeeClientBuilder#tokenUpdateListener(TokenUpdateListener)}.
     */
    public void setTokenUpdateListener(TokenUpdateListener listener) {
        this.tokenUpdateListener = listener;
    }

    public TokenUpdateListener getTokenUpdateListener() {
        return tokenUpdateListener;
    }

    public void updateTokens(long scopeId, String accessToken, String refreshToken) {
        updateTokens(scopeId, accessToken, refreshToken, null);
    }

    /**
     * In-place token update after a refresh (visible to all concurrent
     * callers), then notifies the registered {@link #getTokenUpdateListener()}.
     * Listener exceptions are swallowed so persistence problems can never
     * break an API call.
     *
     * @param expireAtEpochSec the absolute expiry of the new access token in
     *                         epoch seconds (from the refresh response's
     *                         {@code expire_in}), or null when unknown
     */
    public void updateTokens(long scopeId, String accessToken, String refreshToken,
                             Long expireAtEpochSec) {
        ShopConfig c = shopsById.get(scopeId);
        if (c != null) {
            c.setTokens(accessToken, refreshToken);
            TokenUpdateListener listener = tokenUpdateListener;
            if (listener != null) {
                try {
                    listener.onTokensUpdated(scopeId, accessToken, refreshToken, expireAtEpochSec);
                } catch (Exception e) {
                    log.warn("TokenUpdateListener failed for shopId={} (tokens were still updated in memory)",
                            scopeId, e);
                }
            }
        }
    }

    // ------------------------------------------------------------------
    // properties loading
    // ------------------------------------------------------------------

    /**
     * Builds a registry from the consuming application's properties
     * (default prefix {@code shopee}). At least one shop entry is required;
     * for a credential-only client use
     * {@link io.github.liroxlabs.shopee.core.ShopeeClientBuilder#fromProperties(Properties)}.
     */
    public static ShopRegistry fromProperties(Properties props) {
        return ShopeeProperties.parse(props).buildRegistry();
    }

    /**
     * Builds a registry from the consuming application's properties under a
     * custom prefix, e.g. {@code myapp.shopee}.
     */
    public static ShopRegistry fromProperties(Properties props, String prefix) {
        return ShopeeProperties.parse(props, prefix).buildRegistry();
    }

    /** Replaces {@code ${VAR}} placeholders with environment variables (empty string when unset). */
    static String placeholder(String value) {
        if (value == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(value.length());
        int i = 0;
        while (i < value.length()) {
            if (value.charAt(i) == '$' && i + 1 < value.length() && value.charAt(i + 1) == '{') {
                int end = value.indexOf('}', i);
                if (end > i) {
                    String env = System.getenv(value.substring(i + 2, end));
                    sb.append(env != null ? env : "");
                    i = end + 1;
                    continue;
                }
            }
            sb.append(value.charAt(i));
            i++;
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // builder
    // ------------------------------------------------------------------

    public static final class Builder {

        private long partnerId;
        private String apiPartnerKey;
        private boolean autoRefreshTokens = true;
        private final Map<Long, ShopConfig> byId = new LinkedHashMap<Long, ShopConfig>();
        private final Map<String, ShopConfig> byName = new LinkedHashMap<String, ShopConfig>();

        public Builder partnerId(long partnerId) {
            this.partnerId = partnerId;
            return this;
        }

        public Builder apiPartnerKey(String apiPartnerKey) {
            this.apiPartnerKey = apiPartnerKey;
            return this;
        }

        public Builder autoRefreshTokens(boolean autoRefreshTokens) {
            this.autoRefreshTokens = autoRefreshTokens;
            return this;
        }

        public Builder shop(ShopConfig shop) {
            if (shop == null) {
                throw new IllegalArgumentException("shop is required");
            }
            byId.put(shop.getScopeId(), shop);
            if (shop.getName() != null) {
                byName.put(shop.getName(), shop);
            }
            return this;
        }

        public ShopRegistry build() {
            if (partnerId <= 0) {
                throw new IllegalArgumentException("partnerId is required");
            }
            if (apiPartnerKey == null || apiPartnerKey.isEmpty()) {
                throw new IllegalArgumentException("apiPartnerKey is required");
            }
            if (byId.isEmpty()) {
                throw new IllegalArgumentException("At least one shop is required");
            }
            ShopRegistry r = new ShopRegistry(partnerId, apiPartnerKey, autoRefreshTokens);
            for (ShopConfig c : byId.values()) {
                r.shopsById.put(c.getScopeId(), c);
                if (c.getName() != null) {
                    r.shopsByName.put(c.getName(), c);
                }
            }
            return r;
        }
    }
}
