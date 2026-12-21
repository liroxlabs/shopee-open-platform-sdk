package io.github.liroxlabs.shopee.core.constants;

/**
 * Common parameter names and endpoint paths of the Shopee Open Platform v2.
 */
public final class ApiConstants {

    private ApiConstants() {
    }

    // ------------------------------------------------------------------
    // common query parameters
    // ------------------------------------------------------------------
    public static final String PARAM_PARTNER_ID = "partner_id";
    public static final String PARAM_TIMESTAMP = "timestamp";
    public static final String PARAM_SIGN = "sign";
    public static final String PARAM_ACCESS_TOKEN = "access_token";
    public static final String PARAM_SHOP_ID = "shop_id";
    public static final String PARAM_MERCHANT_ID = "merchant_id";
    public static final String PARAM_USER_ID = "user_id";
    public static final String PARAM_PRINCIPAL_ID = "principal_id";
    public static final String PARAM_REDIRECT = "redirect";

    // ------------------------------------------------------------------
    // response envelope fields
    // ------------------------------------------------------------------
    public static final String RSP_ERROR = "error";
    public static final String RSP_MESSAGE = "message";
    public static final String RSP_REQUEST_ID = "request_id";
    public static final String RSP_WARNING = "warning";
    public static final String RSP_RESPONSE = "response";

    // ------------------------------------------------------------------
    // auth endpoints (v2)
    // ------------------------------------------------------------------
    /** GET - build the shop authorization URL. */
    public static final String PATH_AUTH_PARTNER = "/api/v2/shop/auth_partner";
    /** POST - exchange the one-time authorization code for tokens. */
    public static final String PATH_AUTH_TOKEN_GET = "/api/v2/auth/token/get";
    /** POST - refresh the access token with the refresh token. */
    public static final String PATH_AUTH_ACCESS_TOKEN_GET = "/api/v2/auth/access_token/get";

    // ------------------------------------------------------------------
    // well known error codes
    // ------------------------------------------------------------------
    /** Returned when the access token is invalid or expired. */
    public static final String ERROR_AUTH = "common.error_auth";

    /** Returned when the API partner key expired (180-day lifetime) or was
     *  reset outside the old-key grace window. */
    public static final String ERROR_PARTNER_KEY_EXPIRED = "common.error_partner_key_expired";

    /** Returned when the request signature does not verify; also the platform
     *  signal for a partner key that no longer matches (e.g. rotated key with
     *  the grace window over). */
    public static final String ERROR_SIGN = "common.error_sign";

    /**
     * True for envelope errors indicating the API partner key is no longer
     * accepted - the ones {@code ShopeeClient} reacts to with a one-shot
     * provider reload + retry. Both the {@code common.}-prefixed and the bare
     * forms are matched (the platform lists these under "Common Error Codes").
     * A false positive is harmless: when the provider hands back the same key,
     * no retry is made.
     *
     * <p>Note: a plain timestamp expiry comes back as {@code error_param}, not
     * one of these codes, so clock skew never triggers a reload.
     */
    public static boolean isPartnerKeyError(String error) {
        if (error == null) {
            return false;
        }
        return ERROR_PARTNER_KEY_EXPIRED.equalsIgnoreCase(error)
                || "error_partner_key_expired".equalsIgnoreCase(error)
                || ERROR_SIGN.equalsIgnoreCase(error)
                || "error_sign".equalsIgnoreCase(error);
    }
}
