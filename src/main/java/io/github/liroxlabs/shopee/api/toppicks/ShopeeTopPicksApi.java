package io.github.liroxlabs.shopee.api.toppicks;

import io.github.liroxlabs.shopee.api.toppicks.model.request.AddTopPicksRequest;
import io.github.liroxlabs.shopee.api.toppicks.model.request.DeleteTopPicksRequest;
import io.github.liroxlabs.shopee.api.toppicks.model.request.UpdateTopPicksRequest;
import io.github.liroxlabs.shopee.api.toppicks.model.response.AddTopPicksResult;
import io.github.liroxlabs.shopee.api.toppicks.model.response.DeleteTopPicksResult;
import io.github.liroxlabs.shopee.api.toppicks.model.response.GetTopPicksListResult;
import io.github.liroxlabs.shopee.api.toppicks.model.response.UpdateTopPicksResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.top_picks.*} (Top Picks) endpoints of the
 * Shopee Open Platform: create, update, delete and list top picks
 * collections (curated product collections shown in the shop).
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
 * <p>Implements the following 4 endpoints:
 * <ul>
 *   <li>{@code v2.top_picks.add_top_picks}</li>
 *   <li>{@code v2.top_picks.update_top_picks}</li>
 *   <li>{@code v2.top_picks.delete_top_picks}</li>
 *   <li>{@code v2.top_picks.get_top_picks_list}</li>
 * </ul>
 */
public class ShopeeTopPicksApi {

    private static final String PATH_ADD = "/api/v2/top_picks/add_top_picks";
    private static final String PATH_DELETE = "/api/v2/top_picks/delete_top_picks";
    private static final String PATH_GET_LIST = "/api/v2/top_picks/get_top_picks_list";
    private static final String PATH_UPDATE = "/api/v2/top_picks/update_top_picks";

    private final ShopeeClient client;

    public ShopeeTopPicksApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.top_picks.add_top_picks
    // ------------------------------------------------------------------

    /** Create a top picks collection (explicit token). */
    public ShopeeApiResponse<AddTopPicksResult> addTopPicks(AddTopPicksRequest request,
                                                            long shopId, String accessToken) {
        return addTopPicks(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a top picks collection; shop resolved by shopId. */
    public ShopeeApiResponse<AddTopPicksResult> addTopPicks(AddTopPicksRequest request,
                                                            long shopId) {
        return addTopPicks(request, client.registry().target(shopId));
    }

    /** Create a top picks collection; shop resolved by alias. */
    public ShopeeApiResponse<AddTopPicksResult> addTopPicks(AddTopPicksRequest request,
                                                            String shopAlias) {
        return addTopPicks(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddTopPicksResult> addTopPicks(AddTopPicksRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddTopPicksResult.class);
    }

    // ------------------------------------------------------------------
    // v2.top_picks.update_top_picks
    // ------------------------------------------------------------------

    /** Update a top picks collection (explicit token). */
    public ShopeeApiResponse<UpdateTopPicksResult> updateTopPicks(
            UpdateTopPicksRequest request, long shopId, String accessToken) {
        return updateTopPicks(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a top picks collection; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateTopPicksResult> updateTopPicks(
            UpdateTopPicksRequest request, long shopId) {
        return updateTopPicks(request, client.registry().target(shopId));
    }

    /** Update a top picks collection; shop resolved by alias. */
    public ShopeeApiResponse<UpdateTopPicksResult> updateTopPicks(
            UpdateTopPicksRequest request, String shopAlias) {
        return updateTopPicks(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateTopPicksResult> updateTopPicks(
            UpdateTopPicksRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateTopPicksResult.class);
    }

    // ------------------------------------------------------------------
    // v2.top_picks.delete_top_picks
    // ------------------------------------------------------------------

    /** Delete a top picks collection (explicit token). */
    public ShopeeApiResponse<DeleteTopPicksResult> deleteTopPicks(
            DeleteTopPicksRequest request, long shopId, String accessToken) {
        return deleteTopPicks(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a top picks collection; shop resolved by shopId. */
    public ShopeeApiResponse<DeleteTopPicksResult> deleteTopPicks(
            DeleteTopPicksRequest request, long shopId) {
        return deleteTopPicks(request, client.registry().target(shopId));
    }

    /** Delete a top picks collection; shop resolved by alias. */
    public ShopeeApiResponse<DeleteTopPicksResult> deleteTopPicks(
            DeleteTopPicksRequest request, String shopAlias) {
        return deleteTopPicks(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DeleteTopPicksResult> deleteTopPicks(
            DeleteTopPicksRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DeleteTopPicksResult.class);
    }

    // ------------------------------------------------------------------
    // v2.top_picks.get_top_picks_list (no business parameters)
    // ------------------------------------------------------------------

    /** List the top picks collections of the shop (explicit token). */
    public ShopeeApiResponse<GetTopPicksListResult> getTopPicksList(long shopId,
                                                                    String accessToken) {
        return getTopPicksList(ShopTarget.of(shopId, accessToken));
    }

    /** List the top picks collections; shop resolved by shopId. */
    public ShopeeApiResponse<GetTopPicksListResult> getTopPicksList(long shopId) {
        return getTopPicksList(client.registry().target(shopId));
    }

    /** List the top picks collections; shop resolved by alias. */
    public ShopeeApiResponse<GetTopPicksListResult> getTopPicksList(String shopAlias) {
        return getTopPicksList(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetTopPicksListResult> getTopPicksList(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_LIST,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, GetTopPicksListResult.class);
    }
}