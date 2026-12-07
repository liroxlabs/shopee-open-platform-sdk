package io.github.liroxlabs.shopee.api.accounthealth;

import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetLateOrdersRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetListingsWithIssuesRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetMetricSourceDetailRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetPenaltyPointHistoryRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.request.GetPunishmentHistoryRequest;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetLateOrdersResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetListingsWithIssuesResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetMetricSourceDetailResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetPenaltyPointHistoryResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetPunishmentHistoryResult;
import io.github.liroxlabs.shopee.api.accounthealth.model.response.GetShopPerformanceResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.account_health.*} (Account Health) endpoints
 * of the Shopee Open Platform.
 *
 * <p>Every method is available in three overloads:
 * <ol>
 *   <li>{@code (…, long shopId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long shopId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String shopAlias)} - shop resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 6 endpoints:
 * <ul>
 *   <li>{@code v2.account_health.get_shop_performance}</li>
 *   <li>{@code v2.account_health.get_metric_source_detail}</li>
 *   <li>{@code v2.account_health.get_penalty_point_history}</li>
 *   <li>{@code v2.account_health.get_punishment_history}</li>
 *   <li>{@code v2.account_health.get_listings_with_issues}</li>
 *   <li>{@code v2.account_health.get_late_orders}</li>
 * </ul>
 */
public class ShopeeAccountHealthApi {

    private static final String PATH_GET_SHOP_PERFORMANCE =
            "/api/v2/account_health/get_shop_performance";
    private static final String PATH_GET_METRIC_SOURCE_DETAIL =
            "/api/v2/account_health/get_metric_source_detail";
    private static final String PATH_GET_PENALTY_POINT_HISTORY =
            "/api/v2/account_health/get_penalty_point_history";
    private static final String PATH_GET_PUNISHMENT_HISTORY =
            "/api/v2/account_health/get_punishment_history";
    private static final String PATH_GET_LISTINGS_WITH_ISSUES =
            "/api/v2/account_health/get_listings_with_issues";
    private static final String PATH_GET_LATE_ORDERS =
            "/api/v2/account_health/get_late_orders";

    private final ShopeeClient client;

    public ShopeeAccountHealthApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.account_health.get_shop_performance
    // ------------------------------------------------------------------

    /** Get the overall shop performance (explicit access token). */
    public ShopeeApiResponse<GetShopPerformanceResult> getShopPerformance(
            long shopId, String accessToken) {
        return getShopPerformance(ShopTarget.of(shopId, accessToken));
    }

    /** Get the overall shop performance; shop resolved by shopId. */
    public ShopeeApiResponse<GetShopPerformanceResult> getShopPerformance(
            long shopId) {
        return getShopPerformance(client.registry().target(shopId));
    }

    /** Get the overall shop performance; shop resolved by alias. */
    public ShopeeApiResponse<GetShopPerformanceResult> getShopPerformance(
            String shopAlias) {
        return getShopPerformance(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopPerformanceResult> getShopPerformance(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_SHOP_PERFORMANCE).apiType(ApiType.SHOP)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .build();
        return client.execute(target, apiRequest, GetShopPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.account_health.get_metric_source_detail
    // ------------------------------------------------------------------

    /** Get the affected orders of a metric (explicit access token). */
    public ShopeeApiResponse<GetMetricSourceDetailResult> getMetricSourceDetail(
            GetMetricSourceDetailRequest request, long shopId, String accessToken) {
        return getMetricSourceDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the affected orders of a metric; shop resolved by shopId. */
    public ShopeeApiResponse<GetMetricSourceDetailResult> getMetricSourceDetail(
            GetMetricSourceDetailRequest request, long shopId) {
        return getMetricSourceDetail(request, client.registry().target(shopId));
    }

    /** Get the affected orders of a metric; shop resolved by alias. */
    public ShopeeApiResponse<GetMetricSourceDetailResult> getMetricSourceDetail(
            GetMetricSourceDetailRequest request, String shopAlias) {
        return getMetricSourceDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetMetricSourceDetailResult> getMetricSourceDetail(
            GetMetricSourceDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_METRIC_SOURCE_DETAIL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetMetricSourceDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.account_health.get_penalty_point_history
    // ------------------------------------------------------------------

    /** Get the penalty point history (explicit access token). */
    public ShopeeApiResponse<GetPenaltyPointHistoryResult> getPenaltyPointHistory(
            GetPenaltyPointHistoryRequest request, long shopId, String accessToken) {
        return getPenaltyPointHistory(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the penalty point history; shop resolved by shopId. */
    public ShopeeApiResponse<GetPenaltyPointHistoryResult> getPenaltyPointHistory(
            GetPenaltyPointHistoryRequest request, long shopId) {
        return getPenaltyPointHistory(request, client.registry().target(shopId));
    }

    /** Get the penalty point history; shop resolved by alias. */
    public ShopeeApiResponse<GetPenaltyPointHistoryResult> getPenaltyPointHistory(
            GetPenaltyPointHistoryRequest request, String shopAlias) {
        return getPenaltyPointHistory(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetPenaltyPointHistoryResult> getPenaltyPointHistory(
            GetPenaltyPointHistoryRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.get(PATH_GET_PENALTY_POINT_HISTORY,
                        ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetPenaltyPointHistoryResult.class);
    }

    // ------------------------------------------------------------------
    // v2.account_health.get_punishment_history
    // ------------------------------------------------------------------

    /** Get the punishment history (explicit access token). */
    public ShopeeApiResponse<GetPunishmentHistoryResult> getPunishmentHistory(
            GetPunishmentHistoryRequest request, long shopId, String accessToken) {
        return getPunishmentHistory(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the punishment history; shop resolved by shopId. */
    public ShopeeApiResponse<GetPunishmentHistoryResult> getPunishmentHistory(
            GetPunishmentHistoryRequest request, long shopId) {
        return getPunishmentHistory(request, client.registry().target(shopId));
    }

    /** Get the punishment history; shop resolved by alias. */
    public ShopeeApiResponse<GetPunishmentHistoryResult> getPunishmentHistory(
            GetPunishmentHistoryRequest request, String shopAlias) {
        return getPunishmentHistory(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetPunishmentHistoryResult> getPunishmentHistory(
            GetPunishmentHistoryRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PUNISHMENT_HISTORY,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetPunishmentHistoryResult.class);
    }

    // ------------------------------------------------------------------
    // v2.account_health.get_listings_with_issues
    // ------------------------------------------------------------------

    /** Get the listings with issues (explicit access token). */
    public ShopeeApiResponse<GetListingsWithIssuesResult> getListingsWithIssues(
            GetListingsWithIssuesRequest request, long shopId, String accessToken) {
        return getListingsWithIssues(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the listings with issues; shop resolved by shopId. */
    public ShopeeApiResponse<GetListingsWithIssuesResult> getListingsWithIssues(
            GetListingsWithIssuesRequest request, long shopId) {
        return getListingsWithIssues(request, client.registry().target(shopId));
    }

    /** Get the listings with issues; shop resolved by alias. */
    public ShopeeApiResponse<GetListingsWithIssuesResult> getListingsWithIssues(
            GetListingsWithIssuesRequest request, String shopAlias) {
        return getListingsWithIssues(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetListingsWithIssuesResult> getListingsWithIssues(
            GetListingsWithIssuesRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_LISTINGS_WITH_ISSUES,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetListingsWithIssuesResult.class);
    }

    // ------------------------------------------------------------------
    // v2.account_health.get_late_orders
    // ------------------------------------------------------------------

    /** Get the late orders (explicit access token). */
    public ShopeeApiResponse<GetLateOrdersResult> getLateOrders(
            GetLateOrdersRequest request, long shopId, String accessToken) {
        return getLateOrders(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the late orders; shop resolved by shopId. */
    public ShopeeApiResponse<GetLateOrdersResult> getLateOrders(
            GetLateOrdersRequest request, long shopId) {
        return getLateOrders(request, client.registry().target(shopId));
    }

    /** Get the late orders; shop resolved by alias. */
    public ShopeeApiResponse<GetLateOrdersResult> getLateOrders(
            GetLateOrdersRequest request, String shopAlias) {
        return getLateOrders(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetLateOrdersResult> getLateOrders(
            GetLateOrdersRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_LATE_ORDERS,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetLateOrdersResult.class);
    }
}