package io.github.liroxlabs.shopee.api.installation.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.installation.receive_installation_order}: moves
 * the installation status of an order to PARCEL_PICKED_UP.
 *
 * <p>This is a partner-level (public) API: the request is signed with
 * {@code partnerId} only, no shop scope and no access token.
 */
@Builder(builderClassName = "Builder")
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

    private ReceiveInstallationOrderRequest(Long installationOrderId, String reason) {
        this.installationOrderId = installationOrderId;
        this.reason = reason;
        validate();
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
}