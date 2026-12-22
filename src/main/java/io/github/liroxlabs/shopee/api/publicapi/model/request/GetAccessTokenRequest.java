package io.github.liroxlabs.shopee.api.publicapi.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.public.get_access_token}
 * ({@code /api/v2/auth/token/get}): exchanges the one-time authorization
 * code for an access/refresh token pair.
 *
 * <p>This is a public (unscoped) endpoint: the signature only covers
 * partner_id + path + timestamp, and no access token is required.
 */
@Builder(builderClassName = "Builder")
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

    private GetAccessTokenRequest(String code, Long partnerId, Long shopId, Long mainAccountId) {
        this.code = code;
        this.partnerId = partnerId;
        this.shopId = shopId;
        this.mainAccountId = mainAccountId;
        validate();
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
}