package io.github.liroxlabs.shopee.api.installation;

import io.github.liroxlabs.shopee.api.installation.model.request.ReceiveInstallationOrderRequest;
import io.github.liroxlabs.shopee.api.installation.model.request.ValidateInstallationOtpCodeRequest;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.installation.*} (Installation Service
 * Provider) endpoints of the Shopee Open Platform.
 *
 * <p>Both endpoints are partner-level (public) APIs: they are signed
 * with {@code partnerId} + path + timestamp only, carry no shop scope
 * and no access token, and answer with a plain success envelope
 * (no business data).
 *
 * <p>Implements the following 2 endpoints:
 * <ul>
 *   <li>{@code v2.installation.receive_installation_order}</li>
 *   <li>{@code v2.installation.validate_installation_otp_code}</li>
 * </ul>
 */
public class ShopeeInstallationApi {

    private static final String PATH_RECEIVE_ORDER =
            "/api/v2/installation/receive_installation_order";
    private static final String PATH_VALIDATE_OTP =
            "/api/v2/installation/validate_installation_otp_code";

    /** The no-scope target of the public endpoints. */
    private static final ShopTarget PUBLIC_TARGET =
            new ShopTarget(null, null, null, null);

    private final ShopeeClient client;

    public ShopeeInstallationApi(ShopeeClient client) {
        this.client = client;
    }

    /**
     * Receive an installation order and move its status to
     * PARCEL_PICKED_UP.
     */
    public ShopeeApiResponse<Void> receiveInstallationOrder(
            ReceiveInstallationOrderRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_RECEIVE_ORDER,
                ApiType.PUBLIC, null, request.toPayload());
        return client.execute(PUBLIC_TARGET, apiRequest, Void.class);
    }

    /**
     * Validate the one-time code provided by the buyer for an
     * installation order.
     */
    public ShopeeApiResponse<Void> validateInstallationOtpCode(
            ValidateInstallationOtpCodeRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_VALIDATE_OTP,
                ApiType.PUBLIC, null, request.toPayload());
        return client.execute(PUBLIC_TARGET, apiRequest, Void.class);
    }
}