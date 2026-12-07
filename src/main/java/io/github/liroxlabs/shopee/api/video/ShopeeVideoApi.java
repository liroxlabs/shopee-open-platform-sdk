package io.github.liroxlabs.shopee.api.video;

import io.github.liroxlabs.shopee.api.video.model.request.DeleteVideoRequest;
import io.github.liroxlabs.shopee.api.video.model.request.EditVideoInfoRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetCoverListRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetMetricTrendRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetOverviewPerformanceRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetProductPerformanceListRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailAudienceDistributionRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailMetricTrendRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailPerformanceRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailProductPerformanceRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoDetailRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoListRequest;
import io.github.liroxlabs.shopee.api.video.model.request.GetVideoPerformanceListRequest;
import io.github.liroxlabs.shopee.api.video.model.request.PostVideoRequest;
import io.github.liroxlabs.shopee.api.video.model.response.DeleteVideoResult;
import io.github.liroxlabs.shopee.api.video.model.response.EditVideoInfoResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetCoverListResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetMetricTrendResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetOverviewPerformanceResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetProductPerformanceListResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailAudienceDistributionResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailMetricTrendResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailPerformanceResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailProductPerformanceResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoDetailResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoListResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetVideoPerformanceListResult;
import io.github.liroxlabs.shopee.api.video.model.response.GetUserDemographicsResult;
import io.github.liroxlabs.shopee.api.video.model.response.PostVideoResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.video.*} (Video) endpoints of the Shopee Open
 * Platform: Shopee Video management (list / detail / edit / post / delete)
 * and video performance analytics.
 *
 * <p>These endpoints are <b>user</b> scoped: the common parameters carry a
 * {@code user_id} (the Shopee Video account) instead of a shop id.
 *
 * <p>Every method is available in three overloads:
 * <ol>
 *   <li>{@code (…, long userId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long userId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String userAlias)} - account resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 15 endpoints:
 * <ul>
 *   <li>{@code v2.video.get_cover_list}</li>
 *   <li>{@code v2.video.edit_video_info}</li>
 *   <li>{@code v2.video.post_video}</li>
 *   <li>{@code v2.video.get_video_list}</li>
 *   <li>{@code v2.video.get_video_detail}</li>
 *   <li>{@code v2.video.delete_video}</li>
 *   <li>{@code v2.video.get_overview_performance}</li>
 *   <li>{@code v2.video.get_metric_trend}</li>
 *   <li>{@code v2.video.get_user_demographics}</li>
 *   <li>{@code v2.video.get_video_performance_list}</li>
 *   <li>{@code v2.video.get_prodcut_performance_list}</li>
 *   <li>{@code v2.video.get_video_detail_performance}</li>
 *   <li>{@code v2.video.get_video_detail_metric_trend}</li>
 *   <li>{@code v2.video.get_video_detail_audience_distribution}</li>
 *   <li>{@code v2.video.get_video_detail_product_performance}</li>
 * </ul>
 */
public class ShopeeVideoApi {

    private static final String PATH_DELETE = "/api/v2/video/delete_video";
    private static final String PATH_EDIT = "/api/v2/video/edit_video_info";
    private static final String PATH_GET_COVER_LIST = "/api/v2/video/get_cover_list";
    private static final String PATH_GET_METRIC_TREND = "/api/v2/video/get_metric_trend";
    private static final String PATH_GET_OVERVIEW_PERFORMANCE =
            "/api/v2/video/get_overview_performance";
    private static final String PATH_GET_PRODUCT_PERFORMANCE_LIST =
            "/api/v2/video/get_prodcut_performance_list";
    private static final String PATH_GET_USER_DEMOGRAPHICS =
            "/api/v2/video/get_user_demographics";
    private static final String PATH_GET_VIDEO_DETAIL = "/api/v2/video/get_video_detail";
    private static final String PATH_GET_VIDEO_DETAIL_AUDIENCE =
            "/api/v2/video/get_video_detail_audience_distribution";
    private static final String PATH_GET_VIDEO_DETAIL_METRIC_TREND =
            "/api/v2/video/get_video_detail_metric_trend";
    private static final String PATH_GET_VIDEO_DETAIL_PERFORMANCE =
            "/api/v2/video/get_video_detail_performance";
    private static final String PATH_GET_VIDEO_DETAIL_PRODUCT_PERFORMANCE =
            "/api/v2/video/get_video_detail_product_performance";
    private static final String PATH_GET_VIDEO_LIST = "/api/v2/video/get_video_list";
    private static final String PATH_GET_VIDEO_PERFORMANCE_LIST =
            "/api/v2/video/get_video_performance_list";
    private static final String PATH_POST = "/api/v2/video/post_video";

    private final ShopeeClient client;

    public ShopeeVideoApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.video.get_cover_list
    // ------------------------------------------------------------------

    /** Get the cover image urls of an uploaded video (explicit token). */
    public ShopeeApiResponse<GetCoverListResult> getCoverList(GetCoverListRequest request,
                                                              long userId, String accessToken) {
        return getCoverList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the cover image urls; account resolved by userId. */
    public ShopeeApiResponse<GetCoverListResult> getCoverList(GetCoverListRequest request,
                                                              long userId) {
        return getCoverList(request, client.registry().target(userId));
    }

    /** Get the cover image urls; account resolved by alias. */
    public ShopeeApiResponse<GetCoverListResult> getCoverList(GetCoverListRequest request,
                                                              String userAlias) {
        return getCoverList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetCoverListResult> getCoverList(GetCoverListRequest request,
                                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_COVER_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetCoverListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.edit_video_info
    // ------------------------------------------------------------------

    /** Edit the info of uploaded videos (explicit token). */
    public ShopeeApiResponse<EditVideoInfoResult> editVideoInfo(EditVideoInfoRequest request,
                                                                long userId,
                                                                String accessToken) {
        return editVideoInfo(request, ShopTarget.of(userId, accessToken));
    }

    /** Edit the info of uploaded videos; account by userId. */
    public ShopeeApiResponse<EditVideoInfoResult> editVideoInfo(EditVideoInfoRequest request,
                                                                long userId) {
        return editVideoInfo(request, client.registry().target(userId));
    }

    /** Edit the info of uploaded videos; account by alias. */
    public ShopeeApiResponse<EditVideoInfoResult> editVideoInfo(EditVideoInfoRequest request,
                                                                String userAlias) {
        return editVideoInfo(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<EditVideoInfoResult> editVideoInfo(EditVideoInfoRequest request,
                                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_EDIT,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, EditVideoInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.post_video
    // ------------------------------------------------------------------

    /** Post uploaded videos to Shopee Video (explicit token). */
    public ShopeeApiResponse<PostVideoResult> postVideo(PostVideoRequest request,
                                                        long userId, String accessToken) {
        return postVideo(request, ShopTarget.of(userId, accessToken));
    }

    /** Post uploaded videos to Shopee Video; account by userId. */
    public ShopeeApiResponse<PostVideoResult> postVideo(PostVideoRequest request,
                                                        long userId) {
        return postVideo(request, client.registry().target(userId));
    }

    /** Post uploaded videos to Shopee Video; account by alias. */
    public ShopeeApiResponse<PostVideoResult> postVideo(PostVideoRequest request,
                                                        String userAlias) {
        return postVideo(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<PostVideoResult> postVideo(PostVideoRequest request,
                                                         ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_POST,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, PostVideoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_video_list
    // ------------------------------------------------------------------

    /** Get the uploaded videos (explicit token). */
    public ShopeeApiResponse<GetVideoListResult> getVideoList(GetVideoListRequest request,
                                                              long userId, String accessToken) {
        return getVideoList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the uploaded videos; account by userId. */
    public ShopeeApiResponse<GetVideoListResult> getVideoList(GetVideoListRequest request,
                                                              long userId) {
        return getVideoList(request, client.registry().target(userId));
    }

    /** Get the uploaded videos; account by alias. */
    public ShopeeApiResponse<GetVideoListResult> getVideoList(GetVideoListRequest request,
                                                              String userAlias) {
        return getVideoList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetVideoListResult> getVideoList(GetVideoListRequest request,
                                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VIDEO_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVideoListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_video_detail
    // ------------------------------------------------------------------

    /** Get the detail of one video (explicit token). */
    public ShopeeApiResponse<GetVideoDetailResult> getVideoDetail(
            GetVideoDetailRequest request, long userId, String accessToken) {
        return getVideoDetail(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the detail of one video; account by userId. */
    public ShopeeApiResponse<GetVideoDetailResult> getVideoDetail(
            GetVideoDetailRequest request, long userId) {
        return getVideoDetail(request, client.registry().target(userId));
    }

    /** Get the detail of one video; account by alias. */
    public ShopeeApiResponse<GetVideoDetailResult> getVideoDetail(
            GetVideoDetailRequest request, String userAlias) {
        return getVideoDetail(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetVideoDetailResult> getVideoDetail(
            GetVideoDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VIDEO_DETAIL,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVideoDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.delete_video
    // ------------------------------------------------------------------

    /** Delete uploaded videos (explicit token). */
    public ShopeeApiResponse<DeleteVideoResult> deleteVideo(DeleteVideoRequest request,
                                                            long userId, String accessToken) {
        return deleteVideo(request, ShopTarget.of(userId, accessToken));
    }

    /** Delete uploaded videos; account by userId. */
    public ShopeeApiResponse<DeleteVideoResult> deleteVideo(DeleteVideoRequest request,
                                                            long userId) {
        return deleteVideo(request, client.registry().target(userId));
    }

    /** Delete uploaded videos; account by alias. */
    public ShopeeApiResponse<DeleteVideoResult> deleteVideo(DeleteVideoRequest request,
                                                            String userAlias) {
        return deleteVideo(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<DeleteVideoResult> deleteVideo(DeleteVideoRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DeleteVideoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_overview_performance
    // ------------------------------------------------------------------

    /** Get the overall video performance of a period (explicit token). */
    public ShopeeApiResponse<GetOverviewPerformanceResult> getOverviewPerformance(
            GetOverviewPerformanceRequest request, long userId, String accessToken) {
        return getOverviewPerformance(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the overall video performance; account by userId. */
    public ShopeeApiResponse<GetOverviewPerformanceResult> getOverviewPerformance(
            GetOverviewPerformanceRequest request, long userId) {
        return getOverviewPerformance(request, client.registry().target(userId));
    }

    /** Get the overall video performance; account by alias. */
    public ShopeeApiResponse<GetOverviewPerformanceResult> getOverviewPerformance(
            GetOverviewPerformanceRequest request, String userAlias) {
        return getOverviewPerformance(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetOverviewPerformanceResult> getOverviewPerformance(
            GetOverviewPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_OVERVIEW_PERFORMANCE,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetOverviewPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_metric_trend
    // ------------------------------------------------------------------

    /** Get the trend of the total video metrics (explicit token). */
    public ShopeeApiResponse<GetMetricTrendResult> getMetricTrend(GetMetricTrendRequest request,
                                                                  long userId,
                                                                  String accessToken) {
        return getMetricTrend(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the trend of the total video metrics; account by userId. */
    public ShopeeApiResponse<GetMetricTrendResult> getMetricTrend(GetMetricTrendRequest request,
                                                                  long userId) {
        return getMetricTrend(request, client.registry().target(userId));
    }

    /** Get the trend of the total video metrics; account by alias. */
    public ShopeeApiResponse<GetMetricTrendResult> getMetricTrend(GetMetricTrendRequest request,
                                                                  String userAlias) {
        return getMetricTrend(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetMetricTrendResult> getMetricTrend(GetMetricTrendRequest request,
                                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_METRIC_TREND,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetMetricTrendResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_user_demographics (no business parameters)
    // ------------------------------------------------------------------

    /**
     * Get the audience demographics of the profile (explicit token).
     * The endpoint takes no business parameters.
     */
    public ShopeeApiResponse<GetUserDemographicsResult> getUserDemographics(
            long userId, String accessToken) {
        return getUserDemographics(ShopTarget.of(userId, accessToken));
    }

    /** Get the audience demographics; account resolved by userId. */
    public ShopeeApiResponse<GetUserDemographicsResult> getUserDemographics(long userId) {
        return getUserDemographics(client.registry().target(userId));
    }

    /** Get the audience demographics; account resolved by alias. */
    public ShopeeApiResponse<GetUserDemographicsResult> getUserDemographics(String userAlias) {
        return getUserDemographics(client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetUserDemographicsResult> getUserDemographics(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_USER_DEMOGRAPHICS,
                ApiType.USER, target.getScopeId(), null);
        return client.execute(target, apiRequest, GetUserDemographicsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_video_performance_list
    // ------------------------------------------------------------------

    /** Get the performance list of the posted videos (explicit token). */
    public ShopeeApiResponse<GetVideoPerformanceListResult> getVideoPerformanceList(
            GetVideoPerformanceListRequest request, long userId, String accessToken) {
        return getVideoPerformanceList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the performance list of the posted videos; account by userId. */
    public ShopeeApiResponse<GetVideoPerformanceListResult> getVideoPerformanceList(
            GetVideoPerformanceListRequest request, long userId) {
        return getVideoPerformanceList(request, client.registry().target(userId));
    }

    /** Get the performance list of the posted videos; account by alias. */
    public ShopeeApiResponse<GetVideoPerformanceListResult> getVideoPerformanceList(
            GetVideoPerformanceListRequest request, String userAlias) {
        return getVideoPerformanceList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetVideoPerformanceListResult> getVideoPerformanceList(
            GetVideoPerformanceListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VIDEO_PERFORMANCE_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVideoPerformanceListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_prodcut_performance_list (sic - official name)
    // ------------------------------------------------------------------

    /** Get the product performance list of a period (explicit token). */
    public ShopeeApiResponse<GetProductPerformanceListResult> getProdcutPerformanceList(
            GetProductPerformanceListRequest request, long userId, String accessToken) {
        return getProdcutPerformanceList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the product performance list; account by userId. */
    public ShopeeApiResponse<GetProductPerformanceListResult> getProdcutPerformanceList(
            GetProductPerformanceListRequest request, long userId) {
        return getProdcutPerformanceList(request, client.registry().target(userId));
    }

    /** Get the product performance list; account by alias. */
    public ShopeeApiResponse<GetProductPerformanceListResult> getProdcutPerformanceList(
            GetProductPerformanceListRequest request, String userAlias) {
        return getProdcutPerformanceList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetProductPerformanceListResult> getProdcutPerformanceList(
            GetProductPerformanceListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PRODUCT_PERFORMANCE_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetProductPerformanceListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_video_detail_performance
    // ------------------------------------------------------------------

    /** Get the overall performance of one posted video (explicit token). */
    public ShopeeApiResponse<GetVideoDetailPerformanceResult> getVideoDetailPerformance(
            GetVideoDetailPerformanceRequest request, long userId, String accessToken) {
        return getVideoDetailPerformance(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the overall performance of one posted video; account by userId. */
    public ShopeeApiResponse<GetVideoDetailPerformanceResult> getVideoDetailPerformance(
            GetVideoDetailPerformanceRequest request, long userId) {
        return getVideoDetailPerformance(request, client.registry().target(userId));
    }

    /** Get the overall performance of one posted video; account by alias. */
    public ShopeeApiResponse<GetVideoDetailPerformanceResult> getVideoDetailPerformance(
            GetVideoDetailPerformanceRequest request, String userAlias) {
        return getVideoDetailPerformance(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetVideoDetailPerformanceResult> getVideoDetailPerformance(
            GetVideoDetailPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VIDEO_DETAIL_PERFORMANCE,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVideoDetailPerformanceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_video_detail_metric_trend
    // ------------------------------------------------------------------

    /** Get the daily trend of one metric of a posted video (explicit token). */
    public ShopeeApiResponse<GetVideoDetailMetricTrendResult> getVideoDetailMetricTrend(
            GetVideoDetailMetricTrendRequest request, long userId, String accessToken) {
        return getVideoDetailMetricTrend(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the metric trend of a posted video; account by userId. */
    public ShopeeApiResponse<GetVideoDetailMetricTrendResult> getVideoDetailMetricTrend(
            GetVideoDetailMetricTrendRequest request, long userId) {
        return getVideoDetailMetricTrend(request, client.registry().target(userId));
    }

    /** Get the metric trend of a posted video; account by alias. */
    public ShopeeApiResponse<GetVideoDetailMetricTrendResult> getVideoDetailMetricTrend(
            GetVideoDetailMetricTrendRequest request, String userAlias) {
        return getVideoDetailMetricTrend(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetVideoDetailMetricTrendResult> getVideoDetailMetricTrend(
            GetVideoDetailMetricTrendRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VIDEO_DETAIL_METRIC_TREND,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVideoDetailMetricTrendResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_video_detail_audience_distribution
    // ------------------------------------------------------------------

    /** Get the audience distribution of one posted video (explicit token). */
    public ShopeeApiResponse<GetVideoDetailAudienceDistributionResult>
            getVideoDetailAudienceDistribution(
                    GetVideoDetailAudienceDistributionRequest request,
                    long userId, String accessToken) {
        return getVideoDetailAudienceDistribution(
                request, ShopTarget.of(userId, accessToken));
    }

    /** Get the audience distribution of one posted video; account by userId. */
    public ShopeeApiResponse<GetVideoDetailAudienceDistributionResult>
            getVideoDetailAudienceDistribution(
                    GetVideoDetailAudienceDistributionRequest request, long userId) {
        return getVideoDetailAudienceDistribution(request, client.registry().target(userId));
    }

    /** Get the audience distribution of one posted video; account by alias. */
    public ShopeeApiResponse<GetVideoDetailAudienceDistributionResult>
            getVideoDetailAudienceDistribution(
                    GetVideoDetailAudienceDistributionRequest request, String userAlias) {
        return getVideoDetailAudienceDistribution(
                request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetVideoDetailAudienceDistributionResult>
            getVideoDetailAudienceDistribution(
                    GetVideoDetailAudienceDistributionRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_VIDEO_DETAIL_AUDIENCE,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetVideoDetailAudienceDistributionResult.class);
    }

    // ------------------------------------------------------------------
    // v2.video.get_video_detail_product_performance
    // ------------------------------------------------------------------

    /** Get the product performance of one posted video (explicit token). */
    public ShopeeApiResponse<GetVideoDetailProductPerformanceResult>
            getVideoDetailProductPerformance(
                    GetVideoDetailProductPerformanceRequest request,
                    long userId, String accessToken) {
        return getVideoDetailProductPerformance(
                request, ShopTarget.of(userId, accessToken));
    }

    /** Get the product performance of one posted video; account by userId. */
    public ShopeeApiResponse<GetVideoDetailProductPerformanceResult>
            getVideoDetailProductPerformance(
                    GetVideoDetailProductPerformanceRequest request, long userId) {
        return getVideoDetailProductPerformance(request, client.registry().target(userId));
    }

    /** Get the product performance of one posted video; account by alias. */
    public ShopeeApiResponse<GetVideoDetailProductPerformanceResult>
            getVideoDetailProductPerformance(
                    GetVideoDetailProductPerformanceRequest request, String userAlias) {
        return getVideoDetailProductPerformance(
                request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetVideoDetailProductPerformanceResult>
            getVideoDetailProductPerformance(
                    GetVideoDetailProductPerformanceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_VIDEO_DETAIL_PRODUCT_PERFORMANCE,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetVideoDetailProductPerformanceResult.class);
    }
}