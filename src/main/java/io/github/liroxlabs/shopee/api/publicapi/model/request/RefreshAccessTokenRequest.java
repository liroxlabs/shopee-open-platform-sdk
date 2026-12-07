package io.github.liroxlabs.shopee.api.publicapi.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.public.refresh_access_token}
 * ({@code /api/v2/auth/access_token/get}): exchanges a refresh token for a
 * new access/refresh token pair.
 *
 * <p>Exactly one of {@code shopId}, {@code merchantId}, {@code supplierId},
 * {@code userId} or {@code principalId} must be provided - the scope the
 * refresh token belongs to.
 *
 * <p>This is a public (unscoped) endpoint.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RefreshAccessTokenRequest {

    /** The refresh token to exchange (30 days validity, one-time use). Required. */
    private String refreshToken;

    /** The partner id (assigned upon registration). Required. */
    private Long partnerId;

    /** The shop id the refresh token belongs to (one of the scope ids). */
    private Long shopId;

    /** The merchant id the refresh token belongs to (one of the scope ids). */
    private Long merchantId;

    /** The supplier id the refresh token belongs to (one of the scope ids). */
    private Long supplierId;

    /** The user id the refresh token belongs to (one of the scope ids). */
    private Long userId;

    /** The principal id the refresh token belongs to (one of the scope ids). */
    private Long principalId;

    private RefreshAccessTokenRequest(Builder b) {
        this.refreshToken = b.refreshToken;
        this.partnerId = b.partnerId;
        this.shopId = b.shopId;
        this.merchantId = b.merchantId;
        this.supplierId = b.supplierId;
        this.userId = b.userId;
        this.principalId = b.principalId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("refresh_token", refreshToken);
        m.put("partner_id", partnerId);
        if (shopId != null) {
            m.put("shop_id", shopId);
        }
        if (merchantId != null) {
            m.put("merchant_id", merchantId);
        }
        if (supplierId != null) {
            m.put("supplier_id", supplierId);
        }
        if (userId != null) {
            m.put("user_id", userId);
        }
        if (principalId != null) {
            m.put("principal_id", principalId);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (refreshToken == null || refreshToken.isEmpty()) {
            throw new IllegalArgumentException("refreshToken is required");
        }
        if (partnerId == null) {
            throw new IllegalArgumentException("partnerId is required");
        }
        int scopeCount = 0;
        if (shopId != null) {
            scopeCount++;
        }
        if (merchantId != null) {
            scopeCount++;
        }
        if (supplierId != null) {
            scopeCount++;
        }
        if (userId != null) {
            scopeCount++;
        }
        if (principalId != null) {
            scopeCount++;
        }
        if (scopeCount != 1) {
            throw new IllegalArgumentException(
                    "exactly one of shopId/merchantId/supplierId/userId/principalId "
                            + "must be set, got " + scopeCount);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String refreshToken;
        private Long partnerId;
        private Long shopId;
        private Long merchantId;
        private Long supplierId;
        private Long userId;
        private Long principalId;

        public Builder refreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
            return this;
        }

        public Builder partnerId(Long partnerId) {
            this.partnerId = partnerId;
            return this;
        }

        public Builder shopId(Long shopId) {
            this.shopId = shopId;
            return this;
        }

        public Builder merchantId(Long merchantId) {
            this.merchantId = merchantId;
            return this;
        }

        public Builder supplierId(Long supplierId) {
            this.supplierId = supplierId;
            return this;
        }

        public Builder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public Builder principalId(Long principalId) {
            this.principalId = principalId;
            return this;
        }

        public RefreshAccessTokenRequest build() {
            RefreshAccessTokenRequest request = new RefreshAccessTokenRequest(this);
            request.validate();
            return request;
        }
    }
}