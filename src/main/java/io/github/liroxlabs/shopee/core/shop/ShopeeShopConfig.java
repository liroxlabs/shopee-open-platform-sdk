package io.github.liroxlabs.shopee.core.shop;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Configuration of one shop (or merchant account) managed by this partner.
 *
 * <p>Instances are shared with {@link ShopeeShopRegistry}; after a token refresh
 * the access/refresh tokens are updated in place (volatile), so all
 * concurrent callers of the SDK immediately see the new token.
 *
 * <p>{@code toString()} intentionally omits the tokens (project convention:
 * credentials never land in logs); {@code equals()} compares identity
 * (name / host / scopeId), not the token values.
 */
@Getter
@ToString(exclude = {"accessToken", "refreshToken"})
@EqualsAndHashCode(of = {"name", "host", "scopeId"})
public final class ShopeeShopConfig {

    /** Alias used in configuration files and lookups, e.g. "sg-main-shop". */
    private final String name;
    /** Gateway host of this shop's site (each shop may live on a different site). */
    private final String host;
    /** shopId (or merchantId) - the scoped id used in common parameters and signing. */
    private final long scopeId;

    private volatile String accessToken;
    private volatile String refreshToken;

    private ShopeeShopConfig(String name, String host, long scopeId,
                             String accessToken, String refreshToken) {
        this.name = name;
        this.host = host;
        this.scopeId = scopeId;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

    public static ShopeeShopConfig of(String name, String host, long scopeId, String accessToken) {
        return new ShopeeShopConfig(name, host, scopeId, accessToken, null);
    }

    public static ShopeeShopConfig of(String name, String host, long scopeId,
                                      String accessToken, String refreshToken) {
        return new ShopeeShopConfig(name, host, scopeId, accessToken, refreshToken);
    }

    public static ShopeeShopConfig of(String name, ShopeeSiteEnum site, long scopeId, String accessToken) {
        return new ShopeeShopConfig(name, site.host(), scopeId, accessToken, null);
    }

    public static ShopeeShopConfig of(String name, ShopeeSiteEnum site, long scopeId,
                                      String accessToken, String refreshToken) {
        return new ShopeeShopConfig(name, site.host(), scopeId, accessToken, refreshToken);
    }

    /** In-place token update after a refresh. Nulls keep the previous values. */
    public void setTokens(String accessToken, String refreshToken) {
        if (accessToken != null) {
            this.accessToken = accessToken;
        }
        if (refreshToken != null) {
            this.refreshToken = refreshToken;
        }
    }
}