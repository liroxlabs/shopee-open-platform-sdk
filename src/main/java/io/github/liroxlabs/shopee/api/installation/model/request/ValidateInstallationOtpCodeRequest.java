package io.github.liroxlabs.shopee.api.installation.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.installation.validate_installation_otp_code}:
 * validates the one-time code provided by the buyer for an installation
 * order.
 *
 * <p>This is a partner-level (public) API: the request is signed with
 * {@code partnerId} only, no shop scope and no access token.
 */
@Builder(builderClassName = "Builder")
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

    private ValidateInstallationOtpCodeRequest(Long installationOrderId, String installationOtp) {
        this.installationOrderId = installationOrderId;
        this.installationOtp = installationOtp;
        validate();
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
}