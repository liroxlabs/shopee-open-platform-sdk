package io.github.liroxlabs.shopee.core.store;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Immutable access/refresh token pair as returned by {@link TokenStore#load(long)}.
 *
 * <p>{@code toString()} intentionally omits the tokens (project convention:
 * credentials never land in logs).
 */
@Getter
@ToString(exclude = {"accessToken", "refreshToken"})
@EqualsAndHashCode
public final class TokenPair {

    private final String accessToken;
    private final String refreshToken;

    public TokenPair(String accessToken, String refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }
}