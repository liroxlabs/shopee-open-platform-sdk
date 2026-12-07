package io.github.liroxlabs.shopee.api.discount;

import io.github.liroxlabs.shopee.api.discount.model.request.AddDiscountItemRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.AddDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.DeleteDiscountItemRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.DeleteDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.DeleteSipDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.EndDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.GetDiscountListRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.GetDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.GetSipDiscountsRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.SetSipDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.UpdateDiscountItemRequest;
import io.github.liroxlabs.shopee.api.discount.model.request.UpdateDiscountRequest;
import io.github.liroxlabs.shopee.api.discount.model.response.AddDiscountItemResult;
import io.github.liroxlabs.shopee.api.discount.model.response.AddDiscountResult;
import io.github.liroxlabs.shopee.api.discount.model.response.DeleteDiscountItemResult;
import io.github.liroxlabs.shopee.api.discount.model.response.DeleteSipDiscountResult;
import io.github.liroxlabs.shopee.api.discount.model.response.DiscountModifyResult;
import io.github.liroxlabs.shopee.api.discount.model.response.GetDiscountListResult;
import io.github.liroxlabs.shopee.api.discount.model.response.GetDiscountResult;
import io.github.liroxlabs.shopee.api.discount.model.response.GetSipDiscountsResult;
import io.github.liroxlabs.shopee.api.discount.model.response.SipDiscountEntry;
import io.github.liroxlabs.shopee.api.discount.model.response.UpdateDiscountItemResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.discount.*} (Discount) endpoints of the Shopee
 * Open Platform.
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
 * <p>Implements the following 12 endpoints:
 * <ul>
 *   <li>{@code v2.discount.add_discount}</li>
 *   <li>{@code v2.discount.add_discount_item}</li>
 *   <li>{@code v2.discount.delete_discount}</li>
 *   <li>{@code v2.discount.delete_discount_item}</li>
 *   <li>{@code v2.discount.get_discount}</li>
 *   <li>{@code v2.discount.get_discount_list}</li>
 *   <li>{@code v2.discount.update_discount}</li>
 *   <li>{@code v2.discount.update_discount_item}</li>
 *   <li>{@code v2.discount.end_discount}</li>
 *   <li>{@code v2.discount.get_sip_discounts}</li>
 *   <li>{@code v2.discount.set_sip_discount}</li>
 *   <li>{@code v2.discount.delete_sip_discount}</li>
 * </ul>
 */
public class ShopeeDiscountApi {

    private static final String PATH_ADD_DISCOUNT = "/api/v2/discount/add_discount";
    private static final String PATH_ADD_DISCOUNT_ITEM =
            "/api/v2/discount/add_discount_item";
    private static final String PATH_DELETE_DISCOUNT =
            "/api/v2/discount/delete_discount";
    private static final String PATH_DELETE_DISCOUNT_ITEM =
            "/api/v2/discount/delete_discount_item";
    private static final String PATH_GET_DISCOUNT = "/api/v2/discount/get_discount";
    private static final String PATH_GET_DISCOUNT_LIST =
            "/api/v2/discount/get_discount_list";
    private static final String PATH_UPDATE_DISCOUNT =
            "/api/v2/discount/update_discount";
    private static final String PATH_UPDATE_DISCOUNT_ITEM =
            "/api/v2/discount/update_discount_item";
    private static final String PATH_END_DISCOUNT = "/api/v2/discount/end_discount";
    private static final String PATH_GET_SIP_DISCOUNTS =
            "/api/v2/discount/get_sip_discounts";
    private static final String PATH_SET_SIP_DISCOUNT =
            "/api/v2/discount/set_sip_discount";
    private static final String PATH_DELETE_SIP_DISCOUNT =
            "/api/v2/discount/delete_sip_discount";

    private final ShopeeClient client;

    public ShopeeDiscountApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.discount.add_discount
    // ------------------------------------------------------------------

    /** Create a discount activity (explicit access token). */
    public ShopeeApiResponse<AddDiscountResult> addDiscount(AddDiscountRequest request,
                                                            long shopId, String accessToken) {
        return addDiscount(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a discount activity; shop resolved by shopId. */
    public ShopeeApiResponse<AddDiscountResult> addDiscount(AddDiscountRequest request,
                                                            long shopId) {
        return addDiscount(request, client.registry().target(shopId));
    }

    /** Create a discount activity; shop resolved by alias. */
    public ShopeeApiResponse<AddDiscountResult> addDiscount(AddDiscountRequest request,
                                                            String shopAlias) {
        return addDiscount(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddDiscountResult> addDiscount(
            AddDiscountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_DISCOUNT, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddDiscountResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.add_discount_item
    // ------------------------------------------------------------------

    /** Add items to a discount (explicit access token). */
    public ShopeeApiResponse<AddDiscountItemResult> addDiscountItem(
            AddDiscountItemRequest request, long shopId, String accessToken) {
        return addDiscountItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add items to a discount; shop resolved by shopId. */
    public ShopeeApiResponse<AddDiscountItemResult> addDiscountItem(
            AddDiscountItemRequest request, long shopId) {
        return addDiscountItem(request, client.registry().target(shopId));
    }

    /** Add items to a discount; shop resolved by alias. */
    public ShopeeApiResponse<AddDiscountItemResult> addDiscountItem(
            AddDiscountItemRequest request, String shopAlias) {
        return addDiscountItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddDiscountItemResult> addDiscountItem(
            AddDiscountItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_DISCOUNT_ITEM,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddDiscountItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.delete_discount
    // ------------------------------------------------------------------

    /** Delete a discount (explicit access token). */
    public ShopeeApiResponse<DiscountModifyResult> deleteDiscount(
            DeleteDiscountRequest request, long shopId, String accessToken) {
        return deleteDiscount(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a discount; shop resolved by shopId. */
    public ShopeeApiResponse<DiscountModifyResult> deleteDiscount(
            DeleteDiscountRequest request, long shopId) {
        return deleteDiscount(request, client.registry().target(shopId));
    }

    /** Delete a discount; shop resolved by alias. */
    public ShopeeApiResponse<DiscountModifyResult> deleteDiscount(
            DeleteDiscountRequest request, String shopAlias) {
        return deleteDiscount(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DiscountModifyResult> deleteDiscount(
            DeleteDiscountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_DISCOUNT,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DiscountModifyResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.delete_discount_item
    // ------------------------------------------------------------------

    /** Delete an item (and its models) from a discount (explicit access token). */
    public ShopeeApiResponse<DeleteDiscountItemResult> deleteDiscountItem(
            DeleteDiscountItemRequest request, long shopId, String accessToken) {
        return deleteDiscountItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete an item from a discount; shop resolved by shopId. */
    public ShopeeApiResponse<DeleteDiscountItemResult> deleteDiscountItem(
            DeleteDiscountItemRequest request, long shopId) {
        return deleteDiscountItem(request, client.registry().target(shopId));
    }

    /** Delete an item from a discount; shop resolved by alias. */
    public ShopeeApiResponse<DeleteDiscountItemResult> deleteDiscountItem(
            DeleteDiscountItemRequest request, String shopAlias) {
        return deleteDiscountItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DeleteDiscountItemResult> deleteDiscountItem(
            DeleteDiscountItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_DISCOUNT_ITEM,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DeleteDiscountItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.get_discount
    // ------------------------------------------------------------------

    /** Get a discount with its items (explicit access token). */
    public ShopeeApiResponse<GetDiscountResult> getDiscount(GetDiscountRequest request,
                                                            long shopId,
                                                            String accessToken) {
        return getDiscount(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get a discount with its items; shop resolved by shopId. */
    public ShopeeApiResponse<GetDiscountResult> getDiscount(GetDiscountRequest request,
                                                            long shopId) {
        return getDiscount(request, client.registry().target(shopId));
    }

    /** Get a discount with its items; shop resolved by alias. */
    public ShopeeApiResponse<GetDiscountResult> getDiscount(GetDiscountRequest request,
                                                            String shopAlias) {
        return getDiscount(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetDiscountResult> getDiscount(
            GetDiscountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_DISCOUNT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetDiscountResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.get_discount_list
    // ------------------------------------------------------------------

    /** Get the discount list of the shop (explicit access token). */
    public ShopeeApiResponse<GetDiscountListResult> getDiscountList(
            GetDiscountListRequest request, long shopId, String accessToken) {
        return getDiscountList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the discount list of the shop; shop resolved by shopId. */
    public ShopeeApiResponse<GetDiscountListResult> getDiscountList(
            GetDiscountListRequest request, long shopId) {
        return getDiscountList(request, client.registry().target(shopId));
    }

    /** Get the discount list of the shop; shop resolved by alias. */
    public ShopeeApiResponse<GetDiscountListResult> getDiscountList(
            GetDiscountListRequest request, String shopAlias) {
        return getDiscountList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetDiscountListResult> getDiscountList(
            GetDiscountListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_DISCOUNT_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetDiscountListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.update_discount
    // ------------------------------------------------------------------

    /** Update a discount (explicit access token). */
    public ShopeeApiResponse<DiscountModifyResult> updateDiscount(
            UpdateDiscountRequest request, long shopId, String accessToken) {
        return updateDiscount(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a discount; shop resolved by shopId. */
    public ShopeeApiResponse<DiscountModifyResult> updateDiscount(
            UpdateDiscountRequest request, long shopId) {
        return updateDiscount(request, client.registry().target(shopId));
    }

    /** Update a discount; shop resolved by alias. */
    public ShopeeApiResponse<DiscountModifyResult> updateDiscount(
            UpdateDiscountRequest request, String shopAlias) {
        return updateDiscount(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DiscountModifyResult> updateDiscount(
            UpdateDiscountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_DISCOUNT,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DiscountModifyResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.update_discount_item
    // ------------------------------------------------------------------

    /** Update items of a discount (explicit access token). */
    public ShopeeApiResponse<UpdateDiscountItemResult> updateDiscountItem(
            UpdateDiscountItemRequest request, long shopId, String accessToken) {
        return updateDiscountItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update items of a discount; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateDiscountItemResult> updateDiscountItem(
            UpdateDiscountItemRequest request, long shopId) {
        return updateDiscountItem(request, client.registry().target(shopId));
    }

    /** Update items of a discount; shop resolved by alias. */
    public ShopeeApiResponse<UpdateDiscountItemResult> updateDiscountItem(
            UpdateDiscountItemRequest request, String shopAlias) {
        return updateDiscountItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateDiscountItemResult> updateDiscountItem(
            UpdateDiscountItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_DISCOUNT_ITEM,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateDiscountItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.end_discount
    // ------------------------------------------------------------------

    /** End a discount (explicit access token). */
    public ShopeeApiResponse<DiscountModifyResult> endDiscount(EndDiscountRequest request,
                                                               long shopId,
                                                               String accessToken) {
        return endDiscount(request, ShopTarget.of(shopId, accessToken));
    }

    /** End a discount; shop resolved by shopId. */
    public ShopeeApiResponse<DiscountModifyResult> endDiscount(EndDiscountRequest request,
                                                               long shopId) {
        return endDiscount(request, client.registry().target(shopId));
    }

    /** End a discount; shop resolved by alias. */
    public ShopeeApiResponse<DiscountModifyResult> endDiscount(EndDiscountRequest request,
                                                               String shopAlias) {
        return endDiscount(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DiscountModifyResult> endDiscount(
            EndDiscountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_END_DISCOUNT, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DiscountModifyResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.get_sip_discounts
    // ------------------------------------------------------------------

    /** Get the SIP affiliate shop discounts (explicit access token). */
    public ShopeeApiResponse<GetSipDiscountsResult> getSipDiscounts(
            GetSipDiscountsRequest request, long shopId, String accessToken) {
        return getSipDiscounts(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the SIP affiliate shop discounts; shop resolved by shopId. */
    public ShopeeApiResponse<GetSipDiscountsResult> getSipDiscounts(
            GetSipDiscountsRequest request, long shopId) {
        return getSipDiscounts(request, client.registry().target(shopId));
    }

    /** Get the SIP affiliate shop discounts; shop resolved by alias. */
    public ShopeeApiResponse<GetSipDiscountsResult> getSipDiscounts(
            GetSipDiscountsRequest request, String shopAlias) {
        return getSipDiscounts(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetSipDiscountsResult> getSipDiscounts(
            GetSipDiscountsRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SIP_DISCOUNTS,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSipDiscountsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.set_sip_discount
    // ------------------------------------------------------------------

    /** Set the SIP affiliate shop discount for a region (explicit access token). */
    public ShopeeApiResponse<SipDiscountEntry> setSipDiscount(
            SetSipDiscountRequest request, long shopId, String accessToken) {
        return setSipDiscount(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set the SIP affiliate shop discount for a region; shop resolved by shopId. */
    public ShopeeApiResponse<SipDiscountEntry> setSipDiscount(
            SetSipDiscountRequest request, long shopId) {
        return setSipDiscount(request, client.registry().target(shopId));
    }

    /** Set the SIP affiliate shop discount for a region; shop resolved by alias. */
    public ShopeeApiResponse<SipDiscountEntry> setSipDiscount(
            SetSipDiscountRequest request, String shopAlias) {
        return setSipDiscount(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SipDiscountEntry> setSipDiscount(
            SetSipDiscountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_SIP_DISCOUNT,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SipDiscountEntry.class);
    }

    // ------------------------------------------------------------------
    // v2.discount.delete_sip_discount
    // ------------------------------------------------------------------

    /** Delete the SIP affiliate shop discount of a region (explicit access token). */
    public ShopeeApiResponse<DeleteSipDiscountResult> deleteSipDiscount(
            DeleteSipDiscountRequest request, long shopId, String accessToken) {
        return deleteSipDiscount(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete the SIP affiliate shop discount of a region; shop resolved by shopId. */
    public ShopeeApiResponse<DeleteSipDiscountResult> deleteSipDiscount(
            DeleteSipDiscountRequest request, long shopId) {
        return deleteSipDiscount(request, client.registry().target(shopId));
    }

    /** Delete the SIP affiliate shop discount of a region; shop resolved by alias. */
    public ShopeeApiResponse<DeleteSipDiscountResult> deleteSipDiscount(
            DeleteSipDiscountRequest request, String shopAlias) {
        return deleteSipDiscount(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<DeleteSipDiscountResult> deleteSipDiscount(
            DeleteSipDiscountRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_SIP_DISCOUNT,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, DeleteSipDiscountResult.class);
    }
}