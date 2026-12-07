package io.github.liroxlabs.shopee.api.installation.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.installation.receive_installation_order}: moves
 * the installation status of an order to PARCEL_PICKED_UP.
 *
 * <p>This is a partner-level (public) API: the request is signed with
 * {@code partnerId} only, no shop scope and no access token.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReceiveInstallationOrderRequest {

    /**
     * The unique id of the installation order. Passed to the ISP on
     * installation order creation. Required.
     */
    private Long installationOrderId;

    /**
     * The reason for the installation status update. Currently the API
     * only supports the empty string. Required.
     */
    private String reason;

    private ReceiveInstallationOrderRequest(Builder b) {
        this.installationOrderId = b.installationOrderId;
        this.reason = b.reason;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("installation_order_id", installationOrderId);
        m.put("reason", reason);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (installationOrderId == null) {
            throw new IllegalArgumentException("installationOrderId is required");
        }
        if (reason == null) {
            throw new IllegalArgumentException("reason is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long installationOrderId;
        private String reason;

        public Builder installationOrderId(Long installationOrderId) {
            this.installationOrderId = installationOrderId;
            return this;
        }

        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public ReceiveInstallationOrderRequest build() {
            ReceiveInstallationOrderRequest request = new ReceiveInstallationOrderRequest(this);
            request.validate();
            return request;
        }
    }
}