package io.github.liroxlabs.shopee.api.bundledeal;

import io.github.liroxlabs.shopee.api.bundledeal.model.request.AddBundleDealItemRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.AddBundleDealRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.BundleDealIdRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.DeleteBundleDealItemRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.GetBundleDealIdRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.GetBundleDealListRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.UpdateBundleDealItemRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.request.UpdateBundleDealRequest;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.BundleDealIdResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.BundleDealInfoResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.BundleDealItemResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.GetBundleDealItemResult;
import io.github.liroxlabs.shopee.api.bundledeal.model.response.GetBundleDealListResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.bundle_deal.*} (Bundle Deal) endpoints of the
 * Shopee Open Platform.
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
 * <p>Implements the following 10 endpoints:
 * <ul>
 *   <li>{@code v2.bundle_deal.add_bundle_deal}</li>
 *   <li>{@code v2.bundle_deal.add_bundle_deal_item}</li>
 *   <li>{@code v2.bundle_deal.get_bundle_deal_list}</li>
 *   <li>{@code v2.bundle_deal.get_bundle_deal}</li>
 *   <li>{@code v2.bundle_deal.get_bundle_deal_item}</li>
 *   <li>{@code v2.bundle_deal.update_bundle_deal}</li>
 *   <li>{@code v2.bundle_deal.update_bundle_deal_item}</li>
 *   <li>{@code v2.bundle_deal.end_bundle_deal}</li>
 *   <li>{@code v2.bundle_deal.delete_bundle_deal}</li>
 *   <li>{@code v2.bundle_deal.delete_bundle_deal_item}</li>
 * </ul>
 */
public class ShopeeBundleDealApi {

    private static final String PATH_ADD_BUNDLE_DEAL =
            "/api/v2/bundle_deal/add_bundle_deal";
    private static final String PATH_ADD_BUNDLE_DEAL_ITEM =
            "/api/v2/bundle_deal/add_bundle_deal_item";
    private static final String PATH_GET_BUNDLE_DEAL_LIST =
            "/api/v2/bundle_deal/get_bundle_deal_list";
    private static final String PATH_GET_BUNDLE_DEAL =
            "/api/v2/bundle_deal/get_bundle_deal";
    private static final String PATH_GET_BUNDLE_DEAL_ITEM =
            "/api/v2/bundle_deal/get_bundle_deal_item";
    private static final String PATH_UPDATE_BUNDLE_DEAL =
            "/api/v2/bundle_deal/update_bundle_deal";
    private static final String PATH_UPDATE_BUNDLE_DEAL_ITEM =
            "/api/v2/bundle_deal/update_bundle_deal_item";
    private static final String PATH_END_BUNDLE_DEAL =
            "/api/v2/bundle_deal/end_bundle_deal";
    private static final String PATH_DELETE_BUNDLE_DEAL =
            "/api/v2/bundle_deal/delete_bundle_deal";
    private static final String PATH_DELETE_BUNDLE_DEAL_ITEM =
            "/api/v2/bundle_deal/delete_bundle_deal_item";

    private final ShopeeClient client;

    public ShopeeBundleDealApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.add_bundle_deal
    // ------------------------------------------------------------------

    /** Create a bundle deal activity (explicit access token). */
    public ShopeeApiResponse<BundleDealIdResult> addBundleDeal(
            AddBundleDealRequest request, long shopId, String accessToken) {
        return addBundleDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a bundle deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<BundleDealIdResult> addBundleDeal(
            AddBundleDealRequest request, long shopId) {
        return addBundleDeal(request, client.registry().target(shopId));
    }

    /** Create a bundle deal activity; shop resolved by alias. */
    public ShopeeApiResponse<BundleDealIdResult> addBundleDeal(
            AddBundleDealRequest request, String shopAlias) {
        return addBundleDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BundleDealIdResult> addBundleDeal(
            AddBundleDealRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_BUNDLE_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BundleDealIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.add_bundle_deal_item
    // ------------------------------------------------------------------

    /** Add items to a bundle deal (explicit access token). */
    public ShopeeApiResponse<BundleDealItemResult> addBundleDealItem(
            AddBundleDealItemRequest request, long shopId, String accessToken) {
        return addBundleDealItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add items to a bundle deal; shop resolved by shopId. */
    public ShopeeApiResponse<BundleDealItemResult> addBundleDealItem(
            AddBundleDealItemRequest request, long shopId) {
        return addBundleDealItem(request, client.registry().target(shopId));
    }

    /** Add items to a bundle deal; shop resolved by alias. */
    public ShopeeApiResponse<BundleDealItemResult> addBundleDealItem(
            AddBundleDealItemRequest request, String shopAlias) {
        return addBundleDealItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BundleDealItemResult> addBundleDealItem(
            AddBundleDealItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_BUNDLE_DEAL_ITEM,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BundleDealItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.get_bundle_deal_list
    // ------------------------------------------------------------------

    /** Get the bundle deal list (explicit access token). */
    public ShopeeApiResponse<GetBundleDealListResult> getBundleDealList(
            GetBundleDealListRequest request, long shopId, String accessToken) {
        return getBundleDealList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the bundle deal list; shop resolved by shopId. */
    public ShopeeApiResponse<GetBundleDealListResult> getBundleDealList(
            GetBundleDealListRequest request, long shopId) {
        return getBundleDealList(request, client.registry().target(shopId));
    }

    /** Get the bundle deal list; shop resolved by alias. */
    public ShopeeApiResponse<GetBundleDealListResult> getBundleDealList(
            GetBundleDealListRequest request, String shopAlias) {
        return getBundleDealList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBundleDealListResult> getBundleDealList(
            GetBundleDealListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BUNDLE_DEAL_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetBundleDealListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.get_bundle_deal
    // ------------------------------------------------------------------

    /** Get a bundle deal activity (explicit access token). */
    public ShopeeApiResponse<BundleDealInfoResult> getBundleDeal(
            GetBundleDealIdRequest request, long shopId, String accessToken) {
        return getBundleDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get a bundle deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<BundleDealInfoResult> getBundleDeal(
            GetBundleDealIdRequest request, long shopId) {
        return getBundleDeal(request, client.registry().target(shopId));
    }

    /** Get a bundle deal activity; shop resolved by alias. */
    public ShopeeApiResponse<BundleDealInfoResult> getBundleDeal(
            GetBundleDealIdRequest request, String shopAlias) {
        return getBundleDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BundleDealInfoResult> getBundleDeal(
            GetBundleDealIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BUNDLE_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, BundleDealInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.get_bundle_deal_item
    // ------------------------------------------------------------------

    /** Get the items of a bundle deal (explicit access token). */
    public ShopeeApiResponse<GetBundleDealItemResult> getBundleDealItem(
            GetBundleDealIdRequest request, long shopId, String accessToken) {
        return getBundleDealItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the items of a bundle deal; shop resolved by shopId. */
    public ShopeeApiResponse<GetBundleDealItemResult> getBundleDealItem(
            GetBundleDealIdRequest request, long shopId) {
        return getBundleDealItem(request, client.registry().target(shopId));
    }

    /** Get the items of a bundle deal; shop resolved by alias. */
    public ShopeeApiResponse<GetBundleDealItemResult> getBundleDealItem(
            GetBundleDealIdRequest request, String shopAlias) {
        return getBundleDealItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBundleDealItemResult> getBundleDealItem(
            GetBundleDealIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BUNDLE_DEAL_ITEM,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetBundleDealItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.update_bundle_deal
    // ------------------------------------------------------------------

    /** Update a bundle deal activity (explicit access token). */
    public ShopeeApiResponse<BundleDealInfoResult> updateBundleDeal(
            UpdateBundleDealRequest request, long shopId, String accessToken) {
        return updateBundleDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a bundle deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<BundleDealInfoResult> updateBundleDeal(
            UpdateBundleDealRequest request, long shopId) {
        return updateBundleDeal(request, client.registry().target(shopId));
    }

    /** Update a bundle deal activity; shop resolved by alias. */
    public ShopeeApiResponse<BundleDealInfoResult> updateBundleDeal(
            UpdateBundleDealRequest request, String shopAlias) {
        return updateBundleDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BundleDealInfoResult> updateBundleDeal(
            UpdateBundleDealRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_BUNDLE_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BundleDealInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.update_bundle_deal_item
    // ------------------------------------------------------------------

    /** Update items of a bundle deal (explicit access token). */
    public ShopeeApiResponse<BundleDealItemResult> updateBundleDealItem(
            UpdateBundleDealItemRequest request, long shopId, String accessToken) {
        return updateBundleDealItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update items of a bundle deal; shop resolved by shopId. */
    public ShopeeApiResponse<BundleDealItemResult> updateBundleDealItem(
            UpdateBundleDealItemRequest request, long shopId) {
        return updateBundleDealItem(request, client.registry().target(shopId));
    }

    /** Update items of a bundle deal; shop resolved by alias. */
    public ShopeeApiResponse<BundleDealItemResult> updateBundleDealItem(
            UpdateBundleDealItemRequest request, String shopAlias) {
        return updateBundleDealItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BundleDealItemResult> updateBundleDealItem(
            UpdateBundleDealItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_BUNDLE_DEAL_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toPayload());
        return client.execute(target, apiRequest, BundleDealItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.end_bundle_deal
    // ------------------------------------------------------------------

    /** End a bundle deal activity (explicit access token). */
    public ShopeeApiResponse<BundleDealIdResult> endBundleDeal(
            BundleDealIdRequest request, long shopId, String accessToken) {
        return endBundleDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** End a bundle deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<BundleDealIdResult> endBundleDeal(
            BundleDealIdRequest request, long shopId) {
        return endBundleDeal(request, client.registry().target(shopId));
    }

    /** End a bundle deal activity; shop resolved by alias. */
    public ShopeeApiResponse<BundleDealIdResult> endBundleDeal(
            BundleDealIdRequest request, String shopAlias) {
        return endBundleDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BundleDealIdResult> endBundleDeal(
            BundleDealIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_END_BUNDLE_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BundleDealIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.delete_bundle_deal
    // ------------------------------------------------------------------

    /** Delete a bundle deal activity (explicit access token). */
    public ShopeeApiResponse<BundleDealIdResult> deleteBundleDeal(
            BundleDealIdRequest request, long shopId, String accessToken) {
        return deleteBundleDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a bundle deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<BundleDealIdResult> deleteBundleDeal(
            BundleDealIdRequest request, long shopId) {
        return deleteBundleDeal(request, client.registry().target(shopId));
    }

    /** Delete a bundle deal activity; shop resolved by alias. */
    public ShopeeApiResponse<BundleDealIdResult> deleteBundleDeal(
            BundleDealIdRequest request, String shopAlias) {
        return deleteBundleDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BundleDealIdResult> deleteBundleDeal(
            BundleDealIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_BUNDLE_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BundleDealIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.bundle_deal.delete_bundle_deal_item
    // ------------------------------------------------------------------

    /** Delete items from a bundle deal (explicit access token). */
    public ShopeeApiResponse<BundleDealItemResult> deleteBundleDealItem(
            DeleteBundleDealItemRequest request, long shopId, String accessToken) {
        return deleteBundleDealItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete items from a bundle deal; shop resolved by shopId. */
    public ShopeeApiResponse<BundleDealItemResult> deleteBundleDealItem(
            DeleteBundleDealItemRequest request, long shopId) {
        return deleteBundleDealItem(request, client.registry().target(shopId));
    }

    /** Delete items from a bundle deal; shop resolved by alias. */
    public ShopeeApiResponse<BundleDealItemResult> deleteBundleDealItem(
            DeleteBundleDealItemRequest request, String shopAlias) {
        return deleteBundleDealItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BundleDealItemResult> deleteBundleDealItem(
            DeleteBundleDealItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_DELETE_BUNDLE_DEAL_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toPayload());
        return client.execute(target, apiRequest, BundleDealItemResult.class);
    }
}