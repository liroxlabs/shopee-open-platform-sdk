package io.github.liroxlabs.shopee.api.publicapi.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.public.get_access_token}
 * ({@code /api/v2/auth/token/get}): exchanges the one-time authorization
 * code for an access/refresh token pair.
 *
 * <p>This is a public (unscoped) endpoint: the signature only covers
 * partner_id + path + timestamp, and no access token is required.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAccessTokenRequest {

    /**
     * The code in the redirect url after the authorization. Valid for
     * one-time use, expires in 10 minutes. Required.
     */
    private String code;

    /** The partner id (assigned upon registration). Required. */
    private Long partnerId;

    /** The shop id of the seller that authorized the app (optional). */
    private Long shopId;

    /** The main account id of the seller that authorized the app (optional). */
    private Long mainAccountId;

    private GetAccessTokenRequest(Builder b) {
        this.code = b.code;
        this.partnerId = b.partnerId;
        this.shopId = b.shopId;
        this.mainAccountId = b.mainAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("code", code);
        m.put("partner_id", partnerId);
        if (shopId != null) {
            m.put("shop_id", shopId);
        }
        if (mainAccountId != null) {
            m.put("main_account_id", mainAccountId);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("code is required");
        }
        if (partnerId == null) {
            throw new IllegalArgumentException("partnerId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String code;
        private Long partnerId;
        private Long shopId;
        private Long mainAccountId;

        public Builder code(String code) {
            this.code = code;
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

        public Builder mainAccountId(Long mainAccountId) {
            this.mainAccountId = mainAccountId;
            return this;
        }

        public GetAccessTokenRequest build() {
            GetAccessTokenRequest request = new GetAccessTokenRequest(this);
            request.validate();
            return request;
        }
    }
}