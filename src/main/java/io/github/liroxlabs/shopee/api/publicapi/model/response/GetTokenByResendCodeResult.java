package io.github.liroxlabs.shopee.api.publicapi.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.public.get_token_by_resend_code}: the token pair
 * for the scope the resend code belonged to. Returned at the top level of
 * the envelope (no {@code response} wrapper).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTokenByResendCodeResult {

    /** Returned when the resend code belongs to the shop module. */
    private List<Long> shopIdList;

    /** Returned when the resend code belongs to the merchant module. */
    private List<Long> merchantIdList;

    /** The access token (multiple use, expires in 4 hours). */
    private String accessToken;

    /** The refresh token (one-time use, expires in 30 days). */
    private String refreshToken;

    /** The access token expiration time, in seconds. */
    private Long expireIn;

}