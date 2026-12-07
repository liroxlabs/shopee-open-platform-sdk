package io.github.liroxlabs.shopee.core;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Identifies the target of an API call: the scoped id (shopId for SHOP APIs,
 * merchantId for MERCHANT APIs), the optional gateway host override, and the
 * credentials to sign with.
 *
 * <p>Usually created by you with {@link #of(Long, String)} (explicit token,
 * client default host) or by {@code ShopRegistry.target(...)} (multi-shop
 * setups with per-shop hosts and tokens).
 *
 * <p>{@code toString()} intentionally omits the tokens (project convention:
 * credentials never land in logs).
 */
@Getter
@ToString(exclude = {"accessToken", "refreshToken"})
@EqualsAndHashCode
public final class ShopTarget {

    private final Long scopeId;
    private final String host;
    private final String accessToken;
    private final String refreshToken;

    public ShopTarget(Long scopeId, String host, String accessToken, String refreshToken) {
        this.scopeId = scopeId;
        this.host = host;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

    /** Target with the client default host and no auto-refresh capability. */
    public static ShopTarget of(Long scopeId, String accessToken) {
        return new ShopTarget(scopeId, null, accessToken, null);
    }

    /** Returns a copy with replaced tokens (keeps the old refresh token if the new one is null). */
    public ShopTarget withTokens(String newAccessToken, String newRefreshToken) {
        return new ShopTarget(scopeId, host, newAccessToken,
                newRefreshToken != null ? newRefreshToken : refreshToken);
    }
}