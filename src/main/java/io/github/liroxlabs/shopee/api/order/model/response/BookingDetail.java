package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.order.enums.BookingStatus;

/**
 * One booking of {@code v2.order.get_booking_detail}.
 *
 * <p>Fields marked "return by default" are always present; the rest are only
 * returned when requested via {@code response_optional_fields}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BookingDetail {

    /** Return by default. Shopee's unique identifier for the booking. */
    private String bookingSn;

    /** Shopee's unique identifier for the order (only when booking_status is MATCHED). */
    private String orderSn;

    /** Return by default. Two-digit code of the region where the booking was made. */
    private String region;

    /** Return by default. READY_TO_SHIP / PROCESSED / SHIPPED / CANCELLED / MATCHED. */
    private BookingStatus bookingStatus;

    /** MATCH_PENDING / MATCH_SUCCESSFUL / MATCH_FAILED. */
    private String matchStatus;

    /** The logistics service provider that will deliver the booking. */
    private String shippingCarrier;

    /** Return by default. Booking creation time (unix seconds). */
    private Long createTime;

    /** Return by default. Last time a value of the booking changed (unix seconds). */
    private Long updateTime;

    /** Return by default. The deadline to ship out the parcel (unix seconds). */
    private Long shipByDate;

    /** Detailed breakdown of the recipient address. */
    private RecipientAddress recipientAddress;

    /** The detailed breakdown of the items of this booking. */
    private List<BookingItem> itemList;

    /** Indonesia bookings only: name of the dropshipper. */
    private String dropshipper;

    /** Indonesia bookings only: phone number of the dropshipper (could be empty). */
    private String dropshipperPhone;

    /** buyer / seller / system / Ops. */
    private String cancelBy;

    /** Reason for buyer, seller and system cancellation. */
    private String cancelReason;

    /** fulfilled_by_shopee / fulfilled_by_cb_seller / fulfilled_by_local_seller. */
    private String fulfillmentFlag;

    /** Time when pickup is done (unix seconds). */
    private Long pickupDoneTime;

    // ------------------------------------------------------------------
    // nested types
    // ------------------------------------------------------------------

    /** One item of the booking. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BookingItem {

        /** Shopee's unique identifier for the item. */
        private Long itemId;

        /** The name of the item. */
        private String itemName;

        /** The item SKU (parent SKU). */
        private String itemSku;

        /** ID of the model that belongs to the item. */
        private Long modelId;

        /** Name of the model. */
        private String modelName;

        /** The model SKU. */
        private String modelSku;

        /** The number of identical items from one listing/item in the same booking. */
        private Long modelQuantityPurchased;

        /** The weight of the item. */
        private Double weight;

        /** Fulfilment warehouse id(s) of the item (multi-warehouse sellers). */
        private String productLocationId;

        /** Image info of the product. */
        private ImageInfo imageInfo;
    }
}