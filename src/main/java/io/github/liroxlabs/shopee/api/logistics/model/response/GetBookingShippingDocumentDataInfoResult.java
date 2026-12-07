package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.logistics.model.common.RecipientAddressInfoResult;
import io.github.liroxlabs.shopee.api.logistics.model.common.ReturnSortCodeEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.SpxReceiveStationEntry;

/**
 * Result of {@code v2.logistics.get_booking_shipping_document_data_info}
 * ({@code POST /api/v2/logistics/get_booking_shipping_document_data_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBookingShippingDocumentDataInfoResult {

    /** The queried recipient address field rendered as an image. */
    private RecipientAddressInfoResult recipientAddressInfo;

    /** The raw shipping document info of the booking. */
    private BookingShippingDocumentInfoEntry shippingDocumentInfo;

    /** One queried recipient address field. */

    /** The raw shipping document info of the booking. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BookingShippingDocumentInfoEntry {

        /** The booking weight in grams. */
        private Long bookingWeight;

        /** The identity of the logistics channel. */
        private Long logisticsChannelId;

        /** The logistics service provider of the booking. */
        private String shippingCarrier;

        /** The sort code of the recipient. */
        private RecipientSortCodeEntry recipientSortCode;

        /** The sort code of the sender. */
        private SenderSortCodeEntry senderSortCode;

        /** The sort code for 3PL doing RTS. */
        private ReturnSortCodeEntry returnSortCode;

        /** The tracking number assigned by the carrier. */
        private String trackingNumber;

        /** The name of the pickup hub. */
        private String pickupHub;

        /** The name of the delivery hub. */
        private String deliveryHub;

        /** The zone name. */
        private String deliverArea;

        /** The name of the EC booking. */
        private String ecBookingNo;

        /** The date the shipment booking was created. */
        private String createDateYmdSl;

        /** The name of the manufacturer. */
        private String manufacturersName;

        /** The website of the manufacturer. */
        private String manufacturersWebsite;

        /** 0 = non-dangerous good, 1 = dangerous good. */
        private Long isLmDgBool;

        /** The sub-district of the recipient's address. */
        private String spxSubDistrict;

        /** The SPX receive station. */
        private SpxReceiveStationEntry spxReceiveStation;

        /** The zone of the booking. */
        private String zone;

        /** The delivery sub zone. */
        private String zoneCode;

        /** The distribution center code. */
        private String destinationBaseCode;

        /** Dangerous goods specific type (BR/ID/VN/PH). */
        private Integer dgSpecificType;

        /** The recipient sort code. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class RecipientSortCodeEntry {

            private String firstRecipientSortCode;

            private String secondRecipientSortCode;

            private String thirdRecipientSortCode;
        }

        /** The sender sort code. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class SenderSortCodeEntry {

            private String firstSenderSortCode;

            private String secondSenderSortCode;

            private String thirdSenderSortCode;
        }

        /** The RTS sort code. */

        /** The SPX receive station. */
    }
}
