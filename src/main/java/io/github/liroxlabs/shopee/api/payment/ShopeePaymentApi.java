package io.github.liroxlabs.shopee.api.payment;

import com.fasterxml.jackson.core.type.TypeReference;
import io.github.liroxlabs.shopee.api.payment.model.request.GetBillingTransactionInfoRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetEscrowDetailBatchRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetEscrowDetailRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetEscrowListRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetItemInstallmentStatusRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetIncomeDetailRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetIncomeOverviewRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetIncomeReportRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetIncomeStatementRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetPayoutDetailRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetPayoutInfoRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GetWalletTransactionListRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GenerateIncomeReportRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.GenerateIncomeStatementRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.SetItemInstallmentStatusRequest;
import io.github.liroxlabs.shopee.api.payment.model.request.SetShopInstallmentStatusRequest;
import io.github.liroxlabs.shopee.api.payment.model.response.GetBillingTransactionInfoResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetEscrowDetailBatchResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetEscrowDetailResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetEscrowListResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetIncomeDetailResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetIncomeOverviewResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetPayoutDetailResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetPayoutInfoResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetShopInstallmentStatusResult;
import io.github.liroxlabs.shopee.api.payment.model.response.GetWalletTransactionListResult;
import io.github.liroxlabs.shopee.api.payment.model.response.IncomeDocumentResult;
import io.github.liroxlabs.shopee.api.payment.model.response.IncomeFileIdResult;
import io.github.liroxlabs.shopee.api.payment.model.response.ItemInstallmentResult;
import io.github.liroxlabs.shopee.api.payment.model.response.PaymentMethodEntry;
import io.github.liroxlabs.shopee.api.payment.model.response.SetShopInstallmentStatusResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

import java.util.List;

/**
 * Facade for the {@code v2.payment.*} (Payment) endpoints of the Shopee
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
 * <p>Implements the following 18 endpoints:
 * <ul>
 *   <li>{@code v2.payment.get_escrow_detail}</li>
 *   <li>{@code v2.payment.set_shop_installment_status}</li>
 *   <li>{@code v2.payment.get_shop_installment_status}</li>
 *   <li>{@code v2.payment.get_payout_detail}</li>
 *   <li>{@code v2.payment.set_item_installment_status}</li>
 *   <li>{@code v2.payment.get_item_installment_status}</li>
 *   <li>{@code v2.payment.get_payment_method_list}</li>
 *   <li>{@code v2.payment.get_wallet_transaction_list}</li>
 *   <li>{@code v2.payment.get_escrow_list}</li>
 *   <li>{@code v2.payment.get_payout_info}</li>
 *   <li>{@code v2.payment.get_billing_transaction_info}</li>
 *   <li>{@code v2.payment.get_escrow_detail_batch}</li>
 *   <li>{@code v2.payment.generate_income_statement}</li>
 *   <li>{@code v2.payment.get_income_statement}</li>
 *   <li>{@code v2.payment.generate_income_report}</li>
 *   <li>{@code v2.payment.get_income_report}</li>
 *   <li>{@code v2.payment.get_income_overview}</li>
 *   <li>{@code v2.payment.get_income_detail}</li>
 * </ul>
 */
public class ShopeePaymentApi {

    private static final String PATH_GET_ESCROW_DETAIL = "/api/v2/payment/get_escrow_detail";
    private static final String PATH_SET_SHOP_INSTALLMENT_STATUS =
            "/api/v2/payment/set_shop_installment_status";
    private static final String PATH_GET_SHOP_INSTALLMENT_STATUS =
            "/api/v2/payment/get_shop_installment_status";
    private static final String PATH_GET_PAYOUT_DETAIL = "/api/v2/payment/get_payout_detail";
    private static final String PATH_SET_ITEM_INSTALLMENT_STATUS =
            "/api/v2/payment/set_item_installment_status";
    private static final String PATH_GET_ITEM_INSTALLMENT_STATUS =
            "/api/v2/payment/get_item_installment_status";
    private static final String PATH_GET_PAYMENT_METHOD_LIST =
            "/api/v2/payment/get_payment_method_list";
    private static final String PATH_GET_WALLET_TRANSACTION_LIST =
            "/api/v2/payment/get_wallet_transaction_list";
    private static final String PATH_GET_ESCROW_LIST = "/api/v2/payment/get_escrow_list";
    private static final String PATH_GET_PAYOUT_INFO = "/api/v2/payment/get_payout_info";
    private static final String PATH_GET_BILLING_TRANSACTION_INFO =
            "/api/v2/payment/get_billing_transaction_info";
    private static final String PATH_GET_ESCROW_DETAIL_BATCH =
            "/api/v2/payment/get_escrow_detail_batch";
    private static final String PATH_GENERATE_INCOME_STATEMENT =
            "/api/v2/payment/generate_income_statement";
    private static final String PATH_GET_INCOME_STATEMENT =
            "/api/v2/payment/get_income_statement";
    private static final String PATH_GENERATE_INCOME_REPORT =
            "/api/v2/payment/generate_income_report";
    private static final String PATH_GET_INCOME_REPORT = "/api/v2/payment/get_income_report";
    private static final String PATH_GET_INCOME_OVERVIEW = "/api/v2/payment/get_income_overview";
    private static final String PATH_GET_INCOME_DETAIL = "/api/v2/payment/get_income_detail";

    private final ShopeeClient client;

    public ShopeePaymentApi(ShopeeClient client) {
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.payment.get_escrow_detail
    // ------------------------------------------------------------------

    /** Get the escrow detail of an order (explicit access token). */
    public ShopeeApiResponse<GetEscrowDetailResult> getEscrowDetail(
            GetEscrowDetailRequest request, long shopId, String accessToken) {
        return getEscrowDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the escrow detail of an order; shop resolved by shopId. */
    public ShopeeApiResponse<GetEscrowDetailResult> getEscrowDetail(
            GetEscrowDetailRequest request, long shopId) {
        return getEscrowDetail(request, client.registry().target(shopId));
    }

    /** Get the escrow detail of an order; shop resolved by alias. */
    public ShopeeApiResponse<GetEscrowDetailResult> getEscrowDetail(
            GetEscrowDetailRequest request, String shopAlias) {
        return getEscrowDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetEscrowDetailResult> getEscrowDetail(
            GetEscrowDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ESCROW_DETAIL, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetEscrowDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.set_shop_installment_status
    // ------------------------------------------------------------------

    /** Set the shop installment status (explicit access token). */
    public ShopeeApiResponse<SetShopInstallmentStatusResult> setShopInstallmentStatus(
            SetShopInstallmentStatusRequest request, long shopId, String accessToken) {
        return setShopInstallmentStatus(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set the shop installment status; shop resolved by shopId. */
    public ShopeeApiResponse<SetShopInstallmentStatusResult> setShopInstallmentStatus(
            SetShopInstallmentStatusRequest request, long shopId) {
        return setShopInstallmentStatus(request, client.registry().target(shopId));
    }

    /** Set the shop installment status; shop resolved by alias. */
    public ShopeeApiResponse<SetShopInstallmentStatusResult> setShopInstallmentStatus(
            SetShopInstallmentStatusRequest request, String shopAlias) {
        return setShopInstallmentStatus(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SetShopInstallmentStatusResult> setShopInstallmentStatus(
            SetShopInstallmentStatusRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_SHOP_INSTALLMENT_STATUS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SetShopInstallmentStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_shop_installment_status
    // ------------------------------------------------------------------

    /** Get the shop installment status (explicit access token). */
    public ShopeeApiResponse<GetShopInstallmentStatusResult> getShopInstallmentStatus(
            long shopId, String accessToken) {
        return getShopInstallmentStatus(ShopTarget.of(shopId, accessToken));
    }

    /** Get the shop installment status; shop resolved by shopId. */
    public ShopeeApiResponse<GetShopInstallmentStatusResult> getShopInstallmentStatus(
            long shopId) {
        return getShopInstallmentStatus(client.registry().target(shopId));
    }

    /** Get the shop installment status; shop resolved by alias. */
    public ShopeeApiResponse<GetShopInstallmentStatusResult> getShopInstallmentStatus(
            String shopAlias) {
        return getShopInstallmentStatus(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetShopInstallmentStatusResult> getShopInstallmentStatus(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_SHOP_INSTALLMENT_STATUS).apiType(ApiType.SHOP)
                .method(io.github.liroxlabs.shopee.core.request.HttpMethod.GET)
                .scopeId(target.getScopeId())
                .build();
        return client.execute(target, apiRequest, GetShopInstallmentStatusResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_payout_detail
    // ------------------------------------------------------------------

    /** Get the payout detail (explicit access token). */
    public ShopeeApiResponse<GetPayoutDetailResult> getPayoutDetail(
            GetPayoutDetailRequest request, long shopId, String accessToken) {
        return getPayoutDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the payout detail; shop resolved by shopId. */
    public ShopeeApiResponse<GetPayoutDetailResult> getPayoutDetail(
            GetPayoutDetailRequest request, long shopId) {
        return getPayoutDetail(request, client.registry().target(shopId));
    }

    /** Get the payout detail; shop resolved by alias. */
    public ShopeeApiResponse<GetPayoutDetailResult> getPayoutDetail(
            GetPayoutDetailRequest request, String shopAlias) {
        return getPayoutDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetPayoutDetailResult> getPayoutDetail(
            GetPayoutDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PAYOUT_DETAIL, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetPayoutDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.set_item_installment_status
    // ------------------------------------------------------------------

    /** Set the item installment status (explicit access token). */
    public ShopeeApiResponse<ItemInstallmentResult> setItemInstallmentStatus(
            SetItemInstallmentStatusRequest request, long shopId, String accessToken) {
        return setItemInstallmentStatus(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set the item installment status; shop resolved by shopId. */
    public ShopeeApiResponse<ItemInstallmentResult> setItemInstallmentStatus(
            SetItemInstallmentStatusRequest request, long shopId) {
        return setItemInstallmentStatus(request, client.registry().target(shopId));
    }

    /** Set the item installment status; shop resolved by alias. */
    public ShopeeApiResponse<ItemInstallmentResult> setItemInstallmentStatus(
            SetItemInstallmentStatusRequest request, String shopAlias) {
        return setItemInstallmentStatus(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ItemInstallmentResult> setItemInstallmentStatus(
            SetItemInstallmentStatusRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_ITEM_INSTALLMENT_STATUS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ItemInstallmentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_item_installment_status (POST)
    // ------------------------------------------------------------------

    /** Get the item installment status (explicit access token). */
    public ShopeeApiResponse<ItemInstallmentResult> getItemInstallmentStatus(
            GetItemInstallmentStatusRequest request, long shopId, String accessToken) {
        return getItemInstallmentStatus(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the item installment status; shop resolved by shopId. */
    public ShopeeApiResponse<ItemInstallmentResult> getItemInstallmentStatus(
            GetItemInstallmentStatusRequest request, long shopId) {
        return getItemInstallmentStatus(request, client.registry().target(shopId));
    }

    /** Get the item installment status; shop resolved by alias. */
    public ShopeeApiResponse<ItemInstallmentResult> getItemInstallmentStatus(
            GetItemInstallmentStatusRequest request, String shopAlias) {
        return getItemInstallmentStatus(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ItemInstallmentResult> getItemInstallmentStatus(
            GetItemInstallmentStatusRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_ITEM_INSTALLMENT_STATUS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ItemInstallmentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_payment_method_list (response is a JSON array)
    // ------------------------------------------------------------------

    /** Get the available payment methods (explicit access token). */
    public ShopeeApiResponse<List<PaymentMethodEntry>> getPaymentMethodList(
            long shopId, String accessToken) {
        return getPaymentMethodList(ShopTarget.of(shopId, accessToken));
    }

    /** Get the available payment methods; shop resolved by shopId. */
    public ShopeeApiResponse<List<PaymentMethodEntry>> getPaymentMethodList(long shopId) {
        return getPaymentMethodList(client.registry().target(shopId));
    }

    /** Get the available payment methods; shop resolved by alias. */
    public ShopeeApiResponse<List<PaymentMethodEntry>> getPaymentMethodList(String shopAlias) {
        return getPaymentMethodList(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<PaymentMethodEntry>> getPaymentMethodList(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_PAYMENT_METHOD_LIST).apiType(ApiType.SHOP)
                .method(io.github.liroxlabs.shopee.core.request.HttpMethod.GET)
                .scopeId(target.getScopeId())
                .build();
        return client.execute(target, apiRequest,
                new TypeReference<List<PaymentMethodEntry>>() { });
    }

    // ------------------------------------------------------------------
    // v2.payment.get_wallet_transaction_list
    // ------------------------------------------------------------------

    /** Get the wallet transaction list (explicit access token). */
    public ShopeeApiResponse<GetWalletTransactionListResult> getWalletTransactionList(
            GetWalletTransactionListRequest request, long shopId, String accessToken) {
        return getWalletTransactionList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the wallet transaction list; shop resolved by shopId. */
    public ShopeeApiResponse<GetWalletTransactionListResult> getWalletTransactionList(
            GetWalletTransactionListRequest request, long shopId) {
        return getWalletTransactionList(request, client.registry().target(shopId));
    }

    /** Get the wallet transaction list; shop resolved by alias. */
    public ShopeeApiResponse<GetWalletTransactionListResult> getWalletTransactionList(
            GetWalletTransactionListRequest request, String shopAlias) {
        return getWalletTransactionList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetWalletTransactionListResult> getWalletTransactionList(
            GetWalletTransactionListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_WALLET_TRANSACTION_LIST,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetWalletTransactionListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_escrow_list
    // ------------------------------------------------------------------

    /** Get the escrow order list (explicit access token). */
    public ShopeeApiResponse<GetEscrowListResult> getEscrowList(GetEscrowListRequest request,
                                                                long shopId,
                                                                String accessToken) {
        return getEscrowList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the escrow order list; shop resolved by shopId. */
    public ShopeeApiResponse<GetEscrowListResult> getEscrowList(GetEscrowListRequest request,
                                                                long shopId) {
        return getEscrowList(request, client.registry().target(shopId));
    }

    /** Get the escrow order list; shop resolved by alias. */
    public ShopeeApiResponse<GetEscrowListResult> getEscrowList(GetEscrowListRequest request,
                                                                String shopAlias) {
        return getEscrowList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetEscrowListResult> getEscrowList(
            GetEscrowListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ESCROW_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetEscrowListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_payout_info
    // ------------------------------------------------------------------

    /** Get the payout info (explicit access token). */
    public ShopeeApiResponse<GetPayoutInfoResult> getPayoutInfo(GetPayoutInfoRequest request,
                                                                long shopId,
                                                                String accessToken) {
        return getPayoutInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the payout info; shop resolved by shopId. */
    public ShopeeApiResponse<GetPayoutInfoResult> getPayoutInfo(GetPayoutInfoRequest request,
                                                                long shopId) {
        return getPayoutInfo(request, client.registry().target(shopId));
    }

    /** Get the payout info; shop resolved by alias. */
    public ShopeeApiResponse<GetPayoutInfoResult> getPayoutInfo(GetPayoutInfoRequest request,
                                                                String shopAlias) {
        return getPayoutInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetPayoutInfoResult> getPayoutInfo(
            GetPayoutInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_PAYOUT_INFO, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetPayoutInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_billing_transaction_info (POST)
    // ------------------------------------------------------------------

    /** Get the billing transaction info (explicit access token). */
    public ShopeeApiResponse<GetBillingTransactionInfoResult> getBillingTransactionInfo(
            GetBillingTransactionInfoRequest request, long shopId, String accessToken) {
        return getBillingTransactionInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the billing transaction info; shop resolved by shopId. */
    public ShopeeApiResponse<GetBillingTransactionInfoResult> getBillingTransactionInfo(
            GetBillingTransactionInfoRequest request, long shopId) {
        return getBillingTransactionInfo(request, client.registry().target(shopId));
    }

    /** Get the billing transaction info; shop resolved by alias. */
    public ShopeeApiResponse<GetBillingTransactionInfoResult> getBillingTransactionInfo(
            GetBillingTransactionInfoRequest request, String shopAlias) {
        return getBillingTransactionInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBillingTransactionInfoResult> getBillingTransactionInfo(
            GetBillingTransactionInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_BILLING_TRANSACTION_INFO,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetBillingTransactionInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_escrow_detail_batch (POST, response is a JSON array)
    // ------------------------------------------------------------------

    /** Get the escrow details of several orders (explicit access token). */
    public ShopeeApiResponse<List<GetEscrowDetailBatchResult>> getEscrowDetailBatch(
            GetEscrowDetailBatchRequest request, long shopId, String accessToken) {
        return getEscrowDetailBatch(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the escrow details of several orders; shop resolved by shopId. */
    public ShopeeApiResponse<List<GetEscrowDetailBatchResult>> getEscrowDetailBatch(
            GetEscrowDetailBatchRequest request, long shopId) {
        return getEscrowDetailBatch(request, client.registry().target(shopId));
    }

    /** Get the escrow details of several orders; shop resolved by alias. */
    public ShopeeApiResponse<List<GetEscrowDetailBatchResult>> getEscrowDetailBatch(
            GetEscrowDetailBatchRequest request, String shopAlias) {
        return getEscrowDetailBatch(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<List<GetEscrowDetailBatchResult>> getEscrowDetailBatch(
            GetEscrowDetailBatchRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_ESCROW_DETAIL_BATCH,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest,
                new TypeReference<List<GetEscrowDetailBatchResult>>() { });
    }

    // ------------------------------------------------------------------
    // v2.payment.generate_income_statement
    // ------------------------------------------------------------------

    /** Generate an income statement (explicit access token). */
    public ShopeeApiResponse<IncomeFileIdResult> generateIncomeStatement(
            GenerateIncomeStatementRequest request, long shopId, String accessToken) {
        return generateIncomeStatement(request, ShopTarget.of(shopId, accessToken));
    }

    /** Generate an income statement; shop resolved by shopId. */
    public ShopeeApiResponse<IncomeFileIdResult> generateIncomeStatement(
            GenerateIncomeStatementRequest request, long shopId) {
        return generateIncomeStatement(request, client.registry().target(shopId));
    }

    /** Generate an income statement; shop resolved by alias. */
    public ShopeeApiResponse<IncomeFileIdResult> generateIncomeStatement(
            GenerateIncomeStatementRequest request, String shopAlias) {
        return generateIncomeStatement(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<IncomeFileIdResult> generateIncomeStatement(
            GenerateIncomeStatementRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GENERATE_INCOME_STATEMENT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, IncomeFileIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_income_statement
    // ------------------------------------------------------------------

    /** Get an income statement file (explicit access token). */
    public ShopeeApiResponse<IncomeDocumentResult> getIncomeStatement(
            GetIncomeStatementRequest request, long shopId, String accessToken) {
        return getIncomeStatement(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get an income statement file; shop resolved by shopId. */
    public ShopeeApiResponse<IncomeDocumentResult> getIncomeStatement(
            GetIncomeStatementRequest request, long shopId) {
        return getIncomeStatement(request, client.registry().target(shopId));
    }

    /** Get an income statement file; shop resolved by alias. */
    public ShopeeApiResponse<IncomeDocumentResult> getIncomeStatement(
            GetIncomeStatementRequest request, String shopAlias) {
        return getIncomeStatement(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<IncomeDocumentResult> getIncomeStatement(
            GetIncomeStatementRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_INCOME_STATEMENT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, IncomeDocumentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.generate_income_report
    // ------------------------------------------------------------------

    /** Generate an income report (explicit access token). */
    public ShopeeApiResponse<IncomeFileIdResult> generateIncomeReport(
            GenerateIncomeReportRequest request, long shopId, String accessToken) {
        return generateIncomeReport(request, ShopTarget.of(shopId, accessToken));
    }

    /** Generate an income report; shop resolved by shopId. */
    public ShopeeApiResponse<IncomeFileIdResult> generateIncomeReport(
            GenerateIncomeReportRequest request, long shopId) {
        return generateIncomeReport(request, client.registry().target(shopId));
    }

    /** Generate an income report; shop resolved by alias. */
    public ShopeeApiResponse<IncomeFileIdResult> generateIncomeReport(
            GenerateIncomeReportRequest request, String shopAlias) {
        return generateIncomeReport(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<IncomeFileIdResult> generateIncomeReport(
            GenerateIncomeReportRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GENERATE_INCOME_REPORT,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, IncomeFileIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_income_report
    // ------------------------------------------------------------------

    /** Get an income report file (explicit access token). */
    public ShopeeApiResponse<IncomeDocumentResult> getIncomeReport(
            GetIncomeReportRequest request, long shopId, String accessToken) {
        return getIncomeReport(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get an income report file; shop resolved by shopId. */
    public ShopeeApiResponse<IncomeDocumentResult> getIncomeReport(
            GetIncomeReportRequest request, long shopId) {
        return getIncomeReport(request, client.registry().target(shopId));
    }

    /** Get an income report file; shop resolved by alias. */
    public ShopeeApiResponse<IncomeDocumentResult> getIncomeReport(
            GetIncomeReportRequest request, String shopAlias) {
        return getIncomeReport(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<IncomeDocumentResult> getIncomeReport(
            GetIncomeReportRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_INCOME_REPORT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, IncomeDocumentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_income_overview
    // ------------------------------------------------------------------

    /** Get the income overview (explicit access token). */
    public ShopeeApiResponse<GetIncomeOverviewResult> getIncomeOverview(
            GetIncomeOverviewRequest request, long shopId, String accessToken) {
        return getIncomeOverview(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the income overview; shop resolved by shopId. */
    public ShopeeApiResponse<GetIncomeOverviewResult> getIncomeOverview(
            GetIncomeOverviewRequest request, long shopId) {
        return getIncomeOverview(request, client.registry().target(shopId));
    }

    /** Get the income overview; shop resolved by alias. */
    public ShopeeApiResponse<GetIncomeOverviewResult> getIncomeOverview(
            GetIncomeOverviewRequest request, String shopAlias) {
        return getIncomeOverview(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetIncomeOverviewResult> getIncomeOverview(
            GetIncomeOverviewRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_INCOME_OVERVIEW, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetIncomeOverviewResult.class);
    }

    // ------------------------------------------------------------------
    // v2.payment.get_income_detail (data at top-level income_detail_list)
    // ------------------------------------------------------------------

    /** Get the income detail (explicit access token). */
    public ShopeeApiResponse<GetIncomeDetailResult> getIncomeDetail(
            GetIncomeDetailRequest request, long shopId, String accessToken) {
        return getIncomeDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the income detail; shop resolved by shopId. */
    public ShopeeApiResponse<GetIncomeDetailResult> getIncomeDetail(
            GetIncomeDetailRequest request, long shopId) {
        return getIncomeDetail(request, client.registry().target(shopId));
    }

    /** Get the income detail; shop resolved by alias. */
    public ShopeeApiResponse<GetIncomeDetailResult> getIncomeDetail(
            GetIncomeDetailRequest request, String shopAlias) {
        return getIncomeDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetIncomeDetailResult> getIncomeDetail(
            GetIncomeDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_INCOME_DETAIL).apiType(ApiType.SHOP)
                .method(io.github.liroxlabs.shopee.core.request.HttpMethod.GET)
                .scopeId(target.getScopeId())
                .queryParams(request.toQueryParams())
                .dataField("income_detail_list")
                .build();
        return client.execute(target, apiRequest, GetIncomeDetailResult.class);
    }
}