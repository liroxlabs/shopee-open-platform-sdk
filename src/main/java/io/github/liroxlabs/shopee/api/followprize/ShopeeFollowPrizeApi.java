package io.github.liroxlabs.shopee.api.followprize;

import io.github.liroxlabs.shopee.api.followprize.model.request.AddFollowPrizeRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.DeleteFollowPrizeRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.EndFollowPrizeRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.GetFollowPrizeDetailRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.GetFollowPrizeListRequest;
import io.github.liroxlabs.shopee.api.followprize.model.request.UpdateFollowPrizeRequest;
import io.github.liroxlabs.shopee.api.followprize.model.response.AddFollowPrizeResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.DeleteFollowPrizeResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.EndFollowPrizeResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.GetFollowPrizeDetailResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.GetFollowPrizeListResult;
import io.github.liroxlabs.shopee.api.followprize.model.response.UpdateFollowPrizeResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.follow_prize.*} (Follow Prize) endpoints of the
 * Shopee Open Platform: create, update, end, delete and query follow prize
 * campaigns (rewards granted to new followers).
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
 *   <li>{@code v2.follow_prize.add_follow_prize}</li>
 *   <li>{@code v2.follow_prize.delete_follow_prize}</li>
 *   <li>{@code v2.follow_prize.end_follow_prize}</li>
 *   <li>{@code v2.follow_prize.update_follow_prize}</li>
 *   <li>{@code v2.follow_prize.get_follow_prize_detail}</li>
 *   <li>{@code v2.follow_prize.get_follow_prize_list}</li>
 * </ul>
 */
public class ShopeeFollowPrizeApi {

    private static final String PATH_ADD = "/api/v2/follow_prize/add_follow_prize";
    private static final String PATH_DELETE = "/api/v2/follow_prize/delete_follow_prize";
    private static final String PATH_END = "/api/v2/follow_prize/end_follow_prize";
    private static final String PATH_GET_DETAIL =
            "/api/v2/follow_prize/get_follow_prize_detail";
    private static final String PATH_GET_LIST = "/api/v2/follow_prize/get_follow_prize_list";
    private static final String PATH_UPDATE = "/api/v2/follow_prize/update_follow_prize";

    private final ShopeeClient client;

    public ShopeeFollowPrizeApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.follow_prize.add_follow_prize
    // ------------------------------------------------------------------

    /** Create a follow prize (explicit token). */
    public ShopeeApiResponse<AddFollowPrizeResult> addFollowPrize(AddFollowPrizeRequest request,
                                                                  long shopId, String accessToken) {
        return addFollowPrize(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a follow prize; shop resolved by shopId. */
    public ShopeeApiResponse<AddFollowPrizeResult> addFollowPrize(AddFollowPrizeRequest request,
                                                                  long shopId) {
        return addFollowPrize(request, client.registry().target(shopId));
    }

    /** Create a follow prize; shop resolved by alias. */
    public ShopeeApiResponse<AddFollowPrizeResult> addFollowPrize(AddFollowPrizeRequest request,
                                                                  String shopAlias) {
        return addFollowPrize(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddFollowPrizeResult> addFollowPrize(
            AddFollowPrizeRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddFollowPrizeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.follow_prize.delete_follow_prize
    // ------------------------------------------------------------------

    /** Delete a follow prize (explicit token). */
    public ShopeeApiResponse<DeleteFollowPrizeResult> deleteFollowPrize(
            DeleteFollowPrizeRequest request, long shopId, String accessToken) {
        return deleteFollowPrize(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a follow prize; shop resolved by shopId. */
    public ShopeeApiResponse<DeleteFollowPrizeResult> deleteFollowPrize(
            DeleteFollowPrizeRequest request, long shopId) {
        return deleteFollowPrize(request, client.registry().target(shopId));
    }

    /** Delete a follow prize; shop resolved by alias. */
    public ShopeeApiResponse<DeleteFollowPrizeResult> deleteFollowPrize(
            DeleteFollowPrizeRequest request, String shopAlias) {
        return deleteFollowPrize(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DeleteFollowPrizeResult> deleteFollowPrize(
            DeleteFollowPrizeRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DeleteFollowPrizeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.follow_prize.end_follow_prize
    // ------------------------------------------------------------------

    /** End an ongoing follow prize (explicit token). */
    public ShopeeApiResponse<EndFollowPrizeResult> endFollowPrize(EndFollowPrizeRequest request,
                                                                  long shopId,
                                                                  String accessToken) {
        return endFollowPrize(request, ShopTarget.of(shopId, accessToken));
    }

    /** End an ongoing follow prize; shop resolved by shopId. */
    public ShopeeApiResponse<EndFollowPrizeResult> endFollowPrize(EndFollowPrizeRequest request,
                                                                  long shopId) {
        return endFollowPrize(request, client.registry().target(shopId));
    }

    /** End an ongoing follow prize; shop resolved by alias. */
    public ShopeeApiResponse<EndFollowPrizeResult> endFollowPrize(EndFollowPrizeRequest request,
                                                                  String shopAlias) {
        return endFollowPrize(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<EndFollowPrizeResult> endFollowPrize(
            EndFollowPrizeRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_END,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, EndFollowPrizeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.follow_prize.update_follow_prize
    // ------------------------------------------------------------------

    /** Update the editable fields of a follow prize (explicit token). */
    public ShopeeApiResponse<UpdateFollowPrizeResult> updateFollowPrize(
            UpdateFollowPrizeRequest request, long shopId, String accessToken) {
        return updateFollowPrize(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a follow prize; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateFollowPrizeResult> updateFollowPrize(
            UpdateFollowPrizeRequest request, long shopId) {
        return updateFollowPrize(request, client.registry().target(shopId));
    }

    /** Update a follow prize; shop resolved by alias. */
    public ShopeeApiResponse<UpdateFollowPrizeResult> updateFollowPrize(
            UpdateFollowPrizeRequest request, String shopAlias) {
        return updateFollowPrize(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateFollowPrizeResult> updateFollowPrize(
            UpdateFollowPrizeRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateFollowPrizeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.follow_prize.get_follow_prize_detail
    // ------------------------------------------------------------------

    /** Get the detail of one follow prize (explicit token). */
    public ShopeeApiResponse<GetFollowPrizeDetailResult> getFollowPrizeDetail(
            GetFollowPrizeDetailRequest request, long shopId, String accessToken) {
        return getFollowPrizeDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the detail of one follow prize; shop resolved by shopId. */
    public ShopeeApiResponse<GetFollowPrizeDetailResult> getFollowPrizeDetail(
            GetFollowPrizeDetailRequest request, long shopId) {
        return getFollowPrizeDetail(request, client.registry().target(shopId));
    }

    /** Get the detail of one follow prize; shop resolved by alias. */
    public ShopeeApiResponse<GetFollowPrizeDetailResult> getFollowPrizeDetail(
            GetFollowPrizeDetailRequest request, String shopAlias) {
        return getFollowPrizeDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetFollowPrizeDetailResult> getFollowPrizeDetail(
            GetFollowPrizeDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_DETAIL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetFollowPrizeDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.follow_prize.get_follow_prize_list
    // ------------------------------------------------------------------

    /** List the follow prizes of the shop (explicit token). */
    public ShopeeApiResponse<GetFollowPrizeListResult> getFollowPrizeList(
            GetFollowPrizeListRequest request, long shopId, String accessToken) {
        return getFollowPrizeList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List the follow prizes; shop resolved by shopId. */
    public ShopeeApiResponse<GetFollowPrizeListResult> getFollowPrizeList(
            GetFollowPrizeListRequest request, long shopId) {
        return getFollowPrizeList(request, client.registry().target(shopId));
    }

    /** List the follow prizes; shop resolved by alias. */
    public ShopeeApiResponse<GetFollowPrizeListResult> getFollowPrizeList(
            GetFollowPrizeListRequest request, String shopAlias) {
        return getFollowPrizeList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetFollowPrizeListResult> getFollowPrizeList(
            GetFollowPrizeListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetFollowPrizeListResult.class);
    }
}