package io.github.liroxlabs.shopee.api.globalproduct;

import io.github.liroxlabs.shopee.api.globalproduct.model.request.AddGlobalItemRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.AddGlobalModelRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.CategoryRecommendRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.CreatePublishTaskRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.DeleteGlobalItemRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.DeleteGlobalModelRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetAttributeTreeRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetBrandListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetCategoryRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalItemIdRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalItemInfoRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalItemLimitRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalItemListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetGlobalModelListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetLocalAdjustmentRateRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetPublishableShopRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetPublishTaskResultRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetPublishedListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetRecommendAttributeRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetShopPublishableStatusRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetSizeChartDetailRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetSizeChartListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.GetVariationsRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.InitTierVariationRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.SearchGlobalAttributeValueListRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.SetSyncFieldRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.SupportSizeChartRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateGlobalItemRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateGlobalModelRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdatePriceRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateSizeChartRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateStockRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.request.UpdateTierVariationRequest;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.AddGlobalItemResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.CategoryRecommendResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.CreatePublishTaskResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.DeleteGlobalItemResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.DeleteGlobalModelResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetAttributeTreeResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetBrandListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetCategoryResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalItemIdResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalItemInfoResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalItemLimitResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalItemListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetGlobalModelListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetLocalAdjustmentRateResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetPublishableShopResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetPublishTaskResultResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetPublishedListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetRecommendAttributeResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetShopPublishableStatusResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetSizeChartDetailResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetSizeChartListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.GetVariationsResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.SearchGlobalAttributeValueListResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.SupportSizeChartResult;
import io.github.liroxlabs.shopee.api.globalproduct.model.response.UpdateGlobalItemResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.global_product.*} (MTSKU / global product)
 * endpoints of the Shopee Open Platform: global item CRUD, model and
 * tier variation management, publish tasks, price/stock updates,
 * category/brand/attribute catalogs, size charts and the
 * local-adjustment-rate query.
 *
 * <p>These endpoints are merchant scoped: the common parameters carry a
 * {@code merchant_id} instead of a {@code shop_id}. Every method is
 * available in three overloads:
 * <ol>
 *   <li>{@code (…, long merchantId, String accessToken)} - explicit
 *       token,</li>
 *   <li>{@code (…, long merchantId)} - token resolved from the
 *       {@code ShopRegistry},</li>
 *   <li>{@code (…, String merchantAlias)} - merchant resolved from the
 *       {@code ShopRegistry} by alias.</li>
 * </ol>
 *
 * <p>Implements the following 33 endpoints:
 * <ul>
 *   <li>{@code v2.global_product.add_global_item}</li>
 *   <li>{@code v2.global_product.update_global_item}</li>
 *   <li>{@code v2.global_product.delete_global_item}</li>
 *   <li>{@code v2.global_product.add_global_model}</li>
 *   <li>{@code v2.global_product.update_global_model}</li>
 *   <li>{@code v2.global_product.delete_global_model}</li>
 *   <li>{@code v2.global_product.get_global_model_list}</li>
 *   <li>{@code v2.global_product.init_tier_variation}</li>
 *   <li>{@code v2.global_product.update_tier_variation}</li>
 *   <li>{@code v2.global_product.get_global_item_limit}</li>
 *   <li>{@code v2.global_product.get_global_item_list}</li>
 *   <li>{@code v2.global_product.get_global_item_info}</li>
 *   <li>{@code v2.global_product.get_global_item_id}</li>
 *   <li>{@code v2.global_product.create_publish_task}</li>
 *   <li>{@code v2.global_product.get_publishable_shop}</li>
 *   <li>{@code v2.global_product.get_publish_task_result}</li>
 *   <li>{@code v2.global_product.get_published_list}</li>
 *   <li>{@code v2.global_product.update_price}</li>
 *   <li>{@code v2.global_product.update_stock}</li>
 *   <li>{@code v2.global_product.set_sync_field}</li>
 *   <li>{@code v2.global_product.update_size_chart}</li>
 *   <li>{@code v2.global_product.get_category}</li>
 *   <li>{@code v2.global_product.get_attribute_tree}</li>
 *   <li>{@code v2.global_product.get_brand_list}</li>
 *   <li>{@code v2.global_product.support_size_chart}</li>
 *   <li>{@code v2.global_product.get_size_chart_detail}</li>
 *   <li>{@code v2.global_product.get_size_chart_list}</li>
 *   <li>{@code v2.global_product.get_variations}</li>
 *   <li>{@code v2.global_product.search_global_attribute_value_list}</li>
 *   <li>{@code v2.global_product.get_local_adjustment_rate}</li>
 *   <li>{@code v2.global_product.category_recommend}</li>
 *   <li>{@code v2.global_product.get_recommend_attribute}</li>
 *   <li>{@code v2.global_product.get_shop_publishable_status}</li>
 * </ul>
 */
public class ShopeeGlobalProductApi {

    private static final String PATH_ADD_GLOBAL_ITEM =
            "/api/v2/global_product/add_global_item";
    private static final String PATH_UPDATE_GLOBAL_ITEM =
            "/api/v2/global_product/update_global_item";
    private static final String PATH_DELETE_GLOBAL_ITEM =
            "/api/v2/global_product/delete_global_item";
    private static final String PATH_ADD_GLOBAL_MODEL =
            "/api/v2/global_product/add_global_model";
    private static final String PATH_UPDATE_GLOBAL_MODEL =
            "/api/v2/global_product/update_global_model";
    private static final String PATH_DELETE_GLOBAL_MODEL =
            "/api/v2/global_product/delete_global_model";
    private static final String PATH_GET_GLOBAL_MODEL_LIST =
            "/api/v2/global_product/get_global_model_list";
    private static final String PATH_INIT_TIER_VARIATION =
            "/api/v2/global_product/init_tier_variation";
    private static final String PATH_UPDATE_TIER_VARIATION =
            "/api/v2/global_product/update_tier_variation";
    private static final String PATH_GET_GLOBAL_ITEM_LIMIT =
            "/api/v2/global_product/get_global_item_limit";
    private static final String PATH_GET_GLOBAL_ITEM_LIST =
            "/api/v2/global_product/get_global_item_list";
    private static final String PATH_GET_GLOBAL_ITEM_INFO =
            "/api/v2/global_product/get_global_item_info";
    private static final String PATH_GET_GLOBAL_ITEM_ID =
            "/api/v2/global_product/get_global_item_id";
    private static final String PATH_CREATE_PUBLISH_TASK =
            "/api/v2/global_product/create_publish_task";
    private static final String PATH_GET_PUBLISHABLE_SHOP =
            "/api/v2/global_product/get_publishable_shop";
    private static final String PATH_GET_PUBLISH_TASK_RESULT =
            "/api/v2/global_product/get_publish_task_result";
    private static final String PATH_GET_PUBLISHED_LIST =
            "/api/v2/global_product/get_published_list";
    private static final String PATH_UPDATE_PRICE =
            "/api/v2/global_product/update_price";
    private static final String PATH_UPDATE_STOCK =
            "/api/v2/global_product/update_stock";
    private static final String PATH_SET_SYNC_FIELD =
            "/api/v2/global_product/set_sync_field";
    private static final String PATH_UPDATE_SIZE_CHART =
            "/api/v2/global_product/update_size_chart";
    private static final String PATH_GET_CATEGORY =
            "/api/v2/global_product/get_category";
    private static final String PATH_GET_ATTRIBUTE_TREE =
            "/api/v2/global_product/get_attribute_tree";
    private static final String PATH_GET_BRAND_LIST =
            "/api/v2/global_product/get_brand_list";
    private static final String PATH_SUPPORT_SIZE_CHART =
            "/api/v2/global_product/support_size_chart";
    private static final String PATH_GET_SIZE_CHART_DETAIL =
            "/api/v2/global_product/get_size_chart_detail";
    private static final String PATH_GET_SIZE_CHART_LIST =
            "/api/v2/global_product/get_size_chart_list";
    private static final String PATH_GET_VARIATIONS =
            "/api/v2/global_product/get_variations";
    private static final String PATH_SEARCH_GLOBAL_ATTRIBUTE_VALUE_LIST =
            "/api/v2/global_product/search_global_attribute_value_list";
    private static final String PATH_GET_LOCAL_ADJUSTMENT_RATE =
            "/api/v2/global_product/get_local_adjustment_rate";
    private static final String PATH_CATEGORY_RECOMMEND =
            "/api/v2/global_product/category_recommend";
    private static final String PATH_GET_RECOMMEND_ATTRIBUTE =
            "/api/v2/global_product/get_recommend_attribute";
    private static final String PATH_GET_SHOP_PUBLISHABLE_STATUS =
            "/api/v2/global_product/get_shop_publishable_status";

    private final ShopeeClient client;

    public ShopeeGlobalProductApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.global_product.add_global_item
    // ------------------------------------------------------------------

    /** Add a global item (explicit token). */
    public ShopeeApiResponse<AddGlobalItemResult> addGlobalItem(
            AddGlobalItemRequest request, long merchantId,
            String accessToken) {
        return addGlobalItem(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Add a global item; merchant resolved by merchantId. */
    public ShopeeApiResponse<AddGlobalItemResult> addGlobalItem(
            AddGlobalItemRequest request, long merchantId) {
        return addGlobalItem(request, client.registry().target(merchantId));
    }

    /** Add a global item; merchant resolved by alias. */
    public ShopeeApiResponse<AddGlobalItemResult> addGlobalItem(
            AddGlobalItemRequest request, String merchantAlias) {
        return addGlobalItem(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<AddGlobalItemResult> addGlobalItem(
            AddGlobalItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_ADD_GLOBAL_ITEM, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddGlobalItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.update_global_item
    // ------------------------------------------------------------------

    /** Update a global item (explicit token). */
    public ShopeeApiResponse<UpdateGlobalItemResult> updateGlobalItem(
            UpdateGlobalItemRequest request, long merchantId,
            String accessToken) {
        return updateGlobalItem(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Update a global item; merchant resolved by merchantId. */
    public ShopeeApiResponse<UpdateGlobalItemResult> updateGlobalItem(
            UpdateGlobalItemRequest request, long merchantId) {
        return updateGlobalItem(request, client.registry().target(merchantId));
    }

    /** Update a global item; merchant resolved by alias. */
    public ShopeeApiResponse<UpdateGlobalItemResult> updateGlobalItem(
            UpdateGlobalItemRequest request, String merchantAlias) {
        return updateGlobalItem(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<UpdateGlobalItemResult> updateGlobalItem(
            UpdateGlobalItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_GLOBAL_ITEM, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateGlobalItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.delete_global_item
    // ------------------------------------------------------------------

    /** Delete a global item (explicit token). */
    public ShopeeApiResponse<DeleteGlobalItemResult> deleteGlobalItem(
            DeleteGlobalItemRequest request, long merchantId,
            String accessToken) {
        return deleteGlobalItem(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Delete a global item; merchant resolved by merchantId. */
    public ShopeeApiResponse<DeleteGlobalItemResult> deleteGlobalItem(
            DeleteGlobalItemRequest request, long merchantId) {
        return deleteGlobalItem(request, client.registry().target(merchantId));
    }

    /** Delete a global item; merchant resolved by alias. */
    public ShopeeApiResponse<DeleteGlobalItemResult> deleteGlobalItem(
            DeleteGlobalItemRequest request, String merchantAlias) {
        return deleteGlobalItem(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<DeleteGlobalItemResult> deleteGlobalItem(
            DeleteGlobalItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_DELETE_GLOBAL_ITEM, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DeleteGlobalItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.add_global_model
    // ------------------------------------------------------------------

    /** Add global models under a global item (explicit token). */
    public ShopeeApiResponse<Void> addGlobalModel(AddGlobalModelRequest request,
                                                 long merchantId,
                                                 String accessToken) {
        return addGlobalModel(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Add global models; merchant resolved by merchantId. */
    public ShopeeApiResponse<Void> addGlobalModel(AddGlobalModelRequest request,
                                                 long merchantId) {
        return addGlobalModel(request, client.registry().target(merchantId));
    }

    /** Add global models; merchant resolved by alias. */
    public ShopeeApiResponse<Void> addGlobalModel(AddGlobalModelRequest request,
                                                 String merchantAlias) {
        return addGlobalModel(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<Void> addGlobalModel(
            AddGlobalModelRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_ADD_GLOBAL_MODEL, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.update_global_model
    // ------------------------------------------------------------------

    /** Update the sku settings of global models (explicit token). */
    public ShopeeApiResponse<Void> updateGlobalModel(
            UpdateGlobalModelRequest request, long merchantId,
            String accessToken) {
        return updateGlobalModel(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Update the sku settings of global models; merchant by merchantId. */
    public ShopeeApiResponse<Void> updateGlobalModel(
            UpdateGlobalModelRequest request, long merchantId) {
        return updateGlobalModel(request, client.registry().target(merchantId));
    }

    /** Update the sku settings of global models; merchant by alias. */
    public ShopeeApiResponse<Void> updateGlobalModel(
            UpdateGlobalModelRequest request, String merchantAlias) {
        return updateGlobalModel(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<Void> updateGlobalModel(
            UpdateGlobalModelRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_GLOBAL_MODEL, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.delete_global_model
    // ------------------------------------------------------------------

    /** Delete one global model (explicit token). */
    public ShopeeApiResponse<DeleteGlobalModelResult> deleteGlobalModel(
            DeleteGlobalModelRequest request, long merchantId,
            String accessToken) {
        return deleteGlobalModel(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Delete one global model; merchant resolved by merchantId. */
    public ShopeeApiResponse<DeleteGlobalModelResult> deleteGlobalModel(
            DeleteGlobalModelRequest request, long merchantId) {
        return deleteGlobalModel(request, client.registry().target(merchantId));
    }

    /** Delete one global model; merchant resolved by alias. */
    public ShopeeApiResponse<DeleteGlobalModelResult> deleteGlobalModel(
            DeleteGlobalModelRequest request, String merchantAlias) {
        return deleteGlobalModel(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<DeleteGlobalModelResult> deleteGlobalModel(
            DeleteGlobalModelRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_DELETE_GLOBAL_MODEL, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DeleteGlobalModelResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_global_model_list
    // ------------------------------------------------------------------

    /** Get the tier variations and models of a global item (explicit
     * token). */
    public ShopeeApiResponse<GetGlobalModelListResult> getGlobalModelList(
            GetGlobalModelListRequest request, long merchantId,
            String accessToken) {
        return getGlobalModelList(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Get the tier variations and models; merchant by merchantId. */
    public ShopeeApiResponse<GetGlobalModelListResult> getGlobalModelList(
            GetGlobalModelListRequest request, long merchantId) {
        return getGlobalModelList(request, client.registry().target(merchantId));
    }

    /** Get the tier variations and models; merchant by alias. */
    public ShopeeApiResponse<GetGlobalModelListResult> getGlobalModelList(
            GetGlobalModelListRequest request, String merchantAlias) {
        return getGlobalModelList(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetGlobalModelListResult> getGlobalModelList(
            GetGlobalModelListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_GLOBAL_MODEL_LIST, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetGlobalModelListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.init_tier_variation
    // ------------------------------------------------------------------

    /** Initialize the tier variations and models (explicit token). */
    public ShopeeApiResponse<Void> initTierVariation(
            InitTierVariationRequest request, long merchantId,
            String accessToken) {
        return initTierVariation(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Initialize the tier variations; merchant by merchantId. */
    public ShopeeApiResponse<Void> initTierVariation(
            InitTierVariationRequest request, long merchantId) {
        return initTierVariation(request, client.registry().target(merchantId));
    }

    /** Initialize the tier variations; merchant by alias. */
    public ShopeeApiResponse<Void> initTierVariation(
            InitTierVariationRequest request, String merchantAlias) {
        return initTierVariation(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<Void> initTierVariation(
            InitTierVariationRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_INIT_TIER_VARIATION, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.update_tier_variation
    // ------------------------------------------------------------------

    /** Update the tier variation assignment of models (explicit token). */
    public ShopeeApiResponse<Void> updateTierVariation(
            UpdateTierVariationRequest request, long merchantId,
            String accessToken) {
        return updateTierVariation(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Update the tier variation assignment; merchant by merchantId. */
    public ShopeeApiResponse<Void> updateTierVariation(
            UpdateTierVariationRequest request, long merchantId) {
        return updateTierVariation(
                request, client.registry().target(merchantId));
    }

    /** Update the tier variation assignment; merchant by alias. */
    public ShopeeApiResponse<Void> updateTierVariation(
            UpdateTierVariationRequest request, String merchantAlias) {
        return updateTierVariation(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<Void> updateTierVariation(
            UpdateTierVariationRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_TIER_VARIATION, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_global_item_limit
    // ------------------------------------------------------------------

    /** Get the publish limits of a category (explicit token). */
    public ShopeeApiResponse<GetGlobalItemLimitResult> getGlobalItemLimit(
            GetGlobalItemLimitRequest request, long merchantId,
            String accessToken) {
        return getGlobalItemLimit(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Get the publish limits; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetGlobalItemLimitResult> getGlobalItemLimit(
            GetGlobalItemLimitRequest request, long merchantId) {
        return getGlobalItemLimit(request, client.registry().target(merchantId));
    }

    /** Get the publish limits; merchant resolved by alias. */
    public ShopeeApiResponse<GetGlobalItemLimitResult> getGlobalItemLimit(
            GetGlobalItemLimitRequest request, String merchantAlias) {
        return getGlobalItemLimit(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetGlobalItemLimitResult> getGlobalItemLimit(
            GetGlobalItemLimitRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_GLOBAL_ITEM_LIMIT, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetGlobalItemLimitResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_global_item_list
    // ------------------------------------------------------------------

    /** List the updated global items (explicit token). */
    public ShopeeApiResponse<GetGlobalItemListResult> getGlobalItemList(
            GetGlobalItemListRequest request, long merchantId,
            String accessToken) {
        return getGlobalItemList(request, ShopTarget.of(merchantId, accessToken));
    }

    /** List the updated global items; merchant by merchantId. */
    public ShopeeApiResponse<GetGlobalItemListResult> getGlobalItemList(
            GetGlobalItemListRequest request, long merchantId) {
        return getGlobalItemList(request, client.registry().target(merchantId));
    }

    /** List the updated global items; merchant by alias. */
    public ShopeeApiResponse<GetGlobalItemListResult> getGlobalItemList(
            GetGlobalItemListRequest request, String merchantAlias) {
        return getGlobalItemList(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetGlobalItemListResult> getGlobalItemList(
            GetGlobalItemListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_GLOBAL_ITEM_LIST, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetGlobalItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_global_item_info
    // ------------------------------------------------------------------

    /** Get the details of up to 20 global items (explicit token). */
    public ShopeeApiResponse<GetGlobalItemInfoResult> getGlobalItemInfo(
            GetGlobalItemInfoRequest request, long merchantId,
            String accessToken) {
        return getGlobalItemInfo(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Get the details of global items; merchant by merchantId. */
    public ShopeeApiResponse<GetGlobalItemInfoResult> getGlobalItemInfo(
            GetGlobalItemInfoRequest request, long merchantId) {
        return getGlobalItemInfo(request, client.registry().target(merchantId));
    }

    /** Get the details of global items; merchant by alias. */
    public ShopeeApiResponse<GetGlobalItemInfoResult> getGlobalItemInfo(
            GetGlobalItemInfoRequest request, String merchantAlias) {
        return getGlobalItemInfo(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetGlobalItemInfoResult> getGlobalItemInfo(
            GetGlobalItemInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_GLOBAL_ITEM_INFO, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetGlobalItemInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_global_item_id
    // ------------------------------------------------------------------

    /** Map shop item ids to global item ids (explicit token). */
    public ShopeeApiResponse<GetGlobalItemIdResult> getGlobalItemId(
            GetGlobalItemIdRequest request, long merchantId,
            String accessToken) {
        return getGlobalItemId(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Map shop item ids to global item ids; merchant by merchantId. */
    public ShopeeApiResponse<GetGlobalItemIdResult> getGlobalItemId(
            GetGlobalItemIdRequest request, long merchantId) {
        return getGlobalItemId(request, client.registry().target(merchantId));
    }

    /** Map shop item ids to global item ids; merchant by alias. */
    public ShopeeApiResponse<GetGlobalItemIdResult> getGlobalItemId(
            GetGlobalItemIdRequest request, String merchantAlias) {
        return getGlobalItemId(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetGlobalItemIdResult> getGlobalItemId(
            GetGlobalItemIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_GLOBAL_ITEM_ID, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetGlobalItemIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.create_publish_task
    // ------------------------------------------------------------------

    /** Create a publish task (explicit token). */
    public ShopeeApiResponse<CreatePublishTaskResult> createPublishTask(
            CreatePublishTaskRequest request, long merchantId,
            String accessToken) {
        return createPublishTask(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Create a publish task; merchant resolved by merchantId. */
    public ShopeeApiResponse<CreatePublishTaskResult> createPublishTask(
            CreatePublishTaskRequest request, long merchantId) {
        return createPublishTask(request, client.registry().target(merchantId));
    }

    /** Create a publish task; merchant resolved by alias. */
    public ShopeeApiResponse<CreatePublishTaskResult> createPublishTask(
            CreatePublishTaskRequest request, String merchantAlias) {
        return createPublishTask(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<CreatePublishTaskResult> createPublishTask(
            CreatePublishTaskRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_CREATE_PUBLISH_TASK, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, CreatePublishTaskResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_publishable_shop
    // ------------------------------------------------------------------

    /** List the publishable shops of a global item (explicit token). */
    public ShopeeApiResponse<GetPublishableShopResult> getPublishableShop(
            GetPublishableShopRequest request, long merchantId,
            String accessToken) {
        return getPublishableShop(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** List the publishable shops; merchant by merchantId. */
    public ShopeeApiResponse<GetPublishableShopResult> getPublishableShop(
            GetPublishableShopRequest request, long merchantId) {
        return getPublishableShop(request, client.registry().target(merchantId));
    }

    /** List the publishable shops; merchant by alias. */
    public ShopeeApiResponse<GetPublishableShopResult> getPublishableShop(
            GetPublishableShopRequest request, String merchantAlias) {
        return getPublishableShop(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetPublishableShopResult> getPublishableShop(
            GetPublishableShopRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PUBLISHABLE_SHOP, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetPublishableShopResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_publish_task_result
    // ------------------------------------------------------------------

    /** Query the result of a publish task (explicit token). */
    public ShopeeApiResponse<GetPublishTaskResultResult>
            getPublishTaskResult(GetPublishTaskResultRequest request,
                                 long merchantId, String accessToken) {
        return getPublishTaskResult(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Query the result of a publish task; merchant by merchantId. */
    public ShopeeApiResponse<GetPublishTaskResultResult>
            getPublishTaskResult(GetPublishTaskResultRequest request,
                                 long merchantId) {
        return getPublishTaskResult(
                request, client.registry().target(merchantId));
    }

    /** Query the result of a publish task; merchant by alias. */
    public ShopeeApiResponse<GetPublishTaskResultResult>
            getPublishTaskResult(GetPublishTaskResultRequest request,
                                 String merchantAlias) {
        return getPublishTaskResult(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetPublishTaskResultResult> getPublishTaskResult(
            GetPublishTaskResultRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PUBLISH_TASK_RESULT, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetPublishTaskResultResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_published_list
    // ------------------------------------------------------------------

    /** List the published items of a global item (explicit token). */
    public ShopeeApiResponse<GetPublishedListResult> getPublishedList(
            GetPublishedListRequest request, long merchantId,
            String accessToken) {
        return getPublishedList(request, ShopTarget.of(merchantId, accessToken));
    }

    /** List the published items; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetPublishedListResult> getPublishedList(
            GetPublishedListRequest request, long merchantId) {
        return getPublishedList(request, client.registry().target(merchantId));
    }

    /** List the published items; merchant resolved by alias. */
    public ShopeeApiResponse<GetPublishedListResult> getPublishedList(
            GetPublishedListRequest request, String merchantAlias) {
        return getPublishedList(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetPublishedListResult> getPublishedList(
            GetPublishedListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_PUBLISHED_LIST, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetPublishedListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.update_price
    // ------------------------------------------------------------------

    /** Update the prices of global models (explicit token). */
    public ShopeeApiResponse<Void> updatePrice(UpdatePriceRequest request,
                                               long merchantId,
                                               String accessToken) {
        return updatePrice(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Update the prices of global models; merchant by merchantId. */
    public ShopeeApiResponse<Void> updatePrice(UpdatePriceRequest request,
                                               long merchantId) {
        return updatePrice(request, client.registry().target(merchantId));
    }

    /** Update the prices of global models; merchant by alias. */
    public ShopeeApiResponse<Void> updatePrice(UpdatePriceRequest request,
                                               String merchantAlias) {
        return updatePrice(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<Void> updatePrice(UpdatePriceRequest request,
                                                ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_PRICE, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.update_stock
    // ------------------------------------------------------------------

    /** Update the stocks of global models (explicit token). */
    public ShopeeApiResponse<Void> updateStock(UpdateStockRequest request,
                                               long merchantId,
                                               String accessToken) {
        return updateStock(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Update the stocks of global models; merchant by merchantId. */
    public ShopeeApiResponse<Void> updateStock(UpdateStockRequest request,
                                               long merchantId) {
        return updateStock(request, client.registry().target(merchantId));
    }

    /** Update the stocks of global models; merchant by alias. */
    public ShopeeApiResponse<Void> updateStock(UpdateStockRequest request,
                                               String merchantAlias) {
        return updateStock(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<Void> updateStock(UpdateStockRequest request,
                                                ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_STOCK, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.set_sync_field
    // ------------------------------------------------------------------

    /** Set the sync fields per shop (explicit token). */
    public ShopeeApiResponse<Void> setSyncField(SetSyncFieldRequest request,
                                                long merchantId,
                                                String accessToken) {
        return setSyncField(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Set the sync fields per shop; merchant by merchantId. */
    public ShopeeApiResponse<Void> setSyncField(SetSyncFieldRequest request,
                                                long merchantId) {
        return setSyncField(request, client.registry().target(merchantId));
    }

    /** Set the sync fields per shop; merchant by alias. */
    public ShopeeApiResponse<Void> setSyncField(SetSyncFieldRequest request,
                                                String merchantAlias) {
        return setSyncField(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<Void> setSyncField(SetSyncFieldRequest request,
                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_SET_SYNC_FIELD, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.update_size_chart
    // ------------------------------------------------------------------

    /** Set the size chart image of a global item (explicit token). */
    public ShopeeApiResponse<Void> updateSizeChart(
            UpdateSizeChartRequest request, long merchantId,
            String accessToken) {
        return updateSizeChart(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Set the size chart image; merchant resolved by merchantId. */
    public ShopeeApiResponse<Void> updateSizeChart(
            UpdateSizeChartRequest request, long merchantId) {
        return updateSizeChart(request, client.registry().target(merchantId));
    }

    /** Set the size chart image; merchant resolved by alias. */
    public ShopeeApiResponse<Void> updateSizeChart(
            UpdateSizeChartRequest request, String merchantAlias) {
        return updateSizeChart(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<Void> updateSizeChart(
            UpdateSizeChartRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_SIZE_CHART, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_category
    // ------------------------------------------------------------------

    /** List the category tree (explicit token). */
    public ShopeeApiResponse<GetCategoryResult> getCategory(
            GetCategoryRequest request, long merchantId, String accessToken) {
        return getCategory(request, ShopTarget.of(merchantId, accessToken));
    }

    /** List the category tree; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetCategoryResult> getCategory(
            GetCategoryRequest request, long merchantId) {
        return getCategory(request, client.registry().target(merchantId));
    }

    /** List the category tree; merchant resolved by alias. */
    public ShopeeApiResponse<GetCategoryResult> getCategory(
            GetCategoryRequest request, String merchantAlias) {
        return getCategory(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetCategoryResult> getCategory(
            GetCategoryRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_CATEGORY,
                ApiType.MERCHANT, target.getScopeId(),
                request.toQueryParams());
        return client.execute(target, apiRequest, GetCategoryResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_attribute_tree
    // ------------------------------------------------------------------

    /** Get the attribute trees of up to 20 categories (explicit token). */
    public ShopeeApiResponse<GetAttributeTreeResult> getAttributeTree(
            GetAttributeTreeRequest request, long merchantId,
            String accessToken) {
        return getAttributeTree(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Get the attribute trees; merchant resolved by merchantId. */
    public ShopeeApiResponse<GetAttributeTreeResult> getAttributeTree(
            GetAttributeTreeRequest request, long merchantId) {
        return getAttributeTree(request, client.registry().target(merchantId));
    }

    /** Get the attribute trees; merchant resolved by alias. */
    public ShopeeApiResponse<GetAttributeTreeResult> getAttributeTree(
            GetAttributeTreeRequest request, String merchantAlias) {
        return getAttributeTree(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetAttributeTreeResult> getAttributeTree(
            GetAttributeTreeRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_ATTRIBUTE_TREE, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetAttributeTreeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_brand_list
    // ------------------------------------------------------------------

    /** List the brands of a category (explicit token). */
    public ShopeeApiResponse<GetBrandListResult> getBrandList(
            GetBrandListRequest request, long merchantId, String accessToken) {
        return getBrandList(request, ShopTarget.of(merchantId, accessToken));
    }

    /** List the brands of a category; merchant by merchantId. */
    public ShopeeApiResponse<GetBrandListResult> getBrandList(
            GetBrandListRequest request, long merchantId) {
        return getBrandList(request, client.registry().target(merchantId));
    }

    /** List the brands of a category; merchant by alias. */
    public ShopeeApiResponse<GetBrandListResult> getBrandList(
            GetBrandListRequest request, String merchantAlias) {
        return getBrandList(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetBrandListResult> getBrandList(
            GetBrandListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BRAND_LIST,
                ApiType.MERCHANT, target.getScopeId(),
                request.toQueryParams());
        return client.execute(target, apiRequest, GetBrandListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.support_size_chart
    // ------------------------------------------------------------------

    /** Check whether a category supports size charts (explicit token). */
    public ShopeeApiResponse<SupportSizeChartResult> supportSizeChart(
            SupportSizeChartRequest request, long merchantId,
            String accessToken) {
        return supportSizeChart(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Check size chart support; merchant resolved by merchantId. */
    public ShopeeApiResponse<SupportSizeChartResult> supportSizeChart(
            SupportSizeChartRequest request, long merchantId) {
        return supportSizeChart(request, client.registry().target(merchantId));
    }

    /** Check size chart support; merchant resolved by alias. */
    public ShopeeApiResponse<SupportSizeChartResult> supportSizeChart(
            SupportSizeChartRequest request, String merchantAlias) {
        return supportSizeChart(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<SupportSizeChartResult> supportSizeChart(
            SupportSizeChartRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_SUPPORT_SIZE_CHART, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, SupportSizeChartResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_size_chart_detail
    // ------------------------------------------------------------------

    /** Get the template of a size chart (explicit token). */
    public ShopeeApiResponse<GetSizeChartDetailResult> getSizeChartDetail(
            GetSizeChartDetailRequest request, long merchantId,
            String accessToken) {
        return getSizeChartDetail(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Get the template of a size chart; merchant by merchantId. */
    public ShopeeApiResponse<GetSizeChartDetailResult> getSizeChartDetail(
            GetSizeChartDetailRequest request, long merchantId) {
        return getSizeChartDetail(request, client.registry().target(merchantId));
    }

    /** Get the template of a size chart; merchant by alias. */
    public ShopeeApiResponse<GetSizeChartDetailResult> getSizeChartDetail(
            GetSizeChartDetailRequest request, String merchantAlias) {
        return getSizeChartDetail(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetSizeChartDetailResult> getSizeChartDetail(
            GetSizeChartDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_SIZE_CHART_DETAIL, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSizeChartDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_size_chart_list
    // ------------------------------------------------------------------

    /** List the template size charts of a category (explicit token). */
    public ShopeeApiResponse<GetSizeChartListResult> getSizeChartList(
            GetSizeChartListRequest request, long merchantId,
            String accessToken) {
        return getSizeChartList(request, ShopTarget.of(merchantId, accessToken));
    }

    /** List the template size charts; merchant by merchantId. */
    public ShopeeApiResponse<GetSizeChartListResult> getSizeChartList(
            GetSizeChartListRequest request, long merchantId) {
        return getSizeChartList(request, client.registry().target(merchantId));
    }

    /** List the template size charts; merchant by alias. */
    public ShopeeApiResponse<GetSizeChartListResult> getSizeChartList(
            GetSizeChartListRequest request, String merchantAlias) {
        return getSizeChartList(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetSizeChartListResult> getSizeChartList(
            GetSizeChartListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_SIZE_CHART_LIST, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSizeChartListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_variations
    // ------------------------------------------------------------------

    /** Get the standardise variations of a leaf category (explicit
     * token). */
    public ShopeeApiResponse<GetVariationsResult> getVariations(
            GetVariationsRequest request, long merchantId, String accessToken) {
        return getVariations(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Get the standardise variations; merchant by merchantId. */
    public ShopeeApiResponse<GetVariationsResult> getVariations(
            GetVariationsRequest request, long merchantId) {
        return getVariations(request, client.registry().target(merchantId));
    }

    /** Get the standardise variations; merchant by alias. */
    public ShopeeApiResponse<GetVariationsResult> getVariations(
            GetVariationsRequest request, String merchantAlias) {
        return getVariations(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetVariationsResult> getVariations(
            GetVariationsRequest request, ShopTarget target) {
        // This endpoint carries the result in the "data" field.
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_VARIATIONS).apiType(ApiType.MERCHANT)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .queryParams(request.toQueryParams())
                .dataField("data")
                .build();
        return client.execute(target, apiRequest, GetVariationsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.search_global_attribute_value_list
    // ------------------------------------------------------------------

    /** Search attribute values by name (explicit token). */
    public ShopeeApiResponse<SearchGlobalAttributeValueListResult>
            searchGlobalAttributeValueList(
                    SearchGlobalAttributeValueListRequest request,
                    long merchantId, String accessToken) {
        return searchGlobalAttributeValueList(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Search attribute values by name; merchant by merchantId. */
    public ShopeeApiResponse<SearchGlobalAttributeValueListResult>
            searchGlobalAttributeValueList(
                    SearchGlobalAttributeValueListRequest request,
                    long merchantId) {
        return searchGlobalAttributeValueList(
                request, client.registry().target(merchantId));
    }

    /** Search attribute values by name; merchant by alias. */
    public ShopeeApiResponse<SearchGlobalAttributeValueListResult>
            searchGlobalAttributeValueList(
                    SearchGlobalAttributeValueListRequest request,
                    String merchantAlias) {
        return searchGlobalAttributeValueList(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<SearchGlobalAttributeValueListResult>
            searchGlobalAttributeValueList(
                    SearchGlobalAttributeValueListRequest request,
                    ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_SEARCH_GLOBAL_ATTRIBUTE_VALUE_LIST, ApiType.MERCHANT,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                SearchGlobalAttributeValueListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_local_adjustment_rate
    // ------------------------------------------------------------------

    /** Get the local adjustment rate of a shop (explicit token). */
    public ShopeeApiResponse<GetLocalAdjustmentRateResult>
            getLocalAdjustmentRate(GetLocalAdjustmentRateRequest request,
                                   long merchantId, String accessToken) {
        return getLocalAdjustmentRate(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Get the local adjustment rate; merchant by merchantId. */
    public ShopeeApiResponse<GetLocalAdjustmentRateResult>
            getLocalAdjustmentRate(GetLocalAdjustmentRateRequest request,
                                   long merchantId) {
        return getLocalAdjustmentRate(
                request, client.registry().target(merchantId));
    }

    /** Get the local adjustment rate; merchant by alias. */
    public ShopeeApiResponse<GetLocalAdjustmentRateResult>
            getLocalAdjustmentRate(GetLocalAdjustmentRateRequest request,
                                   String merchantAlias) {
        return getLocalAdjustmentRate(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetLocalAdjustmentRateResult>
            getLocalAdjustmentRate(GetLocalAdjustmentRateRequest request,
                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_LOCAL_ADJUSTMENT_RATE, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetLocalAdjustmentRateResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.category_recommend
    // ------------------------------------------------------------------

    /** Recommend categories for an item (explicit token). */
    public ShopeeApiResponse<CategoryRecommendResult> categoryRecommend(
            CategoryRecommendRequest request, long merchantId,
            String accessToken) {
        return categoryRecommend(request, ShopTarget.of(merchantId, accessToken));
    }

    /** Recommend categories; merchant resolved by merchantId. */
    public ShopeeApiResponse<CategoryRecommendResult> categoryRecommend(
            CategoryRecommendRequest request, long merchantId) {
        return categoryRecommend(request, client.registry().target(merchantId));
    }

    /** Recommend categories; merchant resolved by alias. */
    public ShopeeApiResponse<CategoryRecommendResult> categoryRecommend(
            CategoryRecommendRequest request, String merchantAlias) {
        return categoryRecommend(request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<CategoryRecommendResult> categoryRecommend(
            CategoryRecommendRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_CATEGORY_RECOMMEND, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, CategoryRecommendResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_recommend_attribute
    // ------------------------------------------------------------------

    /** Recommend attribute values for an item (explicit token). */
    public ShopeeApiResponse<GetRecommendAttributeResult>
            getRecommendAttribute(GetRecommendAttributeRequest request,
                                  long merchantId, String accessToken) {
        return getRecommendAttribute(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Recommend attribute values; merchant by merchantId. */
    public ShopeeApiResponse<GetRecommendAttributeResult>
            getRecommendAttribute(GetRecommendAttributeRequest request,
                                  long merchantId) {
        return getRecommendAttribute(
                request, client.registry().target(merchantId));
    }

    /** Recommend attribute values; merchant by alias. */
    public ShopeeApiResponse<GetRecommendAttributeResult>
            getRecommendAttribute(GetRecommendAttributeRequest request,
                                  String merchantAlias) {
        return getRecommendAttribute(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetRecommendAttributeResult>
            getRecommendAttribute(GetRecommendAttributeRequest request,
                                  ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_RECOMMEND_ATTRIBUTE, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetRecommendAttributeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.global_product.get_shop_publishable_status
    // ------------------------------------------------------------------

    /** Page through the shop publishable statuses (explicit token). */
    public ShopeeApiResponse<GetShopPublishableStatusResult>
            getShopPublishableStatus(GetShopPublishableStatusRequest request,
                                     long merchantId, String accessToken) {
        return getShopPublishableStatus(
                request, ShopTarget.of(merchantId, accessToken));
    }

    /** Page through the shop publishable statuses; merchant by merchantId. */
    public ShopeeApiResponse<GetShopPublishableStatusResult>
            getShopPublishableStatus(GetShopPublishableStatusRequest request,
                                     long merchantId) {
        return getShopPublishableStatus(
                request, client.registry().target(merchantId));
    }

    /** Page through the shop publishable statuses; merchant by alias. */
    public ShopeeApiResponse<GetShopPublishableStatusResult>
            getShopPublishableStatus(GetShopPublishableStatusRequest request,
                                     String merchantAlias) {
        return getShopPublishableStatus(
                request, client.registry().target(merchantAlias));
    }

    private ShopeeApiResponse<GetShopPublishableStatusResult>
            getShopPublishableStatus(GetShopPublishableStatusRequest request,
                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_SHOP_PUBLISHABLE_STATUS, ApiType.MERCHANT,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest,
                GetShopPublishableStatusResult.class);
    }
}