package io.github.liroxlabs.shopee.api.brandportal;

import io.github.liroxlabs.shopee.api.brandportal.model.request.GetClipVideoPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetContentAffiliatePerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetPrincipalAffiliatePerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetPrincipalLivestreamPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetPrincipalSalesPerformanceDetailRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetPrincipalVideoPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetSessionLivestreamPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetShopAffiliatePerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetShopLivestreamPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetShopSalesPerformanceDetailRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.request.GetShopVideoPerformanceRequest;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetClipVideoPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetContentAffiliatePerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetPrincipalAffiliatePerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetPrincipalLivestreamPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetPrincipalSalesPerformanceDetailResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetPrincipalVideoPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetSessionLivestreamPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetShopAffiliatePerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetShopLivestreamPerformanceResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetShopSalesPerformanceDetailResult;
import io.github.liroxlabs.shopee.api.brandportal.model.response.GetShopVideoPerformanceResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.principal.*} (BrandPortal) endpoints of the
 * Shopee Open Platform: brand-level (principal) performance analytics for
 * sales, affiliate, livestream and video across a principal's shops and
 * regions.
 *
 * <p>These endpoints are <b>principal</b> scoped: the common parameters
 * carry a {@code principal_id} (the Brand Portal principal) and the
 * request is signed with the principal's access token.
 *
 * <p>Every method is available in three overloads:
 * <ol>
 *   <li>{@code (…, long principalId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long principalId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String principalAlias)} - principal resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 11 endpoints:
 * <ul>
 *   <li>{@code v2.principal.get_shop_sales_performance_detail}</li>
 *   <li>{@code v2.principal.get_principal_sales_performance_detail}</li>
 *   <li>{@code v2.principal.get_shop_affiliate_performance}</li>
 *   <li>{@code v2.principal.get_principal_affiliate_performance}</li>
 *   <li>{@code v2.principal.get_content_affiliate_performance}</li>
 *   <li>{@code v2.principal.get_shop_livestream_performance}</li>
 *   <li>{@code v2.principal.get_principal_livestream_performance}</li>
 *   <li>{@code v2.principal.get_session_livestream_performance}</li>
 *   <li>{@code v2.principal.get_shop_video_performance}</li>
 *   <li>{@code v2.principal.get_principal_video_performance}</li>
 *   <li>{@code v2.principal.get_clip_video_performance}</li>
 * </ul>
 */
public class ShopeeBrandPortalApi {

    private static final String PATH_CLIP_VIDEO =
            "/api/v2/principal/get_clip_video_performance";
    private static final String PATH_CONTENT_AFFILIATE =
            "/api/v2/principal/get_content_affiliate_performance";
    private static final String PATH_PRINCIPAL_AFFILIATE =
            "/api/v2/principal/get_principal_affiliate_performance";
    private static final String PATH_PRINCIPAL_LIVESTREAM =
            "/api/v2/principal/get_principal_livestream_performance";
    private static final String PATH_PRINCIPAL_SALES =
            "/api/v2/principal/get_principal_sales_performance_detail";
    private static final String PATH_PRINCIPAL_VIDEO =
            "/api/v2/principal/get_principal_video_performance";
    private static final String PATH_SESSION_LIVESTREAM =
            "/api/v2/principal/get_session_livestream_performance";
    private static final String PATH_SHOP_AFFILIATE =
            "/api/v2/principal/get_shop_affiliate_performance";
    private static final String PATH_SHOP_LIVESTREAM =
            "/api/v2/principal/get_shop_livestream_performance";
    private static final String PATH_SHOP_SALES =
            "/api/v2/principal/get_shop_sales_performance_detail";
    private static final String PATH_SHOP_VIDEO =
            "/api/v2/principal/get_shop_video_performance";

    private final ShopeeClient client;

    public ShopeeBrandPortalApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.principal.get_shop_sales_performance_detail
    // ------------------------------------------------------------------

    /** Get the per-shop sales performance (explicit token). */
    public ShopeeApiResponse<GetShopSalesPerformanceDetailResult> getShopSalesPerformanceDetail(
            GetShopSalesPerformanceDetailRequest request, long principalId,
            String accessToken) {
        return getShopSalesPerformanceDetail(
                request, ShopTarget.of(principalId, accessToken));
    }

    /** Get the per-shop sales performance; principal by principalId. */
    public ShopeeApiResponse<GetShopSalesPerformanceDetailResult> getShopSalesPerformanceDetail(
            GetShopSalesPerformanceDetailRequest request, long principalId) {
        return getShopSalesPerformanceDetail(
                request, client.registry().target(principalId));
    }

    /** Get the per-shop sales performance; principal by alias. */
    public ShopeeApiResponse<GetShopSalesPerformanceDetailResult> getShopSalesPerformanceDetail(
            GetShopSalesPerformanceDetailRequest request, String principalAlias) {
        return getShopSalesPerformanceDetail(
                request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetShopSalesPerformanceDetailResult> getShopSalesPerformanceDetail(
            GetShopSalesPerformanceDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SHOP_SALES,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetShopSalesPerformanceDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_principal_sales_performance_detail
    // ------------------------------------------------------------------

    /** Get the principal's overall sales performance (explicit token). */
    public ShopeeApiResponse<GetPrincipalSalesPerformanceDetailResult>
            getPrincipalSalesPerformanceDetail(
                    GetPrincipalSalesPerformanceDetailRequest request, long principalId,
                    String accessToken) {
        return getPrincipalSalesPerformanceDetail(
                request, ShopTarget.of(principalId, accessToken));
    }

    /** Get the principal's overall sales performance; principal by principalId. */
    public ShopeeApiResponse<GetPrincipalSalesPerformanceDetailResult>
            getPrincipalSalesPerformanceDetail(
                    GetPrincipalSalesPerformanceDetailRequest request, long principalId) {
        return getPrincipalSalesPerformanceDetail(
                request, client.registry().target(principalId));
    }

    /** Get the principal's overall sales performance; principal by alias. */
    public ShopeeApiResponse<GetPrincipalSalesPerformanceDetailResult>
            getPrincipalSalesPerformanceDetail(
                    GetPrincipalSalesPerformanceDetailRequest request, String principalAlias) {
        return getPrincipalSalesPerformanceDetail(
                request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetPrincipalSalesPerformanceDetailResult>
            getPrincipalSalesPerformanceDetail(
                    GetPrincipalSalesPerformanceDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_PRINCIPAL_SALES,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GetPrincipalSalesPerformanceDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_shop_affiliate_performance
    // ------------------------------------------------------------------

    /** Get the per-shop affiliate performance (explicit token). */
    public ShopeeApiResponse<GetShopAffiliatePerformanceResult> getShopAffiliatePerformance(
            GetShopAffiliatePerformanceRequest request, long principalId,
            String accessToken) {
        return getShopAffiliatePerformance(request,
                ShopTarget.of(principalId, accessToken));
    }

    /** Get the per-shop affiliate performance; principal by principalId. */
    public ShopeeApiResponse<GetShopAffiliatePerformanceResult> getShopAffiliatePerformance(
            GetShopAffiliatePerformanceRequest request, long principalId) {
        return getShopAffiliatePerformance(request, client.registry().target(principalId));
    }

    /** Get the per-shop affiliate performance; principal by alias. */
    public ShopeeApiResponse<GetShopAffiliatePerformanceResult> getShopAffiliatePerformance(
            GetShopAffiliatePerformanceRequest request, String principalAlias) {
        return getShopAffiliatePerformance(request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetShopAffiliatePerformanceResult> getShopAffiliatePerformance(
            GetShopAffiliatePerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SHOP_AFFILIATE,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetShopAffiliatePerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_principal_affiliate_performance
    // ------------------------------------------------------------------

    /** Get the principal's overall affiliate performance (explicit token). */
    public ShopeeApiResponse<GetPrincipalAffiliatePerformanceResult>
            getPrincipalAffiliatePerformance(
                    GetPrincipalAffiliatePerformanceRequest request, long principalId,
                    String accessToken) {
        return getPrincipalAffiliatePerformance(
                request, ShopTarget.of(principalId, accessToken));
    }

    /** Get the principal's overall affiliate performance; principal by principalId. */
    public ShopeeApiResponse<GetPrincipalAffiliatePerformanceResult>
            getPrincipalAffiliatePerformance(
                    GetPrincipalAffiliatePerformanceRequest request, long principalId) {
        return getPrincipalAffiliatePerformance(
                request, client.registry().target(principalId));
    }

    /** Get the principal's overall affiliate performance; principal by alias. */
    public ShopeeApiResponse<GetPrincipalAffiliatePerformanceResult>
            getPrincipalAffiliatePerformance(
                    GetPrincipalAffiliatePerformanceRequest request, String principalAlias) {
        return getPrincipalAffiliatePerformance(
                request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetPrincipalAffiliatePerformanceResult>
            getPrincipalAffiliatePerformance(
                    GetPrincipalAffiliatePerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_PRINCIPAL_AFFILIATE,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GetPrincipalAffiliatePerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_content_affiliate_performance
    // ------------------------------------------------------------------

    /** Get the affiliate performance of specific content items (explicit token). */
    public ShopeeApiResponse<GetContentAffiliatePerformanceResult>
            getContentAffiliatePerformance(
                    GetContentAffiliatePerformanceRequest request, long principalId,
                    String accessToken) {
        return getContentAffiliatePerformance(
                request, ShopTarget.of(principalId, accessToken));
    }

    /** Get the content affiliate performance; principal by principalId. */
    public ShopeeApiResponse<GetContentAffiliatePerformanceResult>
            getContentAffiliatePerformance(
                    GetContentAffiliatePerformanceRequest request, long principalId) {
        return getContentAffiliatePerformance(
                request, client.registry().target(principalId));
    }

    /** Get the content affiliate performance; principal by alias. */
    public ShopeeApiResponse<GetContentAffiliatePerformanceResult>
            getContentAffiliatePerformance(
                    GetContentAffiliatePerformanceRequest request, String principalAlias) {
        return getContentAffiliatePerformance(
                request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetContentAffiliatePerformanceResult>
            getContentAffiliatePerformance(
                    GetContentAffiliatePerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CONTENT_AFFILIATE,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetContentAffiliatePerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_shop_livestream_performance
    // ------------------------------------------------------------------

    /** Get the per-shop livestream performance (explicit token). */
    public ShopeeApiResponse<GetShopLivestreamPerformanceResult> getShopLivestreamPerformance(
            GetShopLivestreamPerformanceRequest request, long principalId,
            String accessToken) {
        return getShopLivestreamPerformance(request,
                ShopTarget.of(principalId, accessToken));
    }

    /** Get the per-shop livestream performance; principal by principalId. */
    public ShopeeApiResponse<GetShopLivestreamPerformanceResult> getShopLivestreamPerformance(
            GetShopLivestreamPerformanceRequest request, long principalId) {
        return getShopLivestreamPerformance(request, client.registry().target(principalId));
    }

    /** Get the per-shop livestream performance; principal by alias. */
    public ShopeeApiResponse<GetShopLivestreamPerformanceResult> getShopLivestreamPerformance(
            GetShopLivestreamPerformanceRequest request, String principalAlias) {
        return getShopLivestreamPerformance(request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetShopLivestreamPerformanceResult> getShopLivestreamPerformance(
            GetShopLivestreamPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SHOP_LIVESTREAM,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetShopLivestreamPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_principal_livestream_performance
    // ------------------------------------------------------------------

    /** Get the principal's overall livestream performance (explicit token). */
    public ShopeeApiResponse<GetPrincipalLivestreamPerformanceResult>
            getPrincipalLivestreamPerformance(
                    GetPrincipalLivestreamPerformanceRequest request, long principalId,
                    String accessToken) {
        return getPrincipalLivestreamPerformance(
                request, ShopTarget.of(principalId, accessToken));
    }

    /** Get the principal's overall livestream performance; principal by principalId. */
    public ShopeeApiResponse<GetPrincipalLivestreamPerformanceResult>
            getPrincipalLivestreamPerformance(
                    GetPrincipalLivestreamPerformanceRequest request, long principalId) {
        return getPrincipalLivestreamPerformance(
                request, client.registry().target(principalId));
    }

    /** Get the principal's overall livestream performance; principal by alias. */
    public ShopeeApiResponse<GetPrincipalLivestreamPerformanceResult>
            getPrincipalLivestreamPerformance(
                    GetPrincipalLivestreamPerformanceRequest request, String principalAlias) {
        return getPrincipalLivestreamPerformance(
                request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetPrincipalLivestreamPerformanceResult>
            getPrincipalLivestreamPerformance(
                    GetPrincipalLivestreamPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_PRINCIPAL_LIVESTREAM,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                GetPrincipalLivestreamPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_session_livestream_performance
    // ------------------------------------------------------------------

    /** Get the livestream performance of specific sessions (explicit token). */
    public ShopeeApiResponse<GetSessionLivestreamPerformanceResult>
            getSessionLivestreamPerformance(
                    GetSessionLivestreamPerformanceRequest request, long principalId,
                    String accessToken) {
        return getSessionLivestreamPerformance(
                request, ShopTarget.of(principalId, accessToken));
    }

    /** Get the session livestream performance; principal by principalId. */
    public ShopeeApiResponse<GetSessionLivestreamPerformanceResult>
            getSessionLivestreamPerformance(
                    GetSessionLivestreamPerformanceRequest request, long principalId) {
        return getSessionLivestreamPerformance(
                request, client.registry().target(principalId));
    }

    /** Get the session livestream performance; principal by alias. */
    public ShopeeApiResponse<GetSessionLivestreamPerformanceResult>
            getSessionLivestreamPerformance(
                    GetSessionLivestreamPerformanceRequest request, String principalAlias) {
        return getSessionLivestreamPerformance(
                request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetSessionLivestreamPerformanceResult>
            getSessionLivestreamPerformance(
                    GetSessionLivestreamPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SESSION_LIVESTREAM,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetSessionLivestreamPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_shop_video_performance
    // ------------------------------------------------------------------

    /** Get the per-shop video performance (explicit token). */
    public ShopeeApiResponse<GetShopVideoPerformanceResult> getShopVideoPerformance(
            GetShopVideoPerformanceRequest request, long principalId, String accessToken) {
        return getShopVideoPerformance(request, ShopTarget.of(principalId, accessToken));
    }

    /** Get the per-shop video performance; principal by principalId. */
    public ShopeeApiResponse<GetShopVideoPerformanceResult> getShopVideoPerformance(
            GetShopVideoPerformanceRequest request, long principalId) {
        return getShopVideoPerformance(request, client.registry().target(principalId));
    }

    /** Get the per-shop video performance; principal by alias. */
    public ShopeeApiResponse<GetShopVideoPerformanceResult> getShopVideoPerformance(
            GetShopVideoPerformanceRequest request, String principalAlias) {
        return getShopVideoPerformance(request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetShopVideoPerformanceResult> getShopVideoPerformance(
            GetShopVideoPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SHOP_VIDEO,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetShopVideoPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_principal_video_performance
    // ------------------------------------------------------------------

    /** Get the principal's overall video performance (explicit token). */
    public ShopeeApiResponse<GetPrincipalVideoPerformanceResult> getPrincipalVideoPerformance(
            GetPrincipalVideoPerformanceRequest request, long principalId,
            String accessToken) {
        return getPrincipalVideoPerformance(request,
                ShopTarget.of(principalId, accessToken));
    }

    /** Get the principal's overall video performance; principal by principalId. */
    public ShopeeApiResponse<GetPrincipalVideoPerformanceResult> getPrincipalVideoPerformance(
            GetPrincipalVideoPerformanceRequest request, long principalId) {
        return getPrincipalVideoPerformance(request, client.registry().target(principalId));
    }

    /** Get the principal's overall video performance; principal by alias. */
    public ShopeeApiResponse<GetPrincipalVideoPerformanceResult> getPrincipalVideoPerformance(
            GetPrincipalVideoPerformanceRequest request, String principalAlias) {
        return getPrincipalVideoPerformance(request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetPrincipalVideoPerformanceResult> getPrincipalVideoPerformance(
            GetPrincipalVideoPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_PRINCIPAL_VIDEO,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetPrincipalVideoPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.principal.get_clip_video_performance
    // ------------------------------------------------------------------

    /** Get the performance of specific video clips (explicit token). */
    public ShopeeApiResponse<GetClipVideoPerformanceResult> getClipVideoPerformance(
            GetClipVideoPerformanceRequest request, long principalId, String accessToken) {
        return getClipVideoPerformance(request, ShopTarget.of(principalId, accessToken));
    }

    /** Get the clip video performance; principal by principalId. */
    public ShopeeApiResponse<GetClipVideoPerformanceResult> getClipVideoPerformance(
            GetClipVideoPerformanceRequest request, long principalId) {
        return getClipVideoPerformance(request, client.registry().target(principalId));
    }

    /** Get the clip video performance; principal by alias. */
    public ShopeeApiResponse<GetClipVideoPerformanceResult> getClipVideoPerformance(
            GetClipVideoPerformanceRequest request, String principalAlias) {
        return getClipVideoPerformance(request, client.registry().target(principalAlias));
    }

    private ShopeeApiResponse<GetClipVideoPerformanceResult> getClipVideoPerformance(
            GetClipVideoPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CLIP_VIDEO,
                ApiType.PRINCIPAL, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetClipVideoPerformanceResult.class);
    }
}