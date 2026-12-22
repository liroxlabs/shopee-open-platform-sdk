package io.github.liroxlabs.shopee.api.publicapi.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.public.get_token_by_resend_code}: exchanges the
 * one-time resend code (from the shop authorization management page) for an
 * access/refresh token pair.
 *
 * <p>This is a public (unscoped) endpoint.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTokenByResendCodeRequest {

    /**
     * The code in the redirect url after resending the code in the
     * authorization management page. One-time use, expires in 10 minutes.
     * Required.
     */
    private String resendCode;

    private GetTokenByResendCodeRequest(String resendCode) {
        this.resendCode = resendCode;
        validate();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("resend_code", resendCode);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (resendCode == null || resendCode.isEmpty()) {
            throw new IllegalArgumentException("resendCode is required");
        }
    }
}