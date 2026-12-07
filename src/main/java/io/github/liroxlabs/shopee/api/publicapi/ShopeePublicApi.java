package io.github.liroxlabs.shopee.api.publicapi;

import io.github.liroxlabs.shopee.api.publicapi.model.request.GetAccessTokenRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.request.GetMerchantsByPartnerRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.request.GetShopsByPartnerRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.request.GetTokenByResendCodeRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.request.RefreshAccessTokenRequest;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetAccessTokenResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetMerchantsByPartnerResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetShopeeIpRangesResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetShopsByPartnerResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.GetTokenByResendCodeResult;
import io.github.liroxlabs.shopee.api.publicapi.model.response.RefreshAccessTokenResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.public.*} (Public) endpoints of the Shopee Open
 * Platform: partner authorization listings, the token exchange / refresh
 * flow and Shopee's callback IP ranges.
 *
 * <p>All of these endpoints are <b>public</b>: they are signed at the
 * partner level only (partner_id + timestamp, no shop/user scope and no
 * access token), so every method takes the request object only
 * (or nothing, for the IP range lookup).
 *
 * <p>All responses of this module return their payload at the top level of
 * the envelope (no {@code response} wrapper), hence {@code dataField "*"}
 * on every request.
 *
 * <p>Implements the following 6 endpoints:
 * <ul>
 *   <li>{@code v2.public.get_access_token}</li>
 *   <li>{@code v2.public.refresh_access_token}</li>
 *   <li>{@code v2.public.get_shops_by_partner}</li>
 *   <li>{@code v2.public.get_merchants_by_partner}</li>
 *   <li>{@code v2.public.get_token_by_resend_code}</li>
 *   <li>{@code v2.public.get_shopee_ip_ranges}</li>
 * </ul>
 */
public class ShopeePublicApi {

    private static final String PATH_GET_ACCESS_TOKEN = "/api/v2/auth/token/get";
    private static final String PATH_REFRESH_ACCESS_TOKEN = "/api/v2/auth/access_token/get";
    private static final String PATH_GET_SHOPS_BY_PARTNER =
            "/api/v2/public/get_shops_by_partner";
    private static final String PATH_GET_MERCHANTS_BY_PARTNER =
            "/api/v2/public/get_merchants_by_partner";
    private static final String PATH_GET_TOKEN_BY_RESEND_CODE =
            "/api/v2/public/get_token_by_resend_code";
    private static final String PATH_GET_SHOPEE_IP_RANGES =
            "/api/v2/public/get_shopee_ip_ranges";

    /** The no-scope target of the public endpoints. */
    private static final ShopTarget PUBLIC_TARGET =
            new ShopTarget(null, null, null, null);

    private final ShopeeClient client;

    public ShopeePublicApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.public.get_access_token
    // ------------------------------------------------------------------

    /**
     * Exchange the one-time authorization code for an access/refresh token
     * pair.
     *
     * @return the token pair and the ids authorized this time
     */
    public ShopeeApiResponse<GetAccessTokenResult> getAccessToken(GetAccessTokenRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_ACCESS_TOKEN).apiType(ApiType.PUBLIC)
                .method(HttpMethod.POST)
                .payload(request.toPayload())
                .dataField("*")
                .build();
        return client.execute(PUBLIC_TARGET, apiRequest, GetAccessTokenResult.class);
    }

    // ------------------------------------------------------------------
    // v2.public.refresh_access_token
    // ------------------------------------------------------------------

    /**
     * Exchange a refresh token for a new access/refresh token pair.
     *
     * @return the new token pair and the scope ids used for the refresh
     */
    public ShopeeApiResponse<RefreshAccessTokenResult> refreshAccessToken(
            RefreshAccessTokenRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_REFRESH_ACCESS_TOKEN).apiType(ApiType.PUBLIC)
                .method(HttpMethod.POST)
                .payload(request.toPayload())
                .dataField("*")
                .build();
        return client.execute(PUBLIC_TARGET, apiRequest, RefreshAccessTokenResult.class);
    }

    // ------------------------------------------------------------------
    // v2.public.get_shops_by_partner
    // ------------------------------------------------------------------

    /**
     * List the shops authorized to the partner.
     *
     * @return the authorized shops (with their SIP affiliate shops)
     */
    public ShopeeApiResponse<GetShopsByPartnerResult> getShopsByPartner(
            GetShopsByPartnerRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_SHOPS_BY_PARTNER).apiType(ApiType.PUBLIC)
                .method(HttpMethod.GET)
                .queryParams(request.toQueryParams())
                .dataField("*")
                .build();
        return client.execute(PUBLIC_TARGET, apiRequest, GetShopsByPartnerResult.class);
    }

    // ------------------------------------------------------------------
    // v2.public.get_merchants_by_partner
    // ------------------------------------------------------------------

    /**
     * List the merchants authorized to the partner.
     *
     * @return the authorized merchants
     */
    public ShopeeApiResponse<GetMerchantsByPartnerResult> getMerchantsByPartner(
            GetMerchantsByPartnerRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_MERCHANTS_BY_PARTNER).apiType(ApiType.PUBLIC)
                .method(HttpMethod.GET)
                .queryParams(request.toQueryParams())
                .dataField("*")
                .build();
        return client.execute(PUBLIC_TARGET, apiRequest, GetMerchantsByPartnerResult.class);
    }

    // ------------------------------------------------------------------
    // v2.public.get_token_by_resend_code
    // ------------------------------------------------------------------

    /**
     * Exchange the one-time resend code for an access/refresh token pair.
     *
     * @return the token pair for the scope the code belonged to
     */
    public ShopeeApiResponse<GetTokenByResendCodeResult> getTokenByResendCode(
            GetTokenByResendCodeRequest request) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_TOKEN_BY_RESEND_CODE).apiType(ApiType.PUBLIC)
                .method(HttpMethod.POST)
                .payload(request.toPayload())
                .dataField("*")
                .build();
        return client.execute(PUBLIC_TARGET, apiRequest, GetTokenByResendCodeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.public.get_shopee_ip_ranges
    // ------------------------------------------------------------------

    /**
     * Get the IP address ranges Shopee uses for API callbacks.
     *
     * @return the CIDR ranges
     */
    public ShopeeApiResponse<GetShopeeIpRangesResult> getShopeeIpRanges() {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_SHOPEE_IP_RANGES).apiType(ApiType.PUBLIC)
                .method(HttpMethod.GET)
                .dataField("*")
                .build();
        return client.execute(PUBLIC_TARGET, apiRequest, GetShopeeIpRangesResult.class);
    }
}