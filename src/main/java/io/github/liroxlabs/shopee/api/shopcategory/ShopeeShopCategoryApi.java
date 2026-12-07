package io.github.liroxlabs.shopee.api.shopcategory;

import io.github.liroxlabs.shopee.api.shopcategory.model.request.AddItemListRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.AddShopCategoryRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.DeleteItemListRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.DeleteShopCategoryRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.GetItemListRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.GetShopCategoryListRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.request.UpdateShopCategoryRequest;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.AddShopCategoryResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.DeleteShopCategoryResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.GetItemListResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.GetShopCategoryListResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.ShopCategoryItemListResult;
import io.github.liroxlabs.shopee.api.shopcategory.model.response.UpdateShopCategoryResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.shop_category.*} (ShopCategory) endpoints of
 * the Shopee Open Platform.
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
 * <p>Implements the following 7 endpoints:
 * <ul>
 *   <li>{@code v2.shop_category.add_shop_category}</li>
 *   <li>{@code v2.shop_category.get_shop_category_list}</li>
 *   <li>{@code v2.shop_category.delete_shop_category}</li>
 *   <li>{@code v2.shop_category.update_shop_category}</li>
 *   <li>{@code v2.shop_category.add_item_list}</li>
 *   <li>{@code v2.shop_category.get_item_list}</li>
 *   <li>{@code v2.shop_category.delete_item_list}</li>
 * </ul>
 */
public class ShopeeShopCategoryApi {

    private static final String PATH_ADD_SHOP_CATEGORY =
            "/api/v2/shop_category/add_shop_category";
    private static final String PATH_GET_SHOP_CATEGORY_LIST =
            "/api/v2/shop_category/get_shop_category_list";
    private static final String PATH_DELETE_SHOP_CATEGORY =
            "/api/v2/shop_category/delete_shop_category";
    private static final String PATH_UPDATE_SHOP_CATEGORY =
            "/api/v2/shop_category/update_shop_category";
    private static final String PATH_ADD_ITEM_LIST =
            "/api/v2/shop_category/add_item_list";
    private static final String PATH_GET_ITEM_LIST =
            "/api/v2/shop_category/get_item_list";
    private static final String PATH_DELETE_ITEM_LIST =
            "/api/v2/shop_category/delete_item_list";

    private final ShopeeClient client;

    public ShopeeShopCategoryApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.shop_category.add_shop_category
    // ------------------------------------------------------------------

    /** Add an in-shop category (explicit access token). */
    public ShopeeApiResponse<AddShopCategoryResult> addShopCategory(
            AddShopCategoryRequest request, long shopId, String accessToken) {
        return addShopCategory(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add an in-shop category; shop resolved by shopId. */
    public ShopeeApiResponse<AddShopCategoryResult> addShopCategory(
            AddShopCategoryRequest request, long shopId) {
        return addShopCategory(request, client.registry().target(shopId));
    }

    /** Add an in-shop category; shop resolved by alias. */
    public ShopeeApiResponse<AddShopCategoryResult> addShopCategory(
            AddShopCategoryRequest request, String shopAlias) {
        return addShopCategory(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddShopCategoryResult> addShopCategory(
            AddShopCategoryRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_SHOP_CATEGORY,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddShopCategoryResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_category.get_shop_category_list
    // ------------------------------------------------------------------

    /** Get the in-shop category list (explicit access token). */
    public ShopeeApiResponse<GetShopCategoryListResult> getShopCategoryList(
            GetShopCategoryListRequest request, long shopId, String accessToken) {
        return getShopCategoryList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the in-shop category list; shop resolved by shopId. */
    public ShopeeApiResponse<GetShopCategoryListResult> getShopCategoryList(
            GetShopCategoryListRequest request, long shopId) {
        return getShopCategoryList(request, client.registry().target(shopId));
    }

    /** Get the in-shop category list; shop resolved by alias. */
    public ShopeeApiResponse<GetShopCategoryListResult> getShopCategoryList(
            GetShopCategoryListRequest request, String shopAlias) {
        return getShopCategoryList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopCategoryListResult> getShopCategoryList(
            GetShopCategoryListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SHOP_CATEGORY_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetShopCategoryListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_category.delete_shop_category
    // ------------------------------------------------------------------

    /** Delete an in-shop category (explicit access token). */
    public ShopeeApiResponse<DeleteShopCategoryResult> deleteShopCategory(
            DeleteShopCategoryRequest request, long shopId, String accessToken) {
        return deleteShopCategory(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete an in-shop category; shop resolved by shopId. */
    public ShopeeApiResponse<DeleteShopCategoryResult> deleteShopCategory(
            DeleteShopCategoryRequest request, long shopId) {
        return deleteShopCategory(request, client.registry().target(shopId));
    }

    /** Delete an in-shop category; shop resolved by alias. */
    public ShopeeApiResponse<DeleteShopCategoryResult> deleteShopCategory(
            DeleteShopCategoryRequest request, String shopAlias) {
        return deleteShopCategory(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DeleteShopCategoryResult> deleteShopCategory(
            DeleteShopCategoryRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_SHOP_CATEGORY,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DeleteShopCategoryResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_category.update_shop_category
    // ------------------------------------------------------------------

    /** Update an in-shop category (explicit access token). */
    public ShopeeApiResponse<UpdateShopCategoryResult> updateShopCategory(
            UpdateShopCategoryRequest request, long shopId, String accessToken) {
        return updateShopCategory(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update an in-shop category; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateShopCategoryResult> updateShopCategory(
            UpdateShopCategoryRequest request, long shopId) {
        return updateShopCategory(request, client.registry().target(shopId));
    }

    /** Update an in-shop category; shop resolved by alias. */
    public ShopeeApiResponse<UpdateShopCategoryResult> updateShopCategory(
            UpdateShopCategoryRequest request, String shopAlias) {
        return updateShopCategory(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateShopCategoryResult> updateShopCategory(
            UpdateShopCategoryRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_SHOP_CATEGORY,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateShopCategoryResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_category.add_item_list
    // ------------------------------------------------------------------

    /** Add items to an in-shop category (explicit access token). */
    public ShopeeApiResponse<ShopCategoryItemListResult> addItemList(
            AddItemListRequest request, long shopId, String accessToken) {
        return addItemList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add items to an in-shop category; shop resolved by shopId. */
    public ShopeeApiResponse<ShopCategoryItemListResult> addItemList(
            AddItemListRequest request, long shopId) {
        return addItemList(request, client.registry().target(shopId));
    }

    /** Add items to an in-shop category; shop resolved by alias. */
    public ShopeeApiResponse<ShopCategoryItemListResult> addItemList(
            AddItemListRequest request, String shopAlias) {
        return addItemList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ShopCategoryItemListResult> addItemList(
            AddItemListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_ITEM_LIST,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ShopCategoryItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_category.get_item_list
    // ------------------------------------------------------------------

    /** Get the items of an in-shop category (explicit access token). */
    public ShopeeApiResponse<GetItemListResult> getItemList(
            GetItemListRequest request, long shopId, String accessToken) {
        return getItemList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the items of an in-shop category; shop resolved by shopId. */
    public ShopeeApiResponse<GetItemListResult> getItemList(
            GetItemListRequest request, long shopId) {
        return getItemList(request, client.registry().target(shopId));
    }

    /** Get the items of an in-shop category; shop resolved by alias. */
    public ShopeeApiResponse<GetItemListResult> getItemList(
            GetItemListRequest request, String shopAlias) {
        return getItemList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemListResult> getItemList(
            GetItemListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.shop_category.delete_item_list
    // ------------------------------------------------------------------

    /** Delete items from an in-shop category (explicit access token). */
    public ShopeeApiResponse<ShopCategoryItemListResult> deleteItemList(
            DeleteItemListRequest request, long shopId, String accessToken) {
        return deleteItemList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete items from an in-shop category; shop resolved by shopId. */
    public ShopeeApiResponse<ShopCategoryItemListResult> deleteItemList(
            DeleteItemListRequest request, long shopId) {
        return deleteItemList(request, client.registry().target(shopId));
    }

    /** Delete items from an in-shop category; shop resolved by alias. */
    public ShopeeApiResponse<ShopCategoryItemListResult> deleteItemList(
            DeleteItemListRequest request, String shopAlias) {
        return deleteItemList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ShopCategoryItemListResult> deleteItemList(
            DeleteItemListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_ITEM_LIST,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ShopCategoryItemListResult.class);
    }
}