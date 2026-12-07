package io.github.liroxlabs.shopee.api.voucher;

import io.github.liroxlabs.shopee.api.voucher.model.request.AddVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.DeleteVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.EndVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.GetVoucherListRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.GetVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.request.UpdateVoucherRequest;
import io.github.liroxlabs.shopee.api.voucher.model.response.GetVoucherListResult;
import io.github.liroxlabs.shopee.api.voucher.model.response.GetVoucherResult;
import io.github.liroxlabs.shopee.api.voucher.model.response.VoucherIdResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Facade for the {@code v2.voucher.*} endpoints of the Shopee Open
 * Platform.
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
 *   <li>{@code v2.voucher.get_voucher}</li>
 *   <li>{@code v2.voucher.get_voucher_list}</li>
 *   <li>{@code v2.voucher.add_voucher}</li>
 *   <li>{@code v2.voucher.update_voucher}</li>
 *   <li>{@code v2.voucher.delete_voucher}</li>
 *   <li>{@code v2.voucher.end_voucher}</li>
 * </ul>
 */
public class ShopeeVoucherApi {

    private static final String PATH_ADD_VOUCHER = "/api/v2/voucher/add_voucher";
    private static final String PATH_DELETE_VOUCHER = "/api/v2/voucher/delete_voucher";
    private static final String PATH_END_VOUCHER = "/api/v2/voucher/end_voucher";
    private static final String PATH_GET_VOUCHER = "/api/v2/voucher/get_voucher";
    private static final String PATH_GET_VOUCHER_LIST = "/api/v2/voucher/get_voucher_list";
    private static final String PATH_UPDATE_VOUCHER = "/api/v2/voucher/update_voucher";

    private final ShopeeClient client;

    public ShopeeVoucherApi(ShopeeClient client) {
        if (client == null) {
            throw new IllegalArgumentException("client is required");
        }
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.voucher.get_voucher
    // ------------------------------------------------------------------

    /** Get a voucher's details (explicit access token). */
    public ShopeeApiResponse<GetVoucherResult> getVoucher(GetVoucherRequest request,
                                                          long shopId, String accessToken) {
        return getVoucher(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get a voucher's details; shop resolved by shopId. */
    public ShopeeApiResponse<GetVoucherResult> getVoucher(GetVoucherRequest request,
                                                          long shopId) {
        return getVoucher(request, client.registry().target(shopId));
    }

    /** Get a voucher's details; shop resolved by alias. */
    public ShopeeApiResponse<GetVoucherResult> getVoucher(GetVoucherRequest request,
                                                          String shopAlias) {
        return getVoucher(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetVoucherResult> getVoucher(GetVoucherRequest request,
                                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VOUCHER, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVoucherResult.class);
    }

    // ------------------------------------------------------------------
    // v2.voucher.get_voucher_list
    // ------------------------------------------------------------------

    /** List the shop's vouchers (explicit access token). */
    public ShopeeApiResponse<GetVoucherListResult> getVoucherList(
            GetVoucherListRequest request, long shopId, String accessToken) {
        return getVoucherList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List the shop's vouchers; shop resolved by shopId. */
    public ShopeeApiResponse<GetVoucherListResult> getVoucherList(
            GetVoucherListRequest request, long shopId) {
        return getVoucherList(request, client.registry().target(shopId));
    }

    /** List the shop's vouchers; shop resolved by alias. */
    public ShopeeApiResponse<GetVoucherListResult> getVoucherList(
            GetVoucherListRequest request, String shopAlias) {
        return getVoucherList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetVoucherListResult> getVoucherList(
            GetVoucherListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VOUCHER_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVoucherListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.voucher.add_voucher
    // ------------------------------------------------------------------

    /** Create a voucher (explicit access token). */
    public ShopeeApiResponse<VoucherIdResult> addVoucher(AddVoucherRequest request,
                                                         long shopId, String accessToken) {
        return addVoucher(request, ShopTarget.of(shopId, accessToken));
    }

    /** Create a voucher; shop resolved by shopId. */
    public ShopeeApiResponse<VoucherIdResult> addVoucher(AddVoucherRequest request,
                                                         long shopId) {
        return addVoucher(request, client.registry().target(shopId));
    }

    /** Create a voucher; shop resolved by alias. */
    public ShopeeApiResponse<VoucherIdResult> addVoucher(AddVoucherRequest request,
                                                         String shopAlias) {
        return addVoucher(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<VoucherIdResult> addVoucher(AddVoucherRequest request,
                                                          ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_VOUCHER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, VoucherIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.voucher.update_voucher
    // ------------------------------------------------------------------

    /** Update a voucher (explicit access token). */
    public ShopeeApiResponse<VoucherIdResult> updateVoucher(UpdateVoucherRequest request,
                                                            long shopId, String accessToken) {
        return updateVoucher(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a voucher; shop resolved by shopId. */
    public ShopeeApiResponse<VoucherIdResult> updateVoucher(UpdateVoucherRequest request,
                                                            long shopId) {
        return updateVoucher(request, client.registry().target(shopId));
    }

    /** Update a voucher; shop resolved by alias. */
    public ShopeeApiResponse<VoucherIdResult> updateVoucher(UpdateVoucherRequest request,
                                                            String shopAlias) {
        return updateVoucher(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<VoucherIdResult> updateVoucher(UpdateVoucherRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_VOUCHER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, VoucherIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.voucher.delete_voucher
    // ------------------------------------------------------------------

    /** Delete a voucher (explicit access token). */
    public ShopeeApiResponse<VoucherIdResult> deleteVoucher(DeleteVoucherRequest request,
                                                            long shopId, String accessToken) {
        return deleteVoucher(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a voucher; shop resolved by shopId. */
    public ShopeeApiResponse<VoucherIdResult> deleteVoucher(DeleteVoucherRequest request,
                                                            long shopId) {
        return deleteVoucher(request, client.registry().target(shopId));
    }

    /** Delete a voucher; shop resolved by alias. */
    public ShopeeApiResponse<VoucherIdResult> deleteVoucher(DeleteVoucherRequest request,
                                                            String shopAlias) {
        return deleteVoucher(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<VoucherIdResult> deleteVoucher(DeleteVoucherRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_VOUCHER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, VoucherIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.voucher.end_voucher
    // ------------------------------------------------------------------

    /** End a voucher now (explicit access token). */
    public ShopeeApiResponse<VoucherIdResult> endVoucher(EndVoucherRequest request,
                                                         long shopId, String accessToken) {
        return endVoucher(request, ShopTarget.of(shopId, accessToken));
    }

    /** End a voucher now; shop resolved by shopId. */
    public ShopeeApiResponse<VoucherIdResult> endVoucher(EndVoucherRequest request,
                                                         long shopId) {
        return endVoucher(request, client.registry().target(shopId));
    }

    /** End a voucher now; shop resolved by alias. */
    public ShopeeApiResponse<VoucherIdResult> endVoucher(EndVoucherRequest request,
                                                         String shopAlias) {
        return endVoucher(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<VoucherIdResult> endVoucher(EndVoucherRequest request,
                                                          ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_END_VOUCHER, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, VoucherIdResult.class);
    }
}