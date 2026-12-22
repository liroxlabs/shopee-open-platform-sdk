package io.github.liroxlabs.shopee.api.publicapi.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.public.refresh_access_token}: the new token pair
 * and the scope ids used for the refresh. Returned at the top level of the
 * envelope (no {@code response} wrapper).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RefreshAccessTokenResult {

    /** The partner id used for this refresh. */
    private Long partnerId;

    /** The principal id for this refresh (principal scope). */
    private Long principalId;

    /** The shop id for this refresh (shop scope). */
    private Long shopId;

    /** The merchant id for this refresh (merchant scope). */
    private Long merchantId;

    /** The supplier id for this refresh (supplier scope). */
    private Long supplierId;

    /** The user id for this refresh (user scope). */
    private Long userId;

    /** The new access token. */
    private String accessToken;

    /** The new refresh token. */
    private String refreshToken;

    /** The validity period of the access token, in seconds. */
    private Long expireIn;

}