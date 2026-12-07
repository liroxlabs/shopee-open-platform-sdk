package io.github.liroxlabs.shopee.api.publicapi.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.public.get_token_by_resend_code}: exchanges the
 * one-time resend code (from the shop authorization management page) for an
 * access/refresh token pair.
 *
 * <p>This is a public (unscoped) endpoint.
 */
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

    private GetTokenByResendCodeRequest(Builder b) {
        this.resendCode = b.resendCode;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String resendCode;

        public Builder resendCode(String resendCode) {
            this.resendCode = resendCode;
            return this;
        }

        public GetTokenByResendCodeRequest build() {
            GetTokenByResendCodeRequest request = new GetTokenByResendCodeRequest(this);
            request.validate();
            return request;
        }
    }
}