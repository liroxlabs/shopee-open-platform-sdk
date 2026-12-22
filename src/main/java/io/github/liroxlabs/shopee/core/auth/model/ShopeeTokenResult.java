package io.github.liroxlabs.shopee.core.auth.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.github.liroxlabs.shopee.core.ShopeeApiException;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of the token endpoints ({@code /api/v2/auth/token/get} and
 * {@code /api/v2/auth/access_token/get}). Field names map from the flat
 * snake_case response ({@code access_token}, {@code expire_in}, ...).
 *
 * <p>{@code toString()} / {@code equals()} intentionally omit the tokens
 * (project convention: credentials never land in logs or comparisons).
 */
@Getter
@Setter
@ToString(exclude = {"accessToken", "refreshToken"})
@EqualsAndHashCode(exclude = {"accessToken", "refreshToken"})
public class ShopeeTokenResult {

    private String accessToken;
    private String refreshToken;
    /** Seconds until the access token expires (API field {@code expire_in}). */
    private Long expireIn;
    private String requestId;
    private Long shopId;
    private Long merchantId;
    private String error;
    private String message;

    @JsonIgnore
    public boolean isSuccess() {
        return error == null || error.isEmpty();
    }

    public void requireSuccess() {
        if (!isSuccess()) {
            throw new ShopeeApiException(error, message, requestId);
        }
    }
}
