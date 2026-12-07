package io.github.liroxlabs.shopee.api.installation.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.installation.validate_installation_otp_code}:
 * validates the one-time code provided by the buyer for an installation
 * order.
 *
 * <p>This is a partner-level (public) API: the request is signed with
 * {@code partnerId} only, no shop scope and no access token.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ValidateInstallationOtpCodeRequest {

    /**
     * The unique id of the installation order. Passed to the ISP on
     * installation order creation. Required.
     */
    private Long installationOrderId;

    /** The OTP code from the buyer side. Required. */
    private String installationOtp;

    private ValidateInstallationOtpCodeRequest(Builder b) {
        this.installationOrderId = b.installationOrderId;
        this.installationOtp = b.installationOtp;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("installation_order_id", installationOrderId);
        m.put("installation_otp", installationOtp);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (installationOrderId == null) {
            throw new IllegalArgumentException("installationOrderId is required");
        }
        if (installationOtp == null || installationOtp.isEmpty()) {
            throw new IllegalArgumentException("installationOtp is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long installationOrderId;
        private String installationOtp;

        public Builder installationOrderId(Long installationOrderId) {
            this.installationOrderId = installationOrderId;
            return this;
        }

        public Builder installationOtp(String installationOtp) {
            this.installationOtp = installationOtp;
            return this;
        }

        public ValidateInstallationOtpCodeRequest build() {
            ValidateInstallationOtpCodeRequest request = new ValidateInstallationOtpCodeRequest(this);
            request.validate();
            return request;
        }
    }
}