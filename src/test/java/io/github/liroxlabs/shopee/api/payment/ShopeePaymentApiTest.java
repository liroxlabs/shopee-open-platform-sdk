package io.github.liroxlabs.shopee.api.payment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
import io.github.liroxlabs.shopee.api.payment.model.response.EscrowBuyerPaymentInfoEntry;
import io.github.liroxlabs.shopee.api.payment.model.response.EscrowItemEntry;
import io.github.liroxlabs.shopee.api.payment.model.response.EscrowOrderIncomeEntry;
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
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-end tests of the payment module against a local
 * {@link HttpServer}: verifies the exact wire shape (GET query params,
 * JSON bodies, array / top-level-data envelopes) and the response
 * variants. All fixtures come from the official doc samples
 * (placeholders {@code "-"} and {@code " "} normalized to {@code ""}).
 */
class ShopeePaymentApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples, normalized)
    // ------------------------------------------------------------------

    private static final String GET_ESCROW_DETAIL_OK =
            "{\"response\":{\"order_sn\":\"220725D58XURJS\",\"buyer_user_name\":\"xixxixi\","
                    + "\"return_order_sn_list\":[],\"order_income\":{"
                    + "\"escrow_amount\":100,\"buyer_total_amount\":99,"
                    + "\"order_original_price\":110,\"original_price\":139,"
                    + "\"order_discounted_price\":100,\"order_selling_price\":100,"
                    + "\"order_seller_discount\":10,\"bcrs_deposit\":0.1,"
                    + "\"seller_discount\":10,\"shopee_discount\":10,"
                    + "\"voucher_from_seller\":10,\"voucher_from_shopee\":10,"
                    + "\"voucher_from_external_party\":0.1,\"coins\":0.1,"
                    + "\"buyer_paid_shipping_fee\":0.1,\"buyer_transaction_fee\":0.1,"
                    + "\"cross_border_tax\":0.1,\"payment_promotion\":0.1,"
                    + "\"commission_fee\":0.1,\"service_fee\":0.1,"
                    + "\"seller_transaction_fee\":0.1,\"seller_lost_compensation\":0.1,"
                    + "\"seller_coin_cash_back\":0.1,\"escrow_tax\":0.1,"
                    + "\"estimated_shipping_fee\":10,\"final_shipping_fee\":-10,"
                    + "\"actual_shipping_fee\":10,\"shipping_fee_sst\":0.1,"
                    + "\"order_chargeable_weight\":500,\"shopee_shipping_rebate\":0.1,"
                    + "\"shipping_fee_discount_from_3pl\":0.1,"
                    + "\"seller_shipping_discount\":0.1,\"seller_voucher_code\":[],"
                    + "\"drc_adjustable_refund\":0.1,\"cost_of_goods_sold\":1,"
                    + "\"original_cost_of_goods_sold\":0.1,"
                    + "\"original_shopee_discount\":0.1,\"seller_return_refund\":0.1,"
                    + "\"items\":[{\"item_id\":800062998,\"item_name\":\"Product\","
                    + "\"item_sku\":\"\",\"model_id\":0,\"model_name\":\"\",\"model_sku\":\"\","
                    + "\"line_item_id\":2600144043,\"original_price\":139,"
                    + "\"original_price_pri\":110,\"selling_price\":100,"
                    + "\"discounted_price\":99,\"bcrs_deposit\":0.1,\"seller_discount\":10,"
                    + "\"shopee_discount\":10,\"discount_from_coin\":0.1,"
                    + "\"discount_from_voucher_shopee\":10,"
                    + "\"discount_from_voucher_seller\":10,"
                    + "\"activity_type\":\"bundle_deal\",\"activity_id\":0,"
                    + "\"is_main_item\":false,\"quantity_purchased\":1,"
                    + "\"is_b2c_shop_item\":false,\"ams_commission_fee\":0.1,\"is_kit\":true,"
                    + "\"kit_items\":{\"original_product_id\":0.1,"
                    + "\"original_model_id\":0.1,\"total_qty\":0.1,"
                    + "\"original_price\":0.1,\"proportional_price\":0.1},"
                    + "\"promotion_list\":[{\"promotion_type\":\"seller_discount\","
                    + "\"promotion_id\":848474823}]}],"
                    + "\"escrow_amount_pri\":0.1,\"buyer_total_amount_pri\":0.1,"
                    + "\"original_price_pri\":0.1,\"seller_return_refund_pri\":0.1,"
                    + "\"commission_fee_pri\":0.1,\"service_fee_pri\":0.1,"
                    + "\"drc_adjustable_refund_pri\":0.1,\"pri_currency\":\"0.0\","
                    + "\"aff_currency\":\"0.0\",\"exchange_rate\":0.1,"
                    + "\"reverse_shipping_fee\":0.1,\"reverse_shipping_fee_sst\":0.1,"
                    + "\"final_product_protection\":0.1,\"credit_card_promotion\":0.1,"
                    + "\"credit_card_transaction_fee\":0.1,\"final_product_vat_tax\":0.1,"
                    + "\"final_shipping_vat_tax\":0.1,\"campaign_fee\":0.1,"
                    + "\"sip_subsidy\":0.57,\"sip_subsidy_pri\":2.8,"
                    + "\"rsf_seller_protection_fee_claim_amount\":0.1,"
                    + "\"shipping_seller_protection_fee_amount\":0.1,"
                    + "\"final_escrow_product_gst\":4.35,\"final_escrow_shipping_gst\":0.07,"
                    + "\"delivery_seller_protection_fee_premium_amount\":0.1,"
                    + "\"order_adjustment\":[{\"amount\":10.1,\"date\":1688107565,"
                    + "\"currency\":\"TWD\",\"adjustment_reason\":\"\"}],"
                    + "\"total_adjustment_amount\":10.1,"
                    + "\"escrow_amount_after_adjustment\":110.1,"
                    + "\"order_ams_commission_fee\":0.1,"
                    + "\"buyer_payment_method\":\"Credit Card/Debit Card\","
                    + "\"instalment_plan\":\"N/A\",\"sales_tax_on_lvg\":0.99,"
                    + "\"final_return_to_seller_shipping_fee\":0.1,"
                    + "\"withholding_tax\":0.1,\"overseas_return_service_fee\":0.1,"
                    + "\"prorated_coins_value_offset_return_items\":0.1,"
                    + "\"prorated_shopee_voucher_offset_return_items\":0.1,"
                    + "\"prorated_seller_voucher_offset_return_items\":0.1,"
                    + "\"prorated_payment_channel_promo_bank_offset_return_items\":0.1,"
                    + "\"prorated_payment_channel_promo_shopee_offset_return_items\":0.1,"
                    + "\"fsf_seller_protection_fee_claim_amount\":0.1,"
                    + "\"vat_on_imported_goods\":0.1,"
                    + "\"tenure_info_list\":{\"payment_channel_name\":\"\","
                    + "\"instalment_plan\":\"\"},"
                    + "\"withholding_vat_tax\":1,\"withholding_pit_tax\":2,"
                    + "\"withholding_cit_tax\":3,"
                    + "\"tax_registration_code\":\"8881234567-888\","
                    + "\"seller_order_processing_fee\":3,"
                    + "\"buyer_paid_packaging_fee\":0.1,"
                    + "\"trade_in_bonus_by_seller\":0.1,\"fbs_fee\":0.1,"
                    + "\"net_commission_fee\":0.1,\"net_service_fee\":0.1,"
                    + "\"net_commission_fee_info_list\":{\"rule_id\":0.1,\"fee_amount\":0.1,"
                    + "\"rule_display_name\":\"\"},"
                    + "\"net_service_fee_info_list\":{\"rule_id\":0.1,\"fee_amount\":0.1,"
                    + "\"rule_display_name\":\"\",\"category\":\"\"},"
                    + "\"seller_product_rebate\":{\"amount\":0.1,"
                    + "\"commission_fee_offset\":0.1,\"service_fee_offset\":0.1},"
                    + "\"pix_discount\":0.1,"
                    + "\"prorated_pix_discount_offset_return_items\":0.1,"
                    + "\"ads_escrow_top_up_fee_or_technical_support_fee\":0.1,"
                    + "\"th_import_duty\":0.1,\"remaining_voucher\":10},"
                    + "\"buyer_payment_info\":{\"buyer_payment_method\":\"\","
                    + "\"buyer_service_fee\":0.1,\"buyer_tax_amount\":0.1,"
                    + "\"buyer_total_amount\":0.1,\"shopeevip_subtotal\":0.1,"
                    + "\"credit_card_promotion\":0.1,\"icms_tax_amount\":0.1,"
                    + "\"import_tax_amount\":0.1,\"initial_buyer_txn_fee\":0.1,"
                    + "\"insurance_premium\":0.1,\"iof_tax_amount\":0.1,"
                    + "\"is_paid_by_credit_card\":false,\"merchant_subtotal\":0.1,"
                    + "\"seller_voucher\":0.1,\"shipping_fee\":0.1,"
                    + "\"shipping_fee_sst_amount\":0.1,\"shopee_voucher\":0.1,"
                    + "\"shopee_coins_redeemed\":0.1,\"buyer_paid_packaging_fee\":0.1,"
                    + "\"trade_in_bonus\":0.1,\"bulky_handling_fee\":0.1,"
                    + "\"discount_pix\":0.1,\"bcrs_deposit\":0.1,"
                    + "\"ads_voucher_discount\":0.1,\"buyer_instant_fee\":0.1}},"
                    + "\"request_id\":\"10fff653c945a390f8e1323c6bdffff4\","
                    + "\"error\":\"\",\"message\":\"\"}";

    private static final String GET_ESCROW_DETAIL_BATCH_OK =
            "{\"response\":[{\"escrow_detail\":{\"order_sn\":\"220725D58XURJS\","
                    + "\"buyer_user_name\":\"xixxixi\",\"return_order_sn_list\":[],"
                    + "\"order_income\":{\"escrow_amount\":0.1,"
                    + "\"order_original_price\":0.1,\"original_price\":0.1,"
                    + "\"order_selling_price\":0.1,\"bcrs_deposit\":0.1,"
                    + "\"order_seller_discount\":0.1,\"seller_discount\":0.1,"
                    + "\"order_discounted_price\":0.1,\"shopee_discount\":0.1,"
                    + "\"voucher_from_seller\":0.1,\"voucher_from_shopee\":0.1,"
                    + "\"voucher_from_external_party\":0.1,\"coins\":0.1,"
                    + "\"cross_border_tax\":0.1,\"payment_promotion\":0.1,"
                    + "\"commission_fee\":0.1,\"service_fee\":0.1,"
                    + "\"seller_transaction_fee\":0.1,\"seller_lost_compensation\":0.1,"
                    + "\"seller_coin_cash_back\":0.1,\"escrow_tax\":0.1,"
                    + "\"final_shipping_fee\":0.1,\"actual_shipping_fee\":0.1,"
                    + "\"shopee_shipping_rebate\":0.1,\"shipping_fee_sst\":0.1,"
                    + "\"shipping_fee_discount_from_pl\":0.1,"
                    + "\"seller_shipping_discount\":0.1,"
                    + "\"estimated_shipping_fee\":0.1,\"seller_voucher_code\":[\"CODE1\"],"
                    + "\"drc_adjustable_refund\":0.1,\"refund_amount_to_buyer\":0.1,"
                    + "\"cost_of_goods_sold\":0.1,\"original_cost_of_goods_sold\":0.1,"
                    + "\"original_shopee_discount\":0.1,"
                    + "\"items\":[{\"item_id\":0,\"item_name\":\"\",\"item_sku\":\"\","
                    + "\"model_id\":0,\"model_name\":\"\",\"model_sku\":\"\","
                    + "\"line_item_id\":2600144043,\"original_price\":0.1,"
                    + "\"original_price_pri\":0.1,\"selling_price\":0.1,"
                    + "\"discounted_price\":0.1,\"bcrs_deposit\":0.1,"
                    + "\"seller_discount\":0.1,\"shopee_discount\":0.1,"
                    + "\"discount_from_coin\":0.1,\"discount_from_voucher_shopee\":0.1,"
                    + "\"discount_from_voucher_seller\":0.1,\"activity_type\":\"\","
                    + "\"activity_id\":0,\"is_main_item\":true,"
                    + "\"quantity_purchased\":0,\"is_b2c_shop_item\":true,"
                    + "\"ams_commission_fee\":0.1,\"is_kit\":true,"
                    + "\"kit_items\":{\"original_product_id\":0.1,"
                    + "\"original_model_id\":0.1,\"total_qty\":0.1,"
                    + "\"original_price\":0.1,\"proportional_price\":0.1},"
                    + "\"promotion_list\":[{\"promotion_type\":\"seller_discount\","
                    + "\"promotion_id\":871828283}]}],"
                    + "\"escrow_amount_pri\":0.1,\"buyer_total_amount_pri\":0.1,"
                    + "\"original_price_pri\":0.1,\"seller_return_refund_pri\":0.1,"
                    + "\"commission_fee_pri\":0.1,\"service_fee_pri\":0.1,"
                    + "\"drc_adjustable_refund_pri\":0.1,\"pri_currency\":\"\","
                    + "\"aff_currency\":\"\",\"exchange_rate\":0.1,"
                    + "\"reverse_shipping_fee\":0.1,\"reverse_shipping_fee_sst\":0.1,"
                    + "\"final_product_protection\":0.1,\"credit_card_promotion\":0.1,"
                    + "\"credit_card_transaction_fee\":0.1,\"final_product_vat_tax\":0.1,"
                    + "\"final_shipping_vat_tax\":0.1,\"campaign_fee\":0.1,"
                    + "\"sip_subsidy\":0.1,\"sip_subsidy_pri\":0.1,"
                    + "\"rsf_seller_protection_fee_claim_amount\":0.1,"
                    + "\"rsf_seller_protection_fee_premium_amount\":0.1,"
                    + "\"final_escrow_product_gst\":0.1,\"final_escrow_shipping_gst\":0.1,"
                    + "\"delivery_seller_protection_fee_premium_amount\":0.1,"
                    + "\"order_ams_commission_fee\":0.1,"
                    + "\"buyer_payment_method\":\"MOLPay\",\"instalment_plan\":\"6x\","
                    + "\"sales_tax_on_lvg\":0.1,\"withholding_tax\":0.1,"
                    + "\"overseas_return_service_fee\":0.1,"
                    + "\"prorated_coins_value_offset_return_items\":0.1,"
                    + "\"prorated_shopee_voucher_offset_return_items\":0.1,"
                    + "\"prorated_seller_voucher_offset_return_items\":0.1,"
                    + "\"prorated_payment_channel_promo_bank_offset_return_items\":0.1,"
                    + "\"prorated_payment_channel_promo_shopee_offset_return_items\":0.1,"
                    + "\"fsf_seller_protection_fee_claim_amount\":0.1,"
                    + "\"shipping_seller_protection_fee_amount\":0.1,"
                    + "\"final_return_to_seller_shipping_fee\":0.1,"
                    + "\"vat_on_imported_goods\":0.1,\"withholding_vat_tax\":1,"
                    + "\"withholding_pit_tax\":2,\"withholding_cit_tax\":3,"
                    + "\"tax_registration_code\":\"8881234567-888\","
                    + "\"seller_order_processing_fee\":3,"
                    + "\"buyer_paid_packaging_fee\":0.1,"
                    + "\"trade_in_bonus_seller\":0.1,\"fbs_fee\":0.1,"
                    + "\"net_commission_fee\":0.1,\"net_service_fee\":0.1,"
                    + "\"net_commission_fee_info_list\":{\"rule_id\":0.1,"
                    + "\"fee_amount\":0.1,\"rule_display_name\":\"\"},"
                    + "\"net_service_fee_info_list\":{\"rule_id\":0.1,"
                    + "\"fee_amount\":0.1,\"rule_display_name\":\"\",\"category\":\"\"},"
                    + "\"seller_product_rebate\":{\"amount\":0.1,"
                    + "\"commission_fee_offset\":0.1,\"service_fee_offset\":0.1},"
                    + "\"pix_discount\":0.1,"
                    + "\"prorated_pix_discount_offset_return_items\":0.1,"
                    + "\"ads_escrow_top_up_fee_or_technical_support_fee\":0.1,"
                    + "\"th_import_duty\":0.1,\"remaining_voucher\":10},"
                    + "\"buyer_payment_info\":{\"buyer_payment_method\":\"\","
                    + "\"buyer_service_fee\":\"\",\"buyer_tax_amount\":0.1,"
                    + "\"buyer_total_amount\":0.1,\"shopeevip_subtotal\":0.1,"
                    + "\"bcrs_discount\":0.1,\"credit_card_promotion\":0.1,"
                    + "\"icms_tax_amount\":0.1,\"import_tax_amount\":0.1,"
                    + "\"initial_buyer_txn_fee\":0.1,\"insurance_premium\":0.1,"
                    + "\"iof_tax_amount\":0.1,\"is_paid_by_credit_card\":true,"
                    + "\"merchant_subtotal\":0.1,\"seller_voucher\":0.1,"
                    + "\"shipping_fee\":0.1,\"shipping_fee_sst_amount\":0.1,"
                    + "\"shopee_voucher\":0.1,\"shopee_coins_redeemed\":0.1,"
                    + "\"buyer_paid_packaging_fee\":0.1,\"trade_in_bonus\":0.1,"
                    + "\"bulky_handling_fee\":0.1,\"discount_pix\":0.1,"
                    + "\"bcrs_deposit\":0.1,\"ads_voucher_discount\":0.1,"
                    + "\"buyer_instant_fee\":0.1}}}],\"request_id\":"
                    + "\"c19642ca9935aa8a693c243e816fea41\",\"error\":\"\",\"message\":\"\"}";

    private static final String GET_ESCROW_LIST_OK =
            "{\"request_id\":\"8d7de8c04b4cd5f3df9e4aa98c2d87d1\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"more\":true,\"escrow_list\":["
                    + "{\"order_sn\":\"220415N6SB140P\",\"payout_amount\":57334,"
                    + "\"escrow_release_time\":1651849648},"
                    + "{\"order_sn\":\"220415M9J6GHBP\",\"payout_amount\":5930,"
                    + "\"escrow_release_time\":1651849648}]}}";

    private static final String GET_PAYOUT_DETAIL_OK =
            "{\"request_id\":\"5bd2a33faed0007f4883797f590e2a26\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":{\"more\":false,\"payout_list\":[{\"payout_info\":{"
                    + "\"from_currency\":\"VND\",\"payout_currency\":\"USD\","
                    + "\"from_amount\":591797912,\"payout_amount\":25678.64,"
                    + "\"exchange_rate\":\"0.00\",\"payout_time\":1651842208,"
                    + "\"pay_service\":\"Payoneer\",\"payee_id\":\"279016275538\"},"
                    + "\"escrow_list\":[{\"escrow_amount\":20865,\"currency\":\"VND\","
                    + "\"order_sn\":\"220404NF3CFFNY\"},"
                    + "{\"escrow_amount\":53122,\"currency\":\"VND\","
                    + "\"order_sn\":\"220411AQSDPW3U\"}],"
                    + "\"offline_adjustment_list\":[{\"adjustment_amount\":2,"
                    + "\"module\":\"Commission Fee\","
                    + "\"remark\":\"DRC commission fee adjustment\","
                    + "\"scenario\":\"Commission Fee Adjustment\","
                    + "\"adjustment_level\":\"shop\",\"order_sn\":\"220322JUMMT0S0\"},"
                    + "{\"adjustment_amount\":45,\"module\":\"Refund Amount\","
                    + "\"remark\":\"Order 220312Q2BN0SH1, New RR\","
                    + "\"scenario\":\"Refund Compensation\",\"adjustment_level\":\"shop\","
                    + "\"order_sn\":\"220312Q2BN0SH1\"}]}]}}";

    private static final String GET_PAYOUT_INFO_OK =
            "{\"response\":{\"payout_list\":[{\"from_currency\":\"SGD\","
                    + "\"payout_currency\":\"SGD\",\"from_amount\":1,"
                    + "\"payout_amount\":1,\"exchange_rate\":\"1\","
                    + "\"payout_time\":1691638015,\"pay_service\":\"\","
                    + "\"payee_id\":\"\","
                    + "\"encrypted_payout_id\":\"11796795500890875355\"},"
                    + "{\"from_currency\":\"SGD\",\"payout_currency\":\"SGD\","
                    + "\"from_amount\":-594.78,\"payout_amount\":-594.78,"
                    + "\"exchange_rate\":\"1\",\"payout_time\":1691637692,"
                    + "\"pay_service\":\"\",\"payee_id\":\"\","
                    + "\"encrypted_payout_id\":\"1037637926329180766\"}],"
                    + "\"more\":false,\"next_cursor\":\"\"},"
                    + "\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"bdb077c90923be4527a374c1e6db2400\"}";

    private static final String GET_BILLING_TRANSACTION_INFO_OK =
            "{\"response\":{\"transactions\":[{\"amount\":-594.78,\"currency\":\"SGD\","
                    + "\"order_sn\":\"230712RFB30UES\",\"cost_header\":\"Refund Amount\","
                    + "\"scenario\":\"Return Refund After Order Completed\","
                    + "\"remark\":\"Deduction on return refund requests raised after order is completed\","
                    + "\"level\":\"ORDER\",\"billing_transaction_type\":\"ADJUSTMENT\","
                    + "\"billing_transaction_status\":\"RELEASED\"}],"
                    + "\"more\":false,\"next_cursor\":\"\"},"
                    + "\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"dec735be0923db4f300912f713010900\"}";

    private static final String INSTALLMENT_STATUS_OK =
            "{\"response\":{\"installment_status\":1},"
                    + "\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"c164225d3568c9023dc42822ffe6ff6a\"}";

    private static final String ITEM_INSTALLMENT_OK =
            "{\"response\":{\"item_installment_list\":[{\"item_id\":1,"
                    + "\"tenure_list\":[3,6,9]}]},"
                    + "\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"xduiwekui134\"}";

    private static final String GET_PAYMENT_METHOD_LIST_OK =
            "{\"request_id\":\"fbb8eb389cf94bad423f32e2735cc0dc\",\"error\":\"\",\"message\":\"\","
                    + "\"response\":[{\"payment_method\":[\"Cybersource\","
                    + "\"Nicepay CC (ANZ) 18x installment plan\"],\"region\":\"ID\"},"
                    + "{\"payment_method\":[\"MOLPay\",\"WeChat Pay (New)\"],"
                    + "\"region\":\"MY\"},"
                    + "{\"payment_method\":[\"Android Pay\",\"Cybersource\"],"
                    + "\"region\":\"SG\"}]}";

    private static final String GET_WALLET_TRANSACTION_LIST_OK =
            "{\"response\":{\"transaction_list\":[{\"status\":\"COMPLETED\","
                    + "\"transaction_type\":\"ESCROW_VERIFIED_ADD\","
                    + "\"txn_title\":\"\",\"amount\":57334,"
                    + "\"current_balance\":100000,\"create_time\":1651849648,"
                    + "\"order_sn\":\"220415N6SB140P\",\"refund_sn\":\"\","
                    + "\"withdrawal_type\":\"\",\"transaction_fee\":1,"
                    + "\"description\":\"\",\"buyer_name\":\"\",\"pay_order_list\":["
                    + "{\"order_sn\":\"220415N6SB140P\",\"shop_name\":\"shop-a\"}],"
                    + "\"shop_name\":\"shop-a\",\"withdrawal_id\":0,\"reason\":\"\","
                    + "\"root_withdrawal_id\":0,\"transaction_tab_type\":\"\","
                    + "\"money_flow\":\"MONEY_IN\",\"outlet_shop_name\":\"\"}],"
                    + "\"more\":false},"
                    + "\"request_id\":\"r1\",\"error\":\"\",\"message\":\"\"}";

    private static final String GENERATE_INCOME_STATEMENT_OK =
            "{\"response\":{\"id\":123456789},"
                    + "\"error\":\"\",\"message\":\"\"}";

    private static final String GET_INCOME_STATEMENT_OK =
            "{\"response\":{\"id\":123456,\"file_name\":\"weekly_report_20241111.pdf\","
                    + "\"status\":1,\"generated_time\":12345678987654,"
                    + "\"file_link\":\"https://seller.uat.shopee.sg/api/v4/accounting/pc/seller_income/income_report/get_income_document_file?path=0/ODljOWY0MjYtOTExMS00MmIxLTkzOGEtNzQ1MmEyZThiZGJi/weekly_report_20241111.pdf\"},"
                    + "\"error\":\"\",\"message\":\"\"}";

    private static final String GENERATE_INCOME_REPORT_OK =
            "{\"response\":{\"id\":987654321},\"error\":\"\",\"msg\":\"\"}";

    private static final String GET_INCOME_REPORT_OK =
            "{\"response\":{\"id\":987654321,"
                    + "\"file_name\":\"income_report_20241111.csv\",\"status\":2,"
                    + "\"generated_time\":1730000000,"
                    + "\"file_link\":\"https://seller.uat.shopee.sg/report/987654321.csv\"},"
                    + "\"error\":\"\",\"msg\":\"\"}";

    private static final String GET_INCOME_OVERVIEW_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"e3e3e7f34151e704736b612a6b9ae101\","
                    + "\"response\":{\"latest_payout_date\":\"2024-11-11\","
                    + "\"total_income\":{\"pending_amount\":4010,"
                    + "\"released_amount\":1545}}}";

    private static final String GET_INCOME_DETAIL_OK =
            "{\"error\":\"\","
                    + "\"income_detail_list\":{\"list\":["
                    + "{\"actual_payout_time\":1762532978,\"currency\":\"IDR\","
                    + "\"order_sn\":\"251101MPY3RDD3\",\"payment_method\":\"Cash on Delivery\","
                    + "\"released_amount\":19246,\"status\":\"Dana telah dilepaskan\"},"
                    + "{\"actual_payout_time\":1762530072,\"currency\":\"IDR\","
                    + "\"order_sn\":\"251101KV5GUESA\",\"payment_method\":\"ShopeePay Balance\","
                    + "\"released_amount\":21455,\"status\":\"Dana telah dilepaskan\"}],"
                    + "\"next_page\":{\"cursor\":\"216223606250140\",\"page_size\":10}},"
                    + "\"message\":\"\","
                    + "\"request_id\":\"956651be4362b78fb565545dcc83a400\"}";

    // ------------------------------------------------------------------
    // local mock server
    // ------------------------------------------------------------------

    private static final class CapturedRequest {
        String method;
        String path;
        String query;
        String body;
        String contentType;
    }

    private HttpServer server;
    private String host;
    private final List<CapturedRequest> captured = new ArrayList<CapturedRequest>();
    private final Map<String, String> cannedBodies = new HashMap<String, String>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        cannedBodies.put("/api/v2/payment/get_escrow_detail", GET_ESCROW_DETAIL_OK);
        cannedBodies.put("/api/v2/payment/get_escrow_detail_batch", GET_ESCROW_DETAIL_BATCH_OK);
        cannedBodies.put("/api/v2/payment/get_escrow_list", GET_ESCROW_LIST_OK);
        cannedBodies.put("/api/v2/payment/set_shop_installment_status", INSTALLMENT_STATUS_OK);
        cannedBodies.put("/api/v2/payment/get_shop_installment_status", INSTALLMENT_STATUS_OK);
        cannedBodies.put("/api/v2/payment/get_payout_detail", GET_PAYOUT_DETAIL_OK);
        cannedBodies.put("/api/v2/payment/set_item_installment_status", ITEM_INSTALLMENT_OK);
        cannedBodies.put("/api/v2/payment/get_item_installment_status", ITEM_INSTALLMENT_OK);
        cannedBodies.put("/api/v2/payment/get_payment_method_list", GET_PAYMENT_METHOD_LIST_OK);
        cannedBodies.put("/api/v2/payment/get_wallet_transaction_list",
                GET_WALLET_TRANSACTION_LIST_OK);
        cannedBodies.put("/api/v2/payment/get_payout_info", GET_PAYOUT_INFO_OK);
        cannedBodies.put("/api/v2/payment/get_billing_transaction_info",
                GET_BILLING_TRANSACTION_INFO_OK);
        cannedBodies.put("/api/v2/payment/generate_income_statement",
                GENERATE_INCOME_STATEMENT_OK);
        cannedBodies.put("/api/v2/payment/get_income_statement", GET_INCOME_STATEMENT_OK);
        cannedBodies.put("/api/v2/payment/generate_income_report", GENERATE_INCOME_REPORT_OK);
        cannedBodies.put("/api/v2/payment/get_income_report", GET_INCOME_REPORT_OK);
        cannedBodies.put("/api/v2/payment/get_income_overview", GET_INCOME_OVERVIEW_OK);
        cannedBodies.put("/api/v2/payment/get_income_detail", GET_INCOME_DETAIL_OK);
    }

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] resp = cannedBodies.get(c.path).getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().add("Content-Type", "application/json");
        ex.sendResponseHeaders(200, resp.length == 0 ? -1 : resp.length);
        OutputStream os = ex.getResponseBody();
        os.write(resp);
        os.close();
    }

    private CapturedRequest capture(HttpExchange ex) throws IOException {
        CapturedRequest c = new CapturedRequest();
        c.method = ex.getRequestMethod();
        c.path = ex.getRequestURI().getPath();
        c.query = ex.getRequestURI().getQuery();
        c.contentType = ex.getRequestHeaders().getFirst("Content-Type");
        StringBuilder sb = new StringBuilder();
        InputStream in = ex.getRequestBody();
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) > 0) {
            sb.append(new String(buf, 0, n, "UTF-8"));
        }
        c.body = sb.toString();
        captured.add(c);
        return c;
    }

    private ShopeeClient newClient() {
        return new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
    }

    private ShopeePaymentApi api() {
        return new ShopeePaymentApi(newClient());
    }

    private static Map<String, String> splitQuery(String query) {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (query == null) {
            return m;
        }
        for (String pair : query.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0) {
                m.put(pair.substring(0, i), pair.substring(i + 1));
            }
        }
        return m;
    }

    private static Map<String, String> commonParams(Map<String, String> q) {
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertEquals(String.valueOf(SHOP_ID), q.get("shop_id"));
        assertEquals(SHOP_TOKEN, q.get("access_token"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    // ------------------------------------------------------------------
    // endpoints
    // ------------------------------------------------------------------

    @Test
    void getEscrowDetailEndToEnd() {
        GetEscrowDetailRequest req =
                GetEscrowDetailRequest.builder().orderSn("220914R9U7D3C6").build();
        ShopeeApiResponse<GetEscrowDetailResult> resp =
                api().getEscrowDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetEscrowDetailResult data = resp.requireData();
        assertEquals("220725D58XURJS", data.getOrderSn());
        assertEquals("xixxixi", data.getBuyerUserName());
        assertTrue(data.getReturnOrderSnList().isEmpty());
        EscrowOrderIncomeEntry income = data.getOrderIncome();
        assertEquals(Double.valueOf(100.0), income.getEscrowAmount());
        assertEquals(Double.valueOf(99.0), income.getBuyerTotalAmount());
        assertEquals(Double.valueOf(10.0), income.getOrderSellerDiscount());
        assertEquals(Integer.valueOf(500), income.getOrderChargeableWeight());
        assertEquals(Double.valueOf(-10.0), income.getFinalShippingFee());
        assertEquals(Double.valueOf(0.57), income.getSipSubsidy());
        assertEquals("TWD", income.getOrderAdjustment().get(0).getCurrency());
        assertEquals(Long.valueOf(1688107565L), income.getOrderAdjustment().get(0).getDate());
        assertEquals(Double.valueOf(110.1), income.getEscrowAmountAfterAdjustment());
        assertEquals("Credit Card/Debit Card", income.getBuyerPaymentMethod());
        assertEquals("N/A", income.getInstalmentPlan());
        assertEquals("8881234567-888", income.getTaxRegistrationCode());
        // doc trees type these objects, but the name implies a list; the
        // mapper accepts a single value as an array
        assertEquals(1, income.getTenureInfoList().size());
        assertEquals(1, income.getNetCommissionFeeInfoList().size());
        assertEquals(1, income.getNetServiceFeeInfoList().size());
        assertEquals(Double.valueOf(0.1), income.getSellerProductRebate().getAmount());
        assertEquals(1, income.getItems().size());
        EscrowItemEntry item = income.getItems().get(0);
        assertEquals(Long.valueOf(800062998L), item.getItemId());
        assertEquals(Long.valueOf(2600144043L), item.getLineItemId());
        assertEquals("bundle_deal", item.getActivityType());
        assertEquals(Boolean.FALSE, item.getIsMainItem());
        assertEquals(Boolean.TRUE, item.getIsKit());
        assertEquals(Boolean.FALSE, item.getIsB2cShopItem());
        assertEquals(Double.valueOf(0.1), item.getKitItems().getProportionalPrice());
        assertEquals("seller_discount", item.getPromotionList().get(0).getPromotionType());
        assertEquals(Long.valueOf(848474823L), item.getPromotionList().get(0).getPromotionId());
        EscrowBuyerPaymentInfoEntry payment = data.getBuyerPaymentInfo();
        assertEquals(Boolean.FALSE, payment.getIsPaidByCreditCard());
        assertEquals("0.1", payment.getBuyerServiceFee());
        assertNull(payment.getBcrsDiscount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/payment/get_escrow_detail", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("220914R9U7D3C6", q.get("order_sn"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getEscrowDetailBatchEndToEnd() {
        GetEscrowDetailBatchRequest req = GetEscrowDetailBatchRequest.builder()
                .orderSnList(Arrays.asList("220725D58XURJS", "220725D58XURJ2"))
                .build();
        ShopeeApiResponse<List<GetEscrowDetailBatchResult>> resp =
                api().getEscrowDetailBatch(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<GetEscrowDetailBatchResult> data = resp.requireData();
        assertEquals(1, data.size());
        GetEscrowDetailResult detail = data.get(0).getEscrowDetail();
        assertEquals("220725D58XURJS", detail.getOrderSn());
        EscrowOrderIncomeEntry income = detail.getOrderIncome();
        assertEquals(Double.valueOf(0.1), income.getShippingFeeDiscountFromPl());
        assertEquals(Double.valueOf(0.1), income.getRefundAmountToBuyer());
        assertEquals(Arrays.asList("CODE1"), income.getSellerVoucherCode());
        assertEquals(Double.valueOf(0.1), income.getRsfSellerProtectionFeePremiumAmount());
        assertEquals("MOLPay", income.getBuyerPaymentMethod());
        assertEquals("6x", income.getInstalmentPlan());
        assertEquals(Double.valueOf(0.1), income.getTradeInBonusSeller());
        assertNull(income.getSellerReturnRefund());
        assertNull(income.getOrderAdjustment());
        EscrowBuyerPaymentInfoEntry payment = detail.getBuyerPaymentInfo();
        assertEquals("", payment.getBuyerServiceFee());
        assertEquals(Double.valueOf(0.1), payment.getBcrsDiscount());
        assertEquals(Boolean.TRUE, payment.getIsPaidByCreditCard());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/payment/get_escrow_detail_batch", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"order_sn_list\":[\"220725D58XURJS\",\"220725D58XURJ2\"]"),
                c.body);
    }

    @Test
    void getEscrowListEndToEnd() {
        GetEscrowListRequest req = GetEscrowListRequest.builder()
                .releaseTimeFrom(1651680000L)
                .releaseTimeTo(1651939200L)
                .pageSize(40L)
                .pageNo(1L)
                .build();
        ShopeeApiResponse<GetEscrowListResult> resp =
                api().getEscrowList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetEscrowListResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getMore());
        assertEquals(2, data.getEscrowList().size());
        GetEscrowListResult.EscrowListEntry first = data.getEscrowList().get(0);
        assertEquals("220415N6SB140P", first.getOrderSn());
        assertEquals(Double.valueOf(57334.0), first.getPayoutAmount());
        assertEquals(Long.valueOf(1651849648L), first.getEscrowReleaseTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1651680000", q.get("release_time_from"));
        assertEquals("1651939200", q.get("release_time_to"));
        assertEquals("40", q.get("page_size"));
        assertEquals("1", q.get("page_no"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void setShopInstallmentStatusEndToEnd() {
        SetShopInstallmentStatusRequest req =
                SetShopInstallmentStatusRequest.builder().installmentStatus(1).build();
        ShopeeApiResponse<SetShopInstallmentStatusResult> resp =
                api().setShopInstallmentStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Integer.valueOf(1), resp.requireData().getInstallmentStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/payment/set_shop_installment_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"installment_status\":1"), c.body);
    }

    @Test
    void getShopInstallmentStatusEndToEnd() {
        ShopeeApiResponse<GetShopInstallmentStatusResult> resp =
                api().getShopInstallmentStatus(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Integer.valueOf(1), resp.requireData().getInstallmentStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/payment/get_shop_installment_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getPayoutDetailEndToEnd() {
        GetPayoutDetailRequest req = GetPayoutDetailRequest.builder()
                .pageSize(10L)
                .pageNo(1L)
                .payoutTimeFrom(1643365068L)
                .payoutTimeTo(1659003469L)
                .build();
        ShopeeApiResponse<GetPayoutDetailResult> resp =
                api().getPayoutDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetPayoutDetailResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(1, data.getPayoutList().size());
        GetPayoutDetailResult.PayoutEntry payout = data.getPayoutList().get(0);
        GetPayoutDetailResult.PayoutEntry.PayoutInfoEntry info = payout.getPayoutInfo();
        assertEquals("VND", info.getFromCurrency());
        assertEquals("USD", info.getPayoutCurrency());
        assertEquals(Double.valueOf(591797912.0), info.getFromAmount());
        assertEquals(Double.valueOf(25678.64), info.getPayoutAmount());
        assertEquals("Payoneer", info.getPayService());
        assertEquals("279016275538", info.getPayeeId());
        assertEquals(2, payout.getEscrowList().size());
        assertEquals("220404NF3CFFNY", payout.getEscrowList().get(0).getOrderSn());
        assertEquals(2, payout.getOfflineAdjustmentList().size());
        assertEquals("Refund Compensation",
                payout.getOfflineAdjustmentList().get(1).getScenario());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("10", q.get("page_size"));
        assertEquals("1", q.get("page_no"));
        assertEquals("1643365068", q.get("payout_time_from"));
        assertEquals("1659003469", q.get("payout_time_to"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void setItemInstallmentStatusEndToEnd() {
        SetItemInstallmentStatusRequest req = SetItemInstallmentStatusRequest.builder()
                .itemIdList(Arrays.asList(1L, 2L))
                .tenureList(Arrays.asList(3, 6))
                .participatePlanAhora(false)
                .build();
        ShopeeApiResponse<ItemInstallmentResult> resp =
                api().setItemInstallmentStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ItemInstallmentResult data = resp.requireData();
        assertEquals(1, data.getItemInstallmentList().size());
        assertEquals(Long.valueOf(1L), data.getItemInstallmentList().get(0).getItemId());
        assertEquals(Arrays.asList(3, 6, 9),
                data.getItemInstallmentList().get(0).getTenureList());
        assertNull(data.getItemPlanAhoraList());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/payment/set_item_installment_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"item_id_list\":[1,2]"), c.body);
        assertTrue(c.body.contains("\"tenure_list\":[3,6]"), c.body);
        assertTrue(c.body.contains("\"participate_plan_ahora\":false"), c.body);
    }

    @Test
    void getItemInstallmentStatusEndToEnd() {
        GetItemInstallmentStatusRequest req = GetItemInstallmentStatusRequest.builder()
                .itemIdList(Arrays.asList(1L))
                .build();
        ShopeeApiResponse<ItemInstallmentResult> resp =
                api().getItemInstallmentStatus(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(1L),
                resp.requireData().getItemInstallmentList().get(0).getItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/payment/get_item_installment_status", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"item_id_list\":[1]"), c.body);
    }

    @Test
    void getPaymentMethodListEndToEnd() {
        ShopeeApiResponse<List<PaymentMethodEntry>> resp =
                api().getPaymentMethodList(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        List<PaymentMethodEntry> data = resp.requireData();
        assertEquals(3, data.size());
        assertEquals("ID", data.get(0).getRegion());
        assertTrue(data.get(0).getPaymentMethod().contains("Cybersource"));
        assertEquals(Arrays.asList("Android Pay", "Cybersource"),
                data.get(2).getPaymentMethod());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/payment/get_payment_method_list", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getWalletTransactionListEndToEnd() {
        GetWalletTransactionListRequest req = GetWalletTransactionListRequest.builder()
                .pageNo(0L)
                .pageSize(20L)
                .createTimeFrom(1651680000L)
                .createTimeTo(1651939200L)
                .walletType("SHOPEE_WALLET")
                .transactionType("ESCROW_VERIFIED_ADD")
                .moneyFlow("")
                .transactionTabType("")
                .build();
        ShopeeApiResponse<GetWalletTransactionListResult> resp =
                api().getWalletTransactionList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetWalletTransactionListResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals(1, data.getTransactionList().size());
        GetWalletTransactionListResult.WalletTransactionEntry t =
                data.getTransactionList().get(0);
        assertEquals("COMPLETED", t.getStatus());
        assertEquals("ESCROW_VERIFIED_ADD", t.getTransactionType());
        assertEquals(Double.valueOf(57334.0), t.getAmount());
        assertEquals(Double.valueOf(100000.0), t.getCurrentBalance());
        assertEquals(Long.valueOf(1651849648L), t.getCreateTime());
        assertEquals("220415N6SB140P", t.getOrderSn());
        assertEquals("MONEY_IN", t.getMoneyFlow());
        assertEquals(1, t.getPayOrderList().size());
        assertEquals("shop-a", t.getPayOrderList().get(0).getShopName());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("page_no"));
        assertEquals("20", q.get("page_size"));
        assertEquals("1651680000", q.get("create_time_from"));
        assertEquals("1651939200", q.get("create_time_to"));
        assertEquals("SHOPEE_WALLET", q.get("wallet_type"));
        assertEquals("ESCROW_VERIFIED_ADD", q.get("transaction_type"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getPayoutInfoEndToEnd() {
        GetPayoutInfoRequest req = GetPayoutInfoRequest.builder()
                .payoutTimeFrom(1690848000L)
                .payoutTimeTo(1691971200L)
                .pageSize(10L)
                .cursor("")
                .build();
        ShopeeApiResponse<GetPayoutInfoResult> resp =
                api().getPayoutInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetPayoutInfoResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals("", data.getNextCursor());
        assertEquals(2, data.getPayoutList().size());
        GetPayoutInfoResult.PayoutEntry first = data.getPayoutList().get(0);
        assertEquals("SGD", first.getFromCurrency());
        assertEquals(Double.valueOf(1.0), first.getFromAmount());
        assertEquals(Long.valueOf(1691638015L), first.getPayoutTime());
        assertEquals("11796795500890875355", first.getEncryptedPayoutId());
        assertEquals(Double.valueOf(-594.78), data.getPayoutList().get(1).getPayoutAmount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1690848000", q.get("payout_time_from"));
        assertEquals("1691971200", q.get("payout_time_to"));
        assertEquals("10", q.get("page_size"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getBillingTransactionInfoEndToEnd() {
        GetBillingTransactionInfoRequest req = GetBillingTransactionInfoRequest.builder()
                .billingTransactionInfoType(1)
                .encryptedPayoutIds(Arrays.asList("10376329180766", "637926329180767"))
                .cursor("")
                .pageSize(100)
                .build();
        ShopeeApiResponse<GetBillingTransactionInfoResult> resp =
                api().getBillingTransactionInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBillingTransactionInfoResult data = resp.requireData();
        assertEquals(Boolean.FALSE, data.getMore());
        assertEquals("", data.getNextCursor());
        assertEquals(1, data.getTransactions().size());
        GetBillingTransactionInfoResult.TransactionEntry t = data.getTransactions().get(0);
        assertEquals(Double.valueOf(-594.78), t.getAmount());
        assertEquals("SGD", t.getCurrency());
        assertEquals("230712RFB30UES", t.getOrderSn());
        assertEquals("Refund Amount", t.getCostHeader());
        assertEquals("ORDER", t.getLevel());
        assertEquals("ADJUSTMENT", t.getBillingTransactionType());
        assertEquals("RELEASED", t.getBillingTransactionStatus());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("/api/v2/payment/get_billing_transaction_info", c.path);
        commonParams(splitQuery(c.query));
        assertTrue(c.body.contains("\"billing_transaction_info_type\":1"), c.body);
        assertTrue(c.body.contains("\"encrypted_payout_ids\":[\"10376329180766\","
                + "\"637926329180767\"]"), c.body);
        assertTrue(c.body.contains("\"page_size\":100"), c.body);
    }

    @Test
    void generateIncomeStatementEndToEnd() {
        GenerateIncomeStatementRequest req = GenerateIncomeStatementRequest.builder()
                .releaseTimeFrom(1751302800L)
                .releaseTimeTo(1753981199L)
                .statementType(1)
                .build();
        ShopeeApiResponse<IncomeFileIdResult> resp =
                api().generateIncomeStatement(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(123456789L), resp.requireData().getId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/payment/generate_income_statement", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1751302800", q.get("release_time_from"));
        assertEquals("1753981199", q.get("release_time_to"));
        assertEquals("1", q.get("statement_type"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getIncomeStatementEndToEnd() {
        GetIncomeStatementRequest req =
                GetIncomeStatementRequest.builder().incomeStatementId(123456L).build();
        ShopeeApiResponse<IncomeDocumentResult> resp =
                api().getIncomeStatement(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        IncomeDocumentResult data = resp.requireData();
        assertEquals(Long.valueOf(123456L), data.getId());
        assertEquals("weekly_report_20241111.pdf", data.getFileName());
        assertEquals(Integer.valueOf(1), data.getStatus());
        assertEquals(Long.valueOf(12345678987654L), data.getGeneratedTime());
        assertTrue(data.getFileLink().startsWith("https://seller.uat.shopee.sg/"));

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("123456", q.get("income_statement_id"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void generateIncomeReportEndToEnd() {
        GenerateIncomeReportRequest req = GenerateIncomeReportRequest.builder()
                .releaseTimeFrom(1234567890L)
                .releaseTimeTo(1234567990L)
                .build();
        ShopeeApiResponse<IncomeFileIdResult> resp =
                api().generateIncomeReport(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(987654321L), resp.requireData().getId());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/payment/generate_income_report", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1234567890", q.get("release_time_from"));
        assertEquals("1234567990", q.get("release_time_to"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getIncomeReportEndToEnd() {
        GetIncomeReportRequest req =
                GetIncomeReportRequest.builder().incomeReportId(987654321L).build();
        ShopeeApiResponse<IncomeDocumentResult> resp =
                api().getIncomeReport(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        IncomeDocumentResult data = resp.requireData();
        assertEquals(Long.valueOf(987654321L), data.getId());
        assertEquals("income_report_20241111.csv", data.getFileName());
        assertEquals(Integer.valueOf(2), data.getStatus());
        assertEquals("https://seller.uat.shopee.sg/report/987654321.csv", data.getFileLink());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("987654321", q.get("income_report_id"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getIncomeOverviewEndToEnd() {
        GetIncomeOverviewRequest req =
                GetIncomeOverviewRequest.builder().incomeStatus(1).build();
        ShopeeApiResponse<GetIncomeOverviewResult> resp =
                api().getIncomeOverview(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetIncomeOverviewResult data = resp.requireData();
        assertEquals("2024-11-11", data.getLatestPayoutDate());
        assertEquals(Double.valueOf(4010.0), data.getTotalIncome().getPendingAmount());
        assertEquals(Double.valueOf(1545.0), data.getTotalIncome().getReleasedAmount());
        assertNull(data.getTotalIncome().getToReleaseAmount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1", q.get("income_status"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void getIncomeDetailEndToEnd() {
        GetIncomeDetailRequest req = GetIncomeDetailRequest.builder()
                .dateFrom("2025-09-25")
                .dateTo("2025-09-30")
                .incomeStatus(1)
                .cursor("")
                .pageSize(30L)
                .build();
        ShopeeApiResponse<GetIncomeDetailResult> resp =
                api().getIncomeDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetIncomeDetailResult data = resp.requireData();
        assertEquals(2, data.getList().size());
        GetIncomeDetailResult.IncomeDetailEntry first = data.getList().get(0);
        assertEquals("251101MPY3RDD3", first.getOrderSn());
        assertEquals("Cash on Delivery", first.getPaymentMethod());
        assertEquals("IDR", first.getCurrency());
        assertEquals(Double.valueOf(19246.0), first.getReleasedAmount());
        assertEquals(Long.valueOf(1762532978L), first.getActualPayoutTime());
        assertEquals("Dana telah dilepaskan", first.getStatus());
        assertEquals("216223606250140", data.getNextPage().getCursor());
        assertEquals(Integer.valueOf(10), data.getNextPage().getPageSize());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/payment/get_income_detail", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2025-09-25", q.get("date_from"));
        assertEquals("2025-09-30", q.get("date_to"));
        assertEquals("1", q.get("income_status"));
        assertEquals("30", q.get("page_size"));
        assertTrue(c.body.isEmpty(), c.body);
    }

    // ------------------------------------------------------------------
    // request validation (unit)
    // ------------------------------------------------------------------

    @Test
    void getEscrowListRejectsOversizedPage() {
        assertThrows(IllegalArgumentException.class, () ->
                GetEscrowListRequest.builder()
                        .releaseTimeFrom(1651680000L)
                        .releaseTimeTo(1651939200L)
                        .pageSize(101L)
                        .pageNo(1L)
                        .build());
    }

    @Test
    void getEscrowDetailBatchRejectsTooManyOrders() {
        List<String> tooMany = new ArrayList<String>();
        for (int i = 0; i < 51; i++) {
            tooMany.add("ORD" + i);
        }
        assertThrows(IllegalArgumentException.class, () ->
                GetEscrowDetailBatchRequest.builder().orderSnList(tooMany).build());
    }

    @Test
    void setItemInstallmentStatusRejectsMissingAhoraFlag() {
        assertThrows(IllegalArgumentException.class, () ->
                SetItemInstallmentStatusRequest.builder()
                        .itemIdList(Arrays.asList(1L))
                        .tenureList(Arrays.asList(3, 6))
                        .build());
    }

    @Test
    void getItemInstallmentStatusRejectsTooManyItems() {
        List<Long> tooMany = new ArrayList<Long>();
        for (long i = 0; i < 101; i++) {
            tooMany.add(i);
        }
        assertThrows(IllegalArgumentException.class, () ->
                GetItemInstallmentStatusRequest.builder().itemIdList(tooMany).build());
    }

    @Test
    void getIncomeDetailRejectsMissingCursor() {
        assertThrows(IllegalArgumentException.class, () ->
                GetIncomeDetailRequest.builder()
                        .dateFrom("2025-09-25")
                        .dateTo("2025-09-30")
                        .incomeStatus(1)
                        .pageSize(30L)
                        .build());
    }

    @Test
    void setShopInstallmentStatusRejectsInvalidValue() {
        assertThrows(IllegalArgumentException.class, () ->
                SetShopInstallmentStatusRequest.builder().installmentStatus(5).build());
    }
}