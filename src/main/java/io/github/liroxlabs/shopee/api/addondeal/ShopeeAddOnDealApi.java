package io.github.liroxlabs.shopee.api.addondeal;

import io.github.liroxlabs.shopee.api.addondeal.model.request.AddAddOnDealMainItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.AddAddOnDealRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.AddAddOnDealSubItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.DeleteAddOnDealMainItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.DeleteAddOnDealRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.DeleteAddOnDealSubItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.EndAddOnDealRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.GetAddOnDealIdRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.GetAddOnDealListRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.UpdateAddOnDealMainItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.UpdateAddOnDealRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.request.UpdateAddOnDealSubItemRequest;
import io.github.liroxlabs.shopee.api.addondeal.model.response.AddAddOnDealSubItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.AddOnDealIdResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.AddOnDealInfoResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.AddOnDealMainItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.DeleteAddOnDealMainItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.DeleteAddOnDealSubItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.GetAddOnDealListResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.GetAddOnDealSubItemResult;
import io.github.liroxlabs.shopee.api.addondeal.model.response.UpdateAddOnDealSubItemResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.add_on_deal.*} (Add-On Deal) endpoints of the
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
 * <p>Implements the following 14 endpoints:
 * <ul>
 *   <li>{@code v2.add_on_deal.add_add_on_deal}</li>
 *   <li>{@code v2.add_on_deal.add_add_on_deal_main_item}</li>
 *   <li>{@code v2.add_on_deal.add_add_on_deal_sub_item}</li>
 *   <li>{@code v2.add_on_deal.delete_add_on_deal}</li>
 *   <li>{@code v2.add_on_deal.delete_add_on_deal_main_item}</li>
 *   <li>{@code v2.add_on_deal.delete_add_on_deal_sub_item}</li>
 *   <li>{@code v2.add_on_deal.get_add_on_deal_list}</li>
 *   <li>{@code v2.add_on_deal.get_add_on_deal}</li>
 *   <li>{@code v2.add_on_deal.get_add_on_deal_main_item}</li>
 *   <li>{@code v2.add_on_deal.get_add_on_deal_sub_item}</li>
 *   <li>{@code v2.add_on_deal.update_add_on_deal}</li>
 *   <li>{@code v2.add_on_deal.update_add_on_deal_main_item}</li>
 *   <li>{@code v2.add_on_deal.update_add_on_deal_sub_item}</li>
 *   <li>{@code v2.add_on_deal.end_add_on_deal}</li>
 * </ul>
 */
public class ShopeeAddOnDealApi {

    private static final String PATH_ADD_ADD_ON_DEAL =
            "/api/v2/add_on_deal/add_add_on_deal";
    private static final String PATH_ADD_ADD_ON_DEAL_MAIN_ITEM =
            "/api/v2/add_on_deal/add_add_on_deal_main_item";
    private static final String PATH_ADD_ADD_ON_DEAL_SUB_ITEM =
            "/api/v2/add_on_deal/add_add_on_deal_sub_item";
    private static final String PATH_DELETE_ADD_ON_DEAL =
            "/api/v2/add_on_deal/delete_add_on_deal";
    private static final String PATH_DELETE_ADD_ON_DEAL_MAIN_ITEM =
            "/api/v2/add_on_deal/delete_add_on_deal_main_item";
    private static final String PATH_DELETE_ADD_ON_DEAL_SUB_ITEM =
            "/api/v2/add_on_deal/delete_add_on_deal_sub_item";
    private static final String PATH_GET_ADD_ON_DEAL_LIST =
            "/api/v2/add_on_deal/get_add_on_deal_list";
    private static final String PATH_GET_ADD_ON_DEAL =
            "/api/v2/add_on_deal/get_add_on_deal";
    private static final String PATH_GET_ADD_ON_DEAL_MAIN_ITEM =
            "/api/v2/add_on_deal/get_add_on_deal_main_item";
    private static final String PATH_GET_ADD_ON_DEAL_SUB_ITEM =
            "/api/v2/add_on_deal/get_add_on_deal_sub_item";
    private static final String PATH_UPDATE_ADD_ON_DEAL =
            "/api/v2/add_on_deal/update_add_on_deal";
    private static final String PATH_UPDATE_ADD_ON_DEAL_MAIN_ITEM =
            "/api/v2/add_on_deal/update_add_on_deal_main_item";
    private static final String PATH_UPDATE_ADD_ON_DEAL_SUB_ITEM =
            "/api/v2/add_on_deal/update_add_on_deal_sub_item";
    private static final String PATH_END_ADD_ON_DEAL =
            "/api/v2/add_on_deal/end_add_on_deal";

    private final ShopeeClient client;

    public ShopeeAddOnDealApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.add_add_on_deal
    // ------------------------------------------------------------------

    /** Create an add on deal activity (explicit access token). */
    public ShopeeApiResponse<AddOnDealIdResult> addAddOnDeal(
            AddAddOnDealRequest request, long shopId, String accessToken) {
        return addAddOnDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create an add on deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<AddOnDealIdResult> addAddOnDeal(
            AddAddOnDealRequest request, long shopId) {
        return addAddOnDeal(request, client.registry().target(shopId));
    }

    /** Create an add on deal activity; shop resolved by alias. */
    public ShopeeApiResponse<AddOnDealIdResult> addAddOnDeal(
            AddAddOnDealRequest request, String shopAlias) {
        return addAddOnDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddOnDealIdResult> addAddOnDeal(
            AddAddOnDealRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_ADD_ON_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddOnDealIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.add_add_on_deal_main_item
    // ------------------------------------------------------------------

    /** Add main items to an add on deal (explicit access token). */
    public ShopeeApiResponse<AddOnDealMainItemResult> addAddOnDealMainItem(
            AddAddOnDealMainItemRequest request, long shopId, String accessToken) {
        return addAddOnDealMainItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add main items to an add on deal; shop resolved by shopId. */
    public ShopeeApiResponse<AddOnDealMainItemResult> addAddOnDealMainItem(
            AddAddOnDealMainItemRequest request, long shopId) {
        return addAddOnDealMainItem(request, client.registry().target(shopId));
    }

    /** Add main items to an add on deal; shop resolved by alias. */
    public ShopeeApiResponse<AddOnDealMainItemResult> addAddOnDealMainItem(
            AddAddOnDealMainItemRequest request, String shopAlias) {
        return addAddOnDealMainItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddOnDealMainItemResult> addAddOnDealMainItem(
            AddAddOnDealMainItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_ADD_ADD_ON_DEAL_MAIN_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toPayload());
        return client.execute(target, apiRequest, AddOnDealMainItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.add_add_on_deal_sub_item
    // ------------------------------------------------------------------

    /** Add sub items to an add on deal (explicit access token). */
    public ShopeeApiResponse<AddAddOnDealSubItemResult> addAddOnDealSubItem(
            AddAddOnDealSubItemRequest request, long shopId, String accessToken) {
        return addAddOnDealSubItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add sub items to an add on deal; shop resolved by shopId. */
    public ShopeeApiResponse<AddAddOnDealSubItemResult> addAddOnDealSubItem(
            AddAddOnDealSubItemRequest request, long shopId) {
        return addAddOnDealSubItem(request, client.registry().target(shopId));
    }

    /** Add sub items to an add on deal; shop resolved by alias. */
    public ShopeeApiResponse<AddAddOnDealSubItemResult> addAddOnDealSubItem(
            AddAddOnDealSubItemRequest request, String shopAlias) {
        return addAddOnDealSubItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddAddOnDealSubItemResult> addAddOnDealSubItem(
            AddAddOnDealSubItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_ADD_ADD_ON_DEAL_SUB_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toPayload());
        return client.execute(target, apiRequest, AddAddOnDealSubItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.delete_add_on_deal
    // ------------------------------------------------------------------

    /** Delete an add on deal activity (explicit access token). */
    public ShopeeApiResponse<AddOnDealIdResult> deleteAddOnDeal(
            DeleteAddOnDealRequest request, long shopId, String accessToken) {
        return deleteAddOnDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete an add on deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<AddOnDealIdResult> deleteAddOnDeal(
            DeleteAddOnDealRequest request, long shopId) {
        return deleteAddOnDeal(request, client.registry().target(shopId));
    }

    /** Delete an add on deal activity; shop resolved by alias. */
    public ShopeeApiResponse<AddOnDealIdResult> deleteAddOnDeal(
            DeleteAddOnDealRequest request, String shopAlias) {
        return deleteAddOnDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddOnDealIdResult> deleteAddOnDeal(
            DeleteAddOnDealRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_ADD_ON_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddOnDealIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.delete_add_on_deal_main_item
    // ------------------------------------------------------------------

    /** Delete main items from an add on deal (explicit access token). */
    public ShopeeApiResponse<DeleteAddOnDealMainItemResult> deleteAddOnDealMainItem(
            DeleteAddOnDealMainItemRequest request, long shopId, String accessToken) {
        return deleteAddOnDealMainItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete main items from an add on deal; shop resolved by shopId. */
    public ShopeeApiResponse<DeleteAddOnDealMainItemResult> deleteAddOnDealMainItem(
            DeleteAddOnDealMainItemRequest request, long shopId) {
        return deleteAddOnDealMainItem(request, client.registry().target(shopId));
    }

    /** Delete main items from an add on deal; shop resolved by alias. */
    public ShopeeApiResponse<DeleteAddOnDealMainItemResult> deleteAddOnDealMainItem(
            DeleteAddOnDealMainItemRequest request, String shopAlias) {
        return deleteAddOnDealMainItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DeleteAddOnDealMainItemResult> deleteAddOnDealMainItem(
            DeleteAddOnDealMainItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_DELETE_ADD_ON_DEAL_MAIN_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toPayload());
        return client.execute(target, apiRequest, DeleteAddOnDealMainItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.delete_add_on_deal_sub_item
    // ------------------------------------------------------------------

    /** Delete sub items from an add on deal (explicit access token). */
    public ShopeeApiResponse<DeleteAddOnDealSubItemResult> deleteAddOnDealSubItem(
            DeleteAddOnDealSubItemRequest request, long shopId, String accessToken) {
        return deleteAddOnDealSubItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete sub items from an add on deal; shop resolved by shopId. */
    public ShopeeApiResponse<DeleteAddOnDealSubItemResult> deleteAddOnDealSubItem(
            DeleteAddOnDealSubItemRequest request, long shopId) {
        return deleteAddOnDealSubItem(request, client.registry().target(shopId));
    }

    /** Delete sub items from an add on deal; shop resolved by alias. */
    public ShopeeApiResponse<DeleteAddOnDealSubItemResult> deleteAddOnDealSubItem(
            DeleteAddOnDealSubItemRequest request, String shopAlias) {
        return deleteAddOnDealSubItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DeleteAddOnDealSubItemResult> deleteAddOnDealSubItem(
            DeleteAddOnDealSubItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_DELETE_ADD_ON_DEAL_SUB_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toPayload());
        return client.execute(target, apiRequest, DeleteAddOnDealSubItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.get_add_on_deal_list
    // ------------------------------------------------------------------

    /** Get the add on deal list (explicit access token). */
    public ShopeeApiResponse<GetAddOnDealListResult> getAddOnDealList(
            GetAddOnDealListRequest request, long shopId, String accessToken) {
        return getAddOnDealList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the add on deal list; shop resolved by shopId. */
    public ShopeeApiResponse<GetAddOnDealListResult> getAddOnDealList(
            GetAddOnDealListRequest request, long shopId) {
        return getAddOnDealList(request, client.registry().target(shopId));
    }

    /** Get the add on deal list; shop resolved by alias. */
    public ShopeeApiResponse<GetAddOnDealListResult> getAddOnDealList(
            GetAddOnDealListRequest request, String shopAlias) {
        return getAddOnDealList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAddOnDealListResult> getAddOnDealList(
            GetAddOnDealListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ADD_ON_DEAL_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetAddOnDealListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.get_add_on_deal
    // ------------------------------------------------------------------

    /** Get an add on deal activity (explicit access token). */
    public ShopeeApiResponse<AddOnDealInfoResult> getAddOnDeal(
            GetAddOnDealIdRequest request, long shopId, String accessToken) {
        return getAddOnDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get an add on deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<AddOnDealInfoResult> getAddOnDeal(
            GetAddOnDealIdRequest request, long shopId) {
        return getAddOnDeal(request, client.registry().target(shopId));
    }

    /** Get an add on deal activity; shop resolved by alias. */
    public ShopeeApiResponse<AddOnDealInfoResult> getAddOnDeal(
            GetAddOnDealIdRequest request, String shopAlias) {
        return getAddOnDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddOnDealInfoResult> getAddOnDeal(
            GetAddOnDealIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ADD_ON_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, AddOnDealInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.get_add_on_deal_main_item
    // ------------------------------------------------------------------

    /** Get the main items of an add on deal (explicit access token). */
    public ShopeeApiResponse<AddOnDealMainItemResult> getAddOnDealMainItem(
            GetAddOnDealIdRequest request, long shopId, String accessToken) {
        return getAddOnDealMainItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the main items of an add on deal; shop resolved by shopId. */
    public ShopeeApiResponse<AddOnDealMainItemResult> getAddOnDealMainItem(
            GetAddOnDealIdRequest request, long shopId) {
        return getAddOnDealMainItem(request, client.registry().target(shopId));
    }

    /** Get the main items of an add on deal; shop resolved by alias. */
    public ShopeeApiResponse<AddOnDealMainItemResult> getAddOnDealMainItem(
            GetAddOnDealIdRequest request, String shopAlias) {
        return getAddOnDealMainItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddOnDealMainItemResult> getAddOnDealMainItem(
            GetAddOnDealIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(
                PATH_GET_ADD_ON_DEAL_MAIN_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toQueryParams());
        return client.execute(target, apiRequest, AddOnDealMainItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.get_add_on_deal_sub_item
    // ------------------------------------------------------------------

    /** Get the sub items of an add on deal (explicit access token). */
    public ShopeeApiResponse<GetAddOnDealSubItemResult> getAddOnDealSubItem(
            GetAddOnDealIdRequest request, long shopId, String accessToken) {
        return getAddOnDealSubItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the sub items of an add on deal; shop resolved by shopId. */
    public ShopeeApiResponse<GetAddOnDealSubItemResult> getAddOnDealSubItem(
            GetAddOnDealIdRequest request, long shopId) {
        return getAddOnDealSubItem(request, client.registry().target(shopId));
    }

    /** Get the sub items of an add on deal; shop resolved by alias. */
    public ShopeeApiResponse<GetAddOnDealSubItemResult> getAddOnDealSubItem(
            GetAddOnDealIdRequest request, String shopAlias) {
        return getAddOnDealSubItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAddOnDealSubItemResult> getAddOnDealSubItem(
            GetAddOnDealIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ADD_ON_DEAL_SUB_ITEM,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetAddOnDealSubItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.update_add_on_deal
    // ------------------------------------------------------------------

    /** Update an add on deal activity (explicit access token). */
    public ShopeeApiResponse<AddOnDealInfoResult> updateAddOnDeal(
            UpdateAddOnDealRequest request, long shopId, String accessToken) {
        return updateAddOnDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update an add on deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<AddOnDealInfoResult> updateAddOnDeal(
            UpdateAddOnDealRequest request, long shopId) {
        return updateAddOnDeal(request, client.registry().target(shopId));
    }

    /** Update an add on deal activity; shop resolved by alias. */
    public ShopeeApiResponse<AddOnDealInfoResult> updateAddOnDeal(
            UpdateAddOnDealRequest request, String shopAlias) {
        return updateAddOnDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddOnDealInfoResult> updateAddOnDeal(
            UpdateAddOnDealRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_ADD_ON_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddOnDealInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.update_add_on_deal_main_item
    // ------------------------------------------------------------------

    /** Update the main items of an add on deal (explicit access token). */
    public ShopeeApiResponse<AddOnDealMainItemResult> updateAddOnDealMainItem(
            UpdateAddOnDealMainItemRequest request, long shopId, String accessToken) {
        return updateAddOnDealMainItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the main items of an add on deal; shop resolved by shopId. */
    public ShopeeApiResponse<AddOnDealMainItemResult> updateAddOnDealMainItem(
            UpdateAddOnDealMainItemRequest request, long shopId) {
        return updateAddOnDealMainItem(request, client.registry().target(shopId));
    }

    /** Update the main items of an add on deal; shop resolved by alias. */
    public ShopeeApiResponse<AddOnDealMainItemResult> updateAddOnDealMainItem(
            UpdateAddOnDealMainItemRequest request, String shopAlias) {
        return updateAddOnDealMainItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddOnDealMainItemResult> updateAddOnDealMainItem(
            UpdateAddOnDealMainItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_ADD_ON_DEAL_MAIN_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toPayload());
        return client.execute(target, apiRequest, AddOnDealMainItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.update_add_on_deal_sub_item
    // ------------------------------------------------------------------

    /** Update the sub items of an add on deal (explicit access token). */
    public ShopeeApiResponse<UpdateAddOnDealSubItemResult> updateAddOnDealSubItem(
            UpdateAddOnDealSubItemRequest request, long shopId, String accessToken) {
        return updateAddOnDealSubItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the sub items of an add on deal; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateAddOnDealSubItemResult> updateAddOnDealSubItem(
            UpdateAddOnDealSubItemRequest request, long shopId) {
        return updateAddOnDealSubItem(request, client.registry().target(shopId));
    }

    /** Update the sub items of an add on deal; shop resolved by alias. */
    public ShopeeApiResponse<UpdateAddOnDealSubItemResult> updateAddOnDealSubItem(
            UpdateAddOnDealSubItemRequest request, String shopAlias) {
        return updateAddOnDealSubItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateAddOnDealSubItemResult> updateAddOnDealSubItem(
            UpdateAddOnDealSubItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(
                PATH_UPDATE_ADD_ON_DEAL_SUB_ITEM, ApiType.SHOP, target.getScopeId(),
                request.toPayload());
        return client.execute(target, apiRequest, UpdateAddOnDealSubItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.add_on_deal.end_add_on_deal
    // ------------------------------------------------------------------

    /** End an add on deal activity (explicit access token). */
    public ShopeeApiResponse<AddOnDealIdResult> endAddOnDeal(
            EndAddOnDealRequest request, long shopId, String accessToken) {
        return endAddOnDeal(request, ShopTarget.of(shopId, accessToken));
    }

    /** End an add on deal activity; shop resolved by shopId. */
    public ShopeeApiResponse<AddOnDealIdResult> endAddOnDeal(
            EndAddOnDealRequest request, long shopId) {
        return endAddOnDeal(request, client.registry().target(shopId));
    }

    /** End an add on deal activity; shop resolved by alias. */
    public ShopeeApiResponse<AddOnDealIdResult> endAddOnDeal(
            EndAddOnDealRequest request, String shopAlias) {
        return endAddOnDeal(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddOnDealIdResult> endAddOnDeal(
            EndAddOnDealRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_END_ADD_ON_DEAL,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddOnDealIdResult.class);
    }
}