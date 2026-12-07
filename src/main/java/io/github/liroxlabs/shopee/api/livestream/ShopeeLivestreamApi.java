package io.github.liroxlabs.shopee.api.livestream;

import io.github.liroxlabs.shopee.api.livestream.model.request.AddItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.ApplyItemSetRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.BanUserCommentRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.CreateSessionRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.DeleteItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.DeleteShowItemRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.EndSessionRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetItemCountRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetItemSetItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetItemSetListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetLatestCommentListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetLikeItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetRecentItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetSessionDetailRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetSessionItemMetricRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetSessionMetricRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.GetShowItemRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.PostCommentRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.StartSessionRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UnbanUserCommentRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UpdateItemListRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UpdateSessionRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UpdateShowItemRequest;
import io.github.liroxlabs.shopee.api.livestream.model.request.UploadImageRequest;
import io.github.liroxlabs.shopee.api.livestream.model.response.CreateSessionResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetItemCountResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetItemSetItemListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetItemSetListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetItemListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetLatestCommentListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetLikeItemListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetRecentItemListResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetSessionDetailResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetSessionItemMetricResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetSessionMetricResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.GetShowItemResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.PostCommentResult;
import io.github.liroxlabs.shopee.api.livestream.model.response.UploadImageResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.livestream.*} (Livestream) endpoints of the
 * Shopee Open Platform: livestream session management, shopping-bag item
 * lists, item sets, comments and session metrics.
 *
 * <p>Every livestream endpoint is scoped to a <b>user</b> (common
 * parameter {@code user_id}), so every method is available in three
 * overloads:
 * <ol>
 *   <li>{@code (…, long userId, String accessToken)} - explicit token,</li>
 *   <li>{@code (…, long userId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String userAlias)} - user resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 25 endpoints:
 * <ul>
 *   <li>{@code v2.livestream.create_session}</li>
 *   <li>{@code v2.livestream.update_session}</li>
 *   <li>{@code v2.livestream.start_session}</li>
 *   <li>{@code v2.livestream.end_session}</li>
 *   <li>{@code v2.livestream.get_session_detail}</li>
 *   <li>{@code v2.livestream.add_item_list}</li>
 *   <li>{@code v2.livestream.delete_item_list}</li>
 *   <li>{@code v2.livestream.update_item_list}</li>
 *   <li>{@code v2.livestream.get_item_count}</li>
 *   <li>{@code v2.livestream.get_item_list}</li>
 *   <li>{@code v2.livestream.update_show_item}</li>
 *   <li>{@code v2.livestream.delete_show_item}</li>
 *   <li>{@code v2.livestream.get_show_item}</li>
 *   <li>{@code v2.livestream.get_like_item_list}</li>
 *   <li>{@code v2.livestream.get_recent_item_list}</li>
 *   <li>{@code v2.livestream.get_item_set_list}</li>
 *   <li>{@code v2.livestream.get_item_set_item_list}</li>
 *   <li>{@code v2.livestream.apply_item_set}</li>
 *   <li>{@code v2.livestream.get_session_metric}</li>
 *   <li>{@code v2.livestream.get_session_item_metric}</li>
 *   <li>{@code v2.livestream.get_latest_comment_list}</li>
 *   <li>{@code v2.livestream.post_comment}</li>
 *   <li>{@code v2.livestream.ban_user_comment}</li>
 *   <li>{@code v2.livestream.unban_user_comment}</li>
 *   <li>{@code v2.livestream.upload_image}</li>
 * </ul>
 */
public class ShopeeLivestreamApi {

    private static final String PATH_ADD_ITEM_LIST =
            "/api/v2/livestream/add_item_list";
    private static final String PATH_APPLY_ITEM_SET =
            "/api/v2/livestream/apply_item_set";
    private static final String PATH_BAN_USER_COMMENT =
            "/api/v2/livestream/ban_user_comment";
    private static final String PATH_CREATE_SESSION =
            "/api/v2/livestream/create_session";
    private static final String PATH_DELETE_ITEM_LIST =
            "/api/v2/livestream/delete_item_list";
    private static final String PATH_DELETE_SHOW_ITEM =
            "/api/v2/livestream/delete_show_item";
    private static final String PATH_END_SESSION =
            "/api/v2/livestream/end_session";
    private static final String PATH_GET_ITEM_COUNT =
            "/api/v2/livestream/get_item_count";
    private static final String PATH_GET_ITEM_LIST =
            "/api/v2/livestream/get_item_list";
    private static final String PATH_GET_ITEM_SET_ITEM_LIST =
            "/api/v2/livestream/get_item_set_item_list";
    private static final String PATH_GET_ITEM_SET_LIST =
            "/api/v2/livestream/get_item_set_list";
    private static final String PATH_GET_LATEST_COMMENT_LIST =
            "/api/v2/livestream/get_latest_comment_list";
    private static final String PATH_GET_LIKE_ITEM_LIST =
            "/api/v2/livestream/get_like_item_list";
    private static final String PATH_GET_RECENT_ITEM_LIST =
            "/api/v2/livestream/get_recent_item_list";
    private static final String PATH_GET_SESSION_DETAIL =
            "/api/v2/livestream/get_session_detail";
    private static final String PATH_GET_SESSION_ITEM_METRIC =
            "/api/v2/livestream/get_session_item_metric";
    private static final String PATH_GET_SESSION_METRIC =
            "/api/v2/livestream/get_session_metric";
    private static final String PATH_GET_SHOW_ITEM =
            "/api/v2/livestream/get_show_item";
    private static final String PATH_POST_COMMENT =
            "/api/v2/livestream/post_comment";
    private static final String PATH_START_SESSION =
            "/api/v2/livestream/start_session";
    private static final String PATH_UNBAN_USER_COMMENT =
            "/api/v2/livestream/unban_user_comment";
    private static final String PATH_UPDATE_ITEM_LIST =
            "/api/v2/livestream/update_item_list";
    private static final String PATH_UPDATE_SESSION =
            "/api/v2/livestream/update_session";
    private static final String PATH_UPDATE_SHOW_ITEM =
            "/api/v2/livestream/update_show_item";
    private static final String PATH_UPLOAD_IMAGE =
            "/api/v2/livestream/upload_image";

    private final ShopeeClient client;

    public ShopeeLivestreamApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.livestream.create_session
    // ------------------------------------------------------------------

    /** Create a livestream session (explicit access token). */
    public ShopeeApiResponse<CreateSessionResult> createSession(
            CreateSessionRequest request, long userId, String accessToken) {
        return createSession(request, ShopTarget.of(userId, accessToken));
    }

    /** Create a livestream session; user resolved by userId. */
    public ShopeeApiResponse<CreateSessionResult> createSession(
            CreateSessionRequest request, long userId) {
        return createSession(request, client.registry().target(userId));
    }

    /** Create a livestream session; user resolved by alias. */
    public ShopeeApiResponse<CreateSessionResult> createSession(
            CreateSessionRequest request, String userAlias) {
        return createSession(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<CreateSessionResult> createSession(
            CreateSessionRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_CREATE_SESSION,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CreateSessionResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.update_session
    // ------------------------------------------------------------------

    /** Update a livestream session (explicit access token). */
    public ShopeeApiResponse<Void> updateSession(UpdateSessionRequest request,
                                                 long userId, String accessToken) {
        return updateSession(request, ShopTarget.of(userId, accessToken));
    }

    /** Update a livestream session; user resolved by userId. */
    public ShopeeApiResponse<Void> updateSession(UpdateSessionRequest request,
                                                 long userId) {
        return updateSession(request, client.registry().target(userId));
    }

    /** Update a livestream session; user resolved by alias. */
    public ShopeeApiResponse<Void> updateSession(UpdateSessionRequest request,
                                                 String userAlias) {
        return updateSession(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> updateSession(UpdateSessionRequest request,
                                                  ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_SESSION,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.start_session
    // ------------------------------------------------------------------

    /** Start a livestream session (explicit access token). */
    public ShopeeApiResponse<Void> startSession(StartSessionRequest request,
                                                long userId, String accessToken) {
        return startSession(request, ShopTarget.of(userId, accessToken));
    }

    /** Start a livestream session; user resolved by userId. */
    public ShopeeApiResponse<Void> startSession(StartSessionRequest request,
                                                long userId) {
        return startSession(request, client.registry().target(userId));
    }

    /** Start a livestream session; user resolved by alias. */
    public ShopeeApiResponse<Void> startSession(StartSessionRequest request,
                                                String userAlias) {
        return startSession(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> startSession(StartSessionRequest request,
                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_START_SESSION,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.end_session
    // ------------------------------------------------------------------

    /** End a livestream session (explicit access token). */
    public ShopeeApiResponse<Void> endSession(EndSessionRequest request,
                                              long userId, String accessToken) {
        return endSession(request, ShopTarget.of(userId, accessToken));
    }

    /** End a livestream session; user resolved by userId. */
    public ShopeeApiResponse<Void> endSession(EndSessionRequest request,
                                              long userId) {
        return endSession(request, client.registry().target(userId));
    }

    /** End a livestream session; user resolved by alias. */
    public ShopeeApiResponse<Void> endSession(EndSessionRequest request,
                                              String userAlias) {
        return endSession(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> endSession(EndSessionRequest request,
                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_END_SESSION,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_session_detail
    // ------------------------------------------------------------------

    /** Get the detail of a livestream session (explicit access token). */
    public ShopeeApiResponse<GetSessionDetailResult> getSessionDetail(
            GetSessionDetailRequest request, long userId, String accessToken) {
        return getSessionDetail(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the detail of a livestream session; user resolved by userId. */
    public ShopeeApiResponse<GetSessionDetailResult> getSessionDetail(
            GetSessionDetailRequest request, long userId) {
        return getSessionDetail(request, client.registry().target(userId));
    }

    /** Get the detail of a livestream session; user resolved by alias. */
    public ShopeeApiResponse<GetSessionDetailResult> getSessionDetail(
            GetSessionDetailRequest request, String userAlias) {
        return getSessionDetail(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetSessionDetailResult> getSessionDetail(
            GetSessionDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SESSION_DETAIL,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSessionDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.add_item_list
    // ------------------------------------------------------------------

    /** Add items to the shopping bag (explicit access token). */
    public ShopeeApiResponse<Void> addItemList(AddItemListRequest request,
                                               long userId, String accessToken) {
        return addItemList(request, ShopTarget.of(userId, accessToken));
    }

    /** Add items to the shopping bag; user resolved by userId. */
    public ShopeeApiResponse<Void> addItemList(AddItemListRequest request,
                                               long userId) {
        return addItemList(request, client.registry().target(userId));
    }

    /** Add items to the shopping bag; user resolved by alias. */
    public ShopeeApiResponse<Void> addItemList(AddItemListRequest request,
                                               String userAlias) {
        return addItemList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> addItemList(AddItemListRequest request,
                                                ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_ITEM_LIST,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.delete_item_list
    // ------------------------------------------------------------------

    /** Remove items from the shopping bag (explicit access token). */
    public ShopeeApiResponse<Void> deleteItemList(DeleteItemListRequest request,
                                                  long userId, String accessToken) {
        return deleteItemList(request, ShopTarget.of(userId, accessToken));
    }

    /** Remove items from the shopping bag; user resolved by userId. */
    public ShopeeApiResponse<Void> deleteItemList(DeleteItemListRequest request,
                                                  long userId) {
        return deleteItemList(request, client.registry().target(userId));
    }

    /** Remove items from the shopping bag; user resolved by alias. */
    public ShopeeApiResponse<Void> deleteItemList(DeleteItemListRequest request,
                                                  String userAlias) {
        return deleteItemList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> deleteItemList(DeleteItemListRequest request,
                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_ITEM_LIST,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.update_item_list
    // ------------------------------------------------------------------

    /** Reorder the shopping bag (explicit access token). */
    public ShopeeApiResponse<Void> updateItemList(UpdateItemListRequest request,
                                                  long userId, String accessToken) {
        return updateItemList(request, ShopTarget.of(userId, accessToken));
    }

    /** Reorder the shopping bag; user resolved by userId. */
    public ShopeeApiResponse<Void> updateItemList(UpdateItemListRequest request,
                                                  long userId) {
        return updateItemList(request, client.registry().target(userId));
    }

    /** Reorder the shopping bag; user resolved by alias. */
    public ShopeeApiResponse<Void> updateItemList(UpdateItemListRequest request,
                                                  String userAlias) {
        return updateItemList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> updateItemList(UpdateItemListRequest request,
                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_ITEM_LIST,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_item_count
    // ------------------------------------------------------------------

    /** Get the shopping bag item count (explicit access token). */
    public ShopeeApiResponse<GetItemCountResult> getItemCount(
            GetItemCountRequest request, long userId, String accessToken) {
        return getItemCount(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the shopping bag item count; user resolved by userId. */
    public ShopeeApiResponse<GetItemCountResult> getItemCount(
            GetItemCountRequest request, long userId) {
        return getItemCount(request, client.registry().target(userId));
    }

    /** Get the shopping bag item count; user resolved by alias. */
    public ShopeeApiResponse<GetItemCountResult> getItemCount(
            GetItemCountRequest request, String userAlias) {
        return getItemCount(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetItemCountResult> getItemCount(
            GetItemCountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_COUNT,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemCountResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_item_list
    // ------------------------------------------------------------------

    /** Get the shopping bag items (explicit access token). */
    public ShopeeApiResponse<GetItemListResult> getItemList(
            GetItemListRequest request, long userId, String accessToken) {
        return getItemList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the shopping bag items; user resolved by userId. */
    public ShopeeApiResponse<GetItemListResult> getItemList(
            GetItemListRequest request, long userId) {
        return getItemList(request, client.registry().target(userId));
    }

    /** Get the shopping bag items; user resolved by alias. */
    public ShopeeApiResponse<GetItemListResult> getItemList(
            GetItemListRequest request, String userAlias) {
        return getItemList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetItemListResult> getItemList(
            GetItemListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.update_show_item
    // ------------------------------------------------------------------

    /** Show a specific item in the session (explicit access token). */
    public ShopeeApiResponse<Void> updateShowItem(UpdateShowItemRequest request,
                                                  long userId, String accessToken) {
        return updateShowItem(request, ShopTarget.of(userId, accessToken));
    }

    /** Show a specific item in the session; user resolved by userId. */
    public ShopeeApiResponse<Void> updateShowItem(UpdateShowItemRequest request,
                                                  long userId) {
        return updateShowItem(request, client.registry().target(userId));
    }

    /** Show a specific item in the session; user resolved by alias. */
    public ShopeeApiResponse<Void> updateShowItem(UpdateShowItemRequest request,
                                                  String userAlias) {
        return updateShowItem(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> updateShowItem(UpdateShowItemRequest request,
                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_SHOW_ITEM,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.delete_show_item
    // ------------------------------------------------------------------

    /** Delete the currently showing item (explicit access token). */
    public ShopeeApiResponse<Void> deleteShowItem(DeleteShowItemRequest request,
                                                  long userId, String accessToken) {
        return deleteShowItem(request, ShopTarget.of(userId, accessToken));
    }

    /** Delete the currently showing item; user resolved by userId. */
    public ShopeeApiResponse<Void> deleteShowItem(DeleteShowItemRequest request,
                                                  long userId) {
        return deleteShowItem(request, client.registry().target(userId));
    }

    /** Delete the currently showing item; user resolved by alias. */
    public ShopeeApiResponse<Void> deleteShowItem(DeleteShowItemRequest request,
                                                  String userAlias) {
        return deleteShowItem(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> deleteShowItem(DeleteShowItemRequest request,
                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_SHOW_ITEM,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_show_item
    // ------------------------------------------------------------------

    /** Get the currently showing item (explicit access token). */
    public ShopeeApiResponse<GetShowItemResult> getShowItem(
            GetShowItemRequest request, long userId, String accessToken) {
        return getShowItem(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the currently showing item; user resolved by userId. */
    public ShopeeApiResponse<GetShowItemResult> getShowItem(
            GetShowItemRequest request, long userId) {
        return getShowItem(request, client.registry().target(userId));
    }

    /** Get the currently showing item; user resolved by alias. */
    public ShopeeApiResponse<GetShowItemResult> getShowItem(
            GetShowItemRequest request, String userAlias) {
        return getShowItem(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetShowItemResult> getShowItem(
            GetShowItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHOW_ITEM,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetShowItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_like_item_list
    // ------------------------------------------------------------------

    /** Get the liked items (explicit access token). */
    public ShopeeApiResponse<GetLikeItemListResult> getLikeItemList(
            GetLikeItemListRequest request, long userId, String accessToken) {
        return getLikeItemList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the liked items; user resolved by userId. */
    public ShopeeApiResponse<GetLikeItemListResult> getLikeItemList(
            GetLikeItemListRequest request, long userId) {
        return getLikeItemList(request, client.registry().target(userId));
    }

    /** Get the liked items; user resolved by alias. */
    public ShopeeApiResponse<GetLikeItemListResult> getLikeItemList(
            GetLikeItemListRequest request, String userAlias) {
        return getLikeItemList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetLikeItemListResult> getLikeItemList(
            GetLikeItemListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_LIKE_ITEM_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetLikeItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_recent_item_list
    // ------------------------------------------------------------------

    /** Get the recently interacted items (explicit access token). */
    public ShopeeApiResponse<GetRecentItemListResult> getRecentItemList(
            GetRecentItemListRequest request, long userId, String accessToken) {
        return getRecentItemList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the recently interacted items; user resolved by userId. */
    public ShopeeApiResponse<GetRecentItemListResult> getRecentItemList(
            GetRecentItemListRequest request, long userId) {
        return getRecentItemList(request, client.registry().target(userId));
    }

    /** Get the recently interacted items; user resolved by alias. */
    public ShopeeApiResponse<GetRecentItemListResult> getRecentItemList(
            GetRecentItemListRequest request, String userAlias) {
        return getRecentItemList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetRecentItemListResult> getRecentItemList(
            GetRecentItemListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_RECENT_ITEM_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetRecentItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_item_set_list
    // ------------------------------------------------------------------

    /** Get the item sets (explicit access token). */
    public ShopeeApiResponse<GetItemSetListResult> getItemSetList(
            GetItemSetListRequest request, long userId, String accessToken) {
        return getItemSetList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the item sets; user resolved by userId. */
    public ShopeeApiResponse<GetItemSetListResult> getItemSetList(
            GetItemSetListRequest request, long userId) {
        return getItemSetList(request, client.registry().target(userId));
    }

    /** Get the item sets; user resolved by alias. */
    public ShopeeApiResponse<GetItemSetListResult> getItemSetList(
            GetItemSetListRequest request, String userAlias) {
        return getItemSetList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetItemSetListResult> getItemSetList(
            GetItemSetListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_SET_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemSetListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_item_set_item_list
    // ------------------------------------------------------------------

    /** Get the items of one item set (explicit access token). */
    public ShopeeApiResponse<GetItemSetItemListResult> getItemSetItemList(
            GetItemSetItemListRequest request, long userId, String accessToken) {
        return getItemSetItemList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the items of one item set; user resolved by userId. */
    public ShopeeApiResponse<GetItemSetItemListResult> getItemSetItemList(
            GetItemSetItemListRequest request, long userId) {
        return getItemSetItemList(request, client.registry().target(userId));
    }

    /** Get the items of one item set; user resolved by alias. */
    public ShopeeApiResponse<GetItemSetItemListResult> getItemSetItemList(
            GetItemSetItemListRequest request, String userAlias) {
        return getItemSetItemList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetItemSetItemListResult> getItemSetItemList(
            GetItemSetItemListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_SET_ITEM_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemSetItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.apply_item_set
    // ------------------------------------------------------------------

    /** Apply item sets to the shopping bag (explicit access token). */
    public ShopeeApiResponse<Void> applyItemSet(ApplyItemSetRequest request,
                                                long userId, String accessToken) {
        return applyItemSet(request, ShopTarget.of(userId, accessToken));
    }

    /** Apply item sets to the shopping bag; user resolved by userId. */
    public ShopeeApiResponse<Void> applyItemSet(ApplyItemSetRequest request,
                                                long userId) {
        return applyItemSet(request, client.registry().target(userId));
    }

    /** Apply item sets to the shopping bag; user resolved by alias. */
    public ShopeeApiResponse<Void> applyItemSet(ApplyItemSetRequest request,
                                                String userAlias) {
        return applyItemSet(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> applyItemSet(ApplyItemSetRequest request,
                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_APPLY_ITEM_SET,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_session_metric
    // ------------------------------------------------------------------

    /** Get the aggregated session metrics (explicit access token). */
    public ShopeeApiResponse<GetSessionMetricResult> getSessionMetric(
            GetSessionMetricRequest request, long userId, String accessToken) {
        return getSessionMetric(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the aggregated session metrics; user resolved by userId. */
    public ShopeeApiResponse<GetSessionMetricResult> getSessionMetric(
            GetSessionMetricRequest request, long userId) {
        return getSessionMetric(request, client.registry().target(userId));
    }

    /** Get the aggregated session metrics; user resolved by alias. */
    public ShopeeApiResponse<GetSessionMetricResult> getSessionMetric(
            GetSessionMetricRequest request, String userAlias) {
        return getSessionMetric(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetSessionMetricResult> getSessionMetric(
            GetSessionMetricRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SESSION_METRIC,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSessionMetricResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_session_item_metric
    // ------------------------------------------------------------------

    /** Get the per-item session metrics (explicit access token). */
    public ShopeeApiResponse<GetSessionItemMetricResult> getSessionItemMetric(
            GetSessionItemMetricRequest request, long userId, String accessToken) {
        return getSessionItemMetric(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the per-item session metrics; user resolved by userId. */
    public ShopeeApiResponse<GetSessionItemMetricResult> getSessionItemMetric(
            GetSessionItemMetricRequest request, long userId) {
        return getSessionItemMetric(request, client.registry().target(userId));
    }

    /** Get the per-item session metrics; user resolved by alias. */
    public ShopeeApiResponse<GetSessionItemMetricResult> getSessionItemMetric(
            GetSessionItemMetricRequest request, String userAlias) {
        return getSessionItemMetric(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetSessionItemMetricResult> getSessionItemMetric(
            GetSessionItemMetricRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SESSION_ITEM_METRIC,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSessionItemMetricResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.get_latest_comment_list
    // ------------------------------------------------------------------

    /** Get the latest comments (explicit access token). */
    public ShopeeApiResponse<GetLatestCommentListResult> getLatestCommentList(
            GetLatestCommentListRequest request, long userId, String accessToken) {
        return getLatestCommentList(request, ShopTarget.of(userId, accessToken));
    }

    /** Get the latest comments; user resolved by userId. */
    public ShopeeApiResponse<GetLatestCommentListResult> getLatestCommentList(
            GetLatestCommentListRequest request, long userId) {
        return getLatestCommentList(request, client.registry().target(userId));
    }

    /** Get the latest comments; user resolved by alias. */
    public ShopeeApiResponse<GetLatestCommentListResult> getLatestCommentList(
            GetLatestCommentListRequest request, String userAlias) {
        return getLatestCommentList(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<GetLatestCommentListResult> getLatestCommentList(
            GetLatestCommentListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_LATEST_COMMENT_LIST,
                ApiType.USER, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetLatestCommentListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.post_comment
    // ------------------------------------------------------------------

    /** Post a comment to the session (explicit access token). */
    public ShopeeApiResponse<PostCommentResult> postComment(
            PostCommentRequest request, long userId, String accessToken) {
        return postComment(request, ShopTarget.of(userId, accessToken));
    }

    /** Post a comment to the session; user resolved by userId. */
    public ShopeeApiResponse<PostCommentResult> postComment(
            PostCommentRequest request, long userId) {
        return postComment(request, client.registry().target(userId));
    }

    /** Post a comment to the session; user resolved by alias. */
    public ShopeeApiResponse<PostCommentResult> postComment(
            PostCommentRequest request, String userAlias) {
        return postComment(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<PostCommentResult> postComment(
            PostCommentRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_POST_COMMENT,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, PostCommentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.ban_user_comment
    // ------------------------------------------------------------------

    /** Ban a user from commenting (explicit access token). */
    public ShopeeApiResponse<Void> banUserComment(BanUserCommentRequest request,
                                                  long userId, String accessToken) {
        return banUserComment(request, ShopTarget.of(userId, accessToken));
    }

    /** Ban a user from commenting; user resolved by userId. */
    public ShopeeApiResponse<Void> banUserComment(BanUserCommentRequest request,
                                                  long userId) {
        return banUserComment(request, client.registry().target(userId));
    }

    /** Ban a user from commenting; user resolved by alias. */
    public ShopeeApiResponse<Void> banUserComment(BanUserCommentRequest request,
                                                  String userAlias) {
        return banUserComment(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> banUserComment(BanUserCommentRequest request,
                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_BAN_USER_COMMENT,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.unban_user_comment
    // ------------------------------------------------------------------

    /** Unban a previously banned commenter (explicit access token). */
    public ShopeeApiResponse<Void> unbanUserComment(UnbanUserCommentRequest request,
                                                    long userId, String accessToken) {
        return unbanUserComment(request, ShopTarget.of(userId, accessToken));
    }

    /** Unban a previously banned commenter; user resolved by userId. */
    public ShopeeApiResponse<Void> unbanUserComment(UnbanUserCommentRequest request,
                                                    long userId) {
        return unbanUserComment(request, client.registry().target(userId));
    }

    /** Unban a previously banned commenter; user resolved by alias. */
    public ShopeeApiResponse<Void> unbanUserComment(UnbanUserCommentRequest request,
                                                    String userAlias) {
        return unbanUserComment(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<Void> unbanUserComment(UnbanUserCommentRequest request,
                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNBAN_USER_COMMENT,
                ApiType.USER, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.livestream.upload_image (multipart)
    // ------------------------------------------------------------------

    /** Upload an image and get its Shopee-hosted url (explicit token). */
    public ShopeeApiResponse<UploadImageResult> uploadImage(
            UploadImageRequest request, long userId, String accessToken) {
        return uploadImage(request, ShopTarget.of(userId, accessToken));
    }

    /** Upload an image and get its Shopee-hosted url; user by userId. */
    public ShopeeApiResponse<UploadImageResult> uploadImage(
            UploadImageRequest request, long userId) {
        return uploadImage(request, client.registry().target(userId));
    }

    /** Upload an image and get its Shopee-hosted url; user by alias. */
    public ShopeeApiResponse<UploadImageResult> uploadImage(
            UploadImageRequest request, String userAlias) {
        return uploadImage(request, client.registry().target(userAlias));
    }

    private ShopeeApiResponse<UploadImageResult> uploadImage(
            UploadImageRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_UPLOAD_IMAGE).apiType(ApiType.USER)
                .method(HttpMethod.POST).scopeId(target.getScopeId())
                .multipart(request.toMultipart())
                .build();
        return client.execute(target, apiRequest, UploadImageResult.class);
    }
}