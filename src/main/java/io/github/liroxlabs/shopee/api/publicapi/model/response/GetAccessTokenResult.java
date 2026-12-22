package io.github.liroxlabs.shopee.api.publicapi.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.public.get_access_token}: the token pair and the
 * ids authorized this time. Returned at the top level of the envelope
 * (no {@code response} wrapper).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAccessTokenResult {

    /** All shop ids authorized this time. */
    private List<Long> shopIdList;

    /** All merchant ids authorized this time. */
    private List<Long> merchantIdList;

    /** All supplier ids authorized this time. */
    private List<Long> supplierIdList;

    /** All user ids authorized this time. */
    private List<Long> userIdList;

    /** Principal ids under this authorization (principal role only). */
    private List<Long> principalIdList;

    /** The new access token (expires after 4 hours). */
    private String accessToken;

    /** The new refresh token (30 days validity, one-time use). */
    private String refreshToken;

    /** The validity period of the access token, in seconds. */
    private Long expireIn;

}