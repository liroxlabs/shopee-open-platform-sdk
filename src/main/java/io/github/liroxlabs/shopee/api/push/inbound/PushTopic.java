package io.github.liroxlabs.shopee.api.push.inbound;

import io.github.liroxlabs.shopee.api.push.inbound.payload.BrandRegisterResultPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.BookingShippingDocumentStatusPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.BookingStatusPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.BookingTrackingnoPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.CourierDeliveryBindingStatusPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.FbsBrBlockShopPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.FbsBrBlockSkuPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.FbsBrInvoiceErrorPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.FbsBrInvoiceIssuedPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.FbsSellableStockPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.InboundStatusPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ItemPriceUpdatePushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ItemPromotionPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ItemScheduledPublishFailedPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.OrderStatusPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.OrderTrackingnoPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.PackageFulfillmentStatusPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.PackageInfoPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.PromotionUpdatePushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.PurchaseOrderPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ReturnUpdatesPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ReservedStockChangePushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ShopeeUpdatesPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ShippingDocumentStatusPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ShopAuthorizationCanceledPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ShopAuthorizationPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ShopPenaltyUpdatePushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.SupplierCreateProductPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.SupplierProuductReviewResultPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.V2SspUpdatePushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.VideoUploadPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.VideoUploadResultPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.ViolationItemPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.WebchatPushData;
import io.github.liroxlabs.shopee.api.push.inbound.payload.OpenApiAuthorizationExpiryPushData;

import java.util.HashMap;
import java.util.Map;

/**
 * The 35 inbound push topics ("push mechanisms") supported by the
 * {@link PushReceiver}, covering all 8 categories listed at
 * <a href="https://open.shopee.com/documents/api-overview#push">open.shopee.com</a>.
 *
 * <p>Each constant carries:
 * <ul>
 *   <li>{@link #getName()} — the exact topic name used in the platform docs
 *       (note the platform's own casing/typo in {@code purchase_order_Push}
 *       and {@code supplier_prouduct_review_result_push});</li>
 *   <li>{@link #getCode()} — the {@code code} field of the push envelope, i.e.
 *       the mechanism {@code push_code} from each topic's Basics table.
 *       This is NOT the same number as the
 *       {@code /push-mechanism/<id>} page id; the mapping is fixed per topic;</li>
 *   <li>{@link #getCategory()} — the push category name;</li>
 *   <li>{@link #getDataClass()} — the strongly typed payload class bound to the
 *       {@code data} node of the envelope.</li>
 * </ul>
 *
 * <p>Topic names, codes, categories and payload fields were captured from the
 * per-topic push-mechanism documentation (see {@code docs/api-docs/push/}).
 */
public enum PushTopic {

    // ---- Shopee Push (category_id 1003) ----

    /** {@code shop_authorization_push} — a shop/merchant/user authorised the app. */
    SHOP_AUTHORIZATION("shop_authorization_push", 1, "Shopee Push", ShopAuthorizationPushData.class),

    /** {@code shop_authorization_canceled_push} — an authorisation was cancelled. */
    SHOP_AUTHORIZATION_CANCELED("shop_authorization_canceled_push", 2, "Shopee Push",
            ShopAuthorizationCanceledPushData.class),

    /** {@code shopee_updates} — platform announcements / actions. */
    SHOPEE_UPDATES("shopee_updates", 5, "Shopee Push", ShopeeUpdatesPushData.class),

    /** {@code open_api_authorization_expiry} — credentials expiring soon (paged). */
    OPEN_API_AUTHORIZATION_EXPIRY("open_api_authorization_expiry", 12, "Shopee Push",
            OpenApiAuthorizationExpiryPushData.class),

    /** {@code shop_penalty_update_push} — penalty points / tier changes. */
    SHOP_PENALTY_UPDATE("shop_penalty_update_push", 28, "Shopee Push", ShopPenaltyUpdatePushData.class),

    /** {@code video_upload_result_push} — final result of a shop video upload. */
    VIDEO_UPLOAD_RESULT("video_upload_result_push", 38, "Shopee Push", VideoUploadResultPushData.class),

    // ---- Order Push (category_id 1001) ----

    /** {@code order_status_push} — order status changed. */
    ORDER_STATUS("order_status_push", 3, "Order Push", OrderStatusPushData.class),

    /** {@code order_trackingno_push} — tracking number assigned to a package. */
    ORDER_TRACKINGNO("order_trackingno_push", 4, "Order Push", OrderTrackingnoPushData.class),

    /** {@code shipping_document_status_push} — shipping document status changed. */
    SHIPPING_DOCUMENT_STATUS("shipping_document_status_push", 15, "Order Push",
            ShippingDocumentStatusPushData.class),

    /** {@code booking_status_push} — booking status changed. */
    BOOKING_STATUS("booking_status_push", 23, "Order Push", BookingStatusPushData.class),

    /** {@code booking_trackingno_push} — tracking number assigned to a booking. */
    BOOKING_TRACKINGNO("booking_trackingno_push", 24, "Order Push", BookingTrackingnoPushData.class),

    /** {@code booking_shipping_document_status_push} — booking shipping document status changed. */
    BOOKING_SHIPPING_DOCUMENT_STATUS("booking_shipping_document_status_push", 25, "Order Push",
            BookingShippingDocumentStatusPushData.class),

    /** {@code package_fulfillment_status_push} — package fulfilment status changed. */
    PACKAGE_FULFILLMENT_STATUS("package_fulfillment_status_push", 30, "Order Push",
            PackageFulfillmentStatusPushData.class),

    /** {@code courier_delivery_binding_status_push} — courier binding status changed. */
    COURIER_DELIVERY_BINDING_STATUS("courier_delivery_binding_status_push", 37, "Order Push",
            CourierDeliveryBindingStatusPushData.class),

    /** {@code package_info_push} — package fields changed (old/new snapshot). */
    PACKAGE_INFO("package_info_push", 47, "Order Push", PackageInfoPushData.class),

    // ---- Return Push (category_id 2078) ----

    /** {@code return_updates_push} — return / reverse-logistics fields changed. */
    RETURN_UPDATES("return_updates_push", 29, "Return Push", ReturnUpdatesPushData.class),

    // ---- Marketing Push (category_id 1002) ----

    /** {@code item_promotion_push} — item promotion state changed. */
    ITEM_PROMOTION("item_promotion_push", 7, "Marketing Push", ItemPromotionPushData.class),

    /** {@code promotion_update_push} — promotion detail changed. */
    PROMOTION_UPDATE("promotion_update_push", 9, "Marketing Push", PromotionUpdatePushData.class),

    // ---- Product Push (category_id 1000) ----

    /** {@code reserved_stock_change_push} — promotion reserved stock changed. */
    RESERVED_STOCK_CHANGE("reserved_stock_change_push", 8, "Product Push",
            ReservedStockChangePushData.class),

    /** {@code video_upload_push} — shop video upload progress. */
    VIDEO_UPLOAD("video_upload_push", 11, "Product Push", VideoUploadPushData.class),

    /** {@code brand_register_result} — brand registration result. */
    BRAND_REGISTER_RESULT("brand_register_result", 13, "Product Push", BrandRegisterResultPushData.class),

    /** {@code violation_item_push} — item violation / deboost details. */
    VIOLATION_ITEM("violation_item_push", 16, "Product Push", ViolationItemPushData.class),

    /** {@code item_price_update_push} — item price fields changed. */
    ITEM_PRICE_UPDATE("item_price_update_push", 22, "Product Push", ItemPriceUpdatePushData.class),

    /** {@code item_scheduled_publish_failed_push} — scheduled publish failed. */
    ITEM_SCHEDULED_PUBLISH_FAILED("item_scheduled_publish_failed_push", 27, "Product Push",
            ItemScheduledPublishFailedPushData.class),

    /** {@code v2.ssp_update_push} — supplier stock plan (SSP) updates. */
    SSP_UPDATE("v2.ssp_update_push", 48, "Product Push", V2SspUpdatePushData.class),

    // ---- Webchat Push (category_id 1004) ----

    /** {@code webchat_push} — webchat message events. */
    WEBCHAT("webchat_push", 10, "Webchat Push", WebchatPushData.class),

    // ---- Consignment Service Push (category_id 2063) ----

    /** {@code supplier_create_product_push} — supplier created a consignment product. */
    SUPPLIER_CREATE_PRODUCT("supplier_create_product_push", 18, "Consignment Service Push",
            SupplierCreateProductPushData.class),

    /** {@code supplier_prouduct_review_result_push} — consignment product review result. */
    SUPPLIER_PRODUCT_REVIEW_RESULT("supplier_prouduct_review_result_push", 19, "Consignment Service Push",
            SupplierProuductReviewResultPushData.class),

    /** {@code purchase_order_Push} (platform's exact spelling) — purchase order updates. */
    PURCHASE_ORDER("purchase_order_Push", 20, "Consignment Service Push", PurchaseOrderPushData.class),

    /** {@code inbound_status_push} — consignment inbound status changed. */
    INBOUND_STATUS("inbound_status_push", 21, "Consignment Service Push", InboundStatusPushData.class),

    // ---- Fulfillment by Shopee Push (category_id 2085) ----

    /** {@code fbs_br_invoice_issued_push} — FBS BR invoice issued. */
    FBS_BR_INVOICE_ISSUED("fbs_br_invoice_issued_push", 31, "Fulfillment by Shopee Push",
            FbsBrInvoiceIssuedPushData.class),

    /** {@code fbs_br_invoice_error_push} — FBS BR invoice error details. */
    FBS_BR_INVOICE_ERROR("fbs_br_invoice_error_push", 33, "Fulfillment by Shopee Push",
            FbsBrInvoiceErrorPushData.class),

    /** {@code fbs_br_block_shop_push} — FBS BR shop blocked. */
    FBS_BR_BLOCK_SHOP("fbs_br_block_shop_push", 34, "Fulfillment by Shopee Push", FbsBrBlockShopPushData.class),

    /** {@code fbs_br_block_sku_push} — FBS BR SKU blocked. */
    FBS_BR_BLOCK_SKU("fbs_br_block_sku_push", 35, "Fulfillment by Shopee Push", FbsBrBlockSkuPushData.class),

    /** {@code fbs_sellable_stock} — FBS sellable stock changed. */
    FBS_SELLABLE_STOCK("fbs_sellable_stock", 36, "Fulfillment by Shopee Push", FbsSellableStockPushData.class);

    private final String name;
    private final int code;
    private final String category;
    private final Class<?> dataClass;

    PushTopic(String name, int code, String category, Class<?> dataClass) {
        this.name = name;
        this.code = code;
        this.category = category;
        this.dataClass = dataClass;
    }

    /** The exact topic name as used in the platform documentation. */
    public String getName() {
        return name;
    }

    /** The {@code code} envelope field that identifies this mechanism. */
    public int getCode() {
        return code;
    }

    /** The push category name (e.g. "Order Push"). */
    public String getCategory() {
        return category;
    }

    /** The strongly typed class bound to the {@code data} node. */
    public Class<?> getDataClass() {
        return dataClass;
    }

    private static final Map<Integer, PushTopic> BY_CODE = new HashMap<Integer, PushTopic>();

    static {
        for (PushTopic topic : values()) {
            BY_CODE.put(topic.code, topic);
        }
    }

    /**
     * Look up a topic by its envelope {@code code}.
     *
     * @param code the envelope {@code code} field, may be null
     * @return the matching topic, or null when the code is not a known mechanism
     */
    public static PushTopic fromCode(Integer code) {
        return code == null ? null : BY_CODE.get(code);
    }
}