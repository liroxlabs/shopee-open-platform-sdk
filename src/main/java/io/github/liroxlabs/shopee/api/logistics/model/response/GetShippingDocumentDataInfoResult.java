package io.github.liroxlabs.shopee.api.logistics.model.response;

import io.github.liroxlabs.shopee.api.logistics.model.common.RecipientAddressInfoResult;
import io.github.liroxlabs.shopee.api.logistics.model.common.ReturnSortCodeEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.SpxReceiveStationEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_shipping_document_data_info}
 * ({@code POST /api/v2/logistics/get_shipping_document_data_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShippingDocumentDataInfoResult {

    /** The queried recipient address field rendered as an image. */
    private RecipientAddressInfoResult recipientAddressInfo;

    /** The raw shipping document info (self-designed waybill). */
    private ShippingDocumentInfoEntry shippingDocumentInfo;

    /** One queried recipient address field. */

    /** The raw shipping document info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShippingDocumentInfoEntry {

        /** Whether the order was a COD order. */
        private Boolean cod;

        /** The COD amount. */
        private String codAmount;

        /** The order weight in grams. */
        private Integer orderWeight;

        /** The identity of the logistics channel. */
        private Integer logisticsChannelId;

        /** The logistics service provider. */
        private String shippingCarrier;

        /** Cross-border: code required at some sorting hubs. */
        private String serviceCode;

        /** Cross-border: name of the first-mile carrier. */
        private String firstMileName;

        /** Cross-border: name of the last-mile carrier. */
        private String lastMileName;

        /** Cross-border: whether the order contains goods to declare. */
        private Boolean goodsToDeclare;

        /** Cross-border: waybill printing string "S-region_code...". */
        private String laneCode;

        /** Cross-border: warehouse address (special shops). */
        private String warehouseAddress;

        /** Cross-border: warehouse id (special shops). */
        private String warehouseId;

        private SortCodeEntry recipientSortCode;

        private SortCodeEntry senderSortCode;

        /** The sort code for 3PL doing RTS. */
        private ReturnSortCodeEntry returnSortCode;

        /** TW sellers only: extra logistic info. */
        private ThirdPartyLogisticInfoEntry thirdPartyLogisticInfo;

        /** The tracking number assigned by the carrier. */
        private String trackingNumber;

        /** First-mile tracking number for cross-border BR sellers. */
        private String shopeeTrackingNumber;

        /** Last-mile tracking number (cross-border BR sellers). */
        private String lastMileTrackingNumber;

        /** The name of the pickup hub. */
        private String pickupHub;

        /** The name of the delivery hub. */
        private String deliveryHub;

        /** The zone name. */
        private String deliverArea;

        /** The ec order name. */
        private String ecOrderNo;

        /** The date the shipment order was created. */
        private String createDateYmdSl;

        /** The name of the manufacturer. */
        private String manufacturersName;

        /** The website of the manufacturer. */
        private String manufacturersWebsite;

        /** 0 = non-dangerous good, 1 = dangerous good. */
        private Integer isLmDgBool;

        /** 0 = not configured, 1 = residential, 2 = office. */
        private Integer preferredDeliveryOption;

        /** The sub-district of the recipient's address. */
        private String spxSubDistrict;

        private SpxReceiveStationEntry spxReceiveStation;

        /** The zone of the order. */
        private String zone;

        /** The delivery sub zone. */
        private String zoneCode;

        /** The distribution center code. */
        private String destinationBaseCode;

        /** Last 3 digits of the buyer phone (non-TW local sellers). */
        private String lastThirdDigitsBuyerPhone;

        /** Locker sizing for self-collection locker channels. */
        private String parcelSize;

        /** Whether the buyer selected "scan on delivery". */
        private Boolean sod;

        /** Buyer's CPF number (Brazil orders). */
        private String buyerCpfId;

        /** ID/VN shops: whether the parcel is eligible for RoS. */
        private Integer mutualCheck;

        /** Probability of successful Friday delivery: L/M/H. */
        private String delyFriLabel;

        /** Probability of successful Saturday delivery: L/M/H. */
        private String delySatLabel;

        /** Probability of successful Sunday delivery: L/M/H. */
        private String delySunLabel;

        /** Driver parcel identification (ID/TH instant orders). */
        private String pickupCode;

        /** [TW 30029] Sorting group of the package. */
        private String sortingGroup;

        /** [TW 30029] Unpackaged SKU id. */
        private String unpackagedSkuId;

        /** [TW 30029] QR code source for the shipping document. */
        private String unpackagedSkuIdQrcode;

        /** Whether the order needs special high-value handling. */
        private Boolean highValue;

        /** BR/ID/VN/PH: dangerous goods specific type. */
        private Integer dgSpecificType;

        /** 3PL parcel routing id. */
        private String hotspotId;

        /** Weekend 1 (e.g. Saturday) delivery success label: L/M/H. */
        private String weekend1DeliverySuccessLabel;

        /** Weekend 2 (e.g. Sunday) delivery success label: L/M/H. */
        private String weekend2DeliverySuccessLabel;

        /** One-level sort codes of recipient/sender. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class SortCodeEntry {

            private String firstRecipientSortCode;

            private String secondRecipientSortCode;

            private String thirdRecipientSortCode;
        }

        /** The RTS sort code. */

        /** The SPX receive station. */

        /** TW sellers only: extended logistic info. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ThirdPartyLogisticInfoEntry {

            private String serviceDescription;

            private String barcode;

            private String purchaseTime;

            private String returnTime;

            private String manufacturersName;

            private String manufacturersWebsite;

            private String recipientArea;

            private String routeStep;

            private String suda5Code;

            private String largeLogisticsId;

            private String parentId;

            private String returnCycle;

            private String returnMode;

            private String prompt;

            private String orderSn;

            private String qrcode;

            private String ecSupplierName;

            private String ecBarCode16;

            private String equipmentId;

            private String eshopId;

            private String ecBarCode9;

            private String pelicanTrackingNo;

            private String printDate;

            private String pzip;

            private String pzipC;

            private String deliverAreaTxt;

            private String deliverDateYmd;

            private String sdDriverCode;

            private String mdDriverCode;

            private String putorderStackzoneCode;

            private String customerCode;

            private String deliverRouter;

            private String storeType;

            private String pickRouter;

            private String barcodeDc;

            private String ecOrderNumber;

            private String barcodePr;

            private String firstPickBarcode;

            private String secondPickBarcode;

            private String isCodBool;

            private String receiverName;

            private String rcvStoreName;

            private String branchCode;

            private String branchName;

            private String lastThirdDigitsRecipientPhone;

            private String lastThirdDigitsSenderPhone;

            private String barcodeNo1;

            private String barcodeNo2;

            private String printDatetime;

            private String okMidType;

            private String okAisleNo;

            private String okGridNo;

            private String okTrackingNumber;

            private String barcodeNo3;

            private String shipType;

            private String area;

            private String barcodeNo4;

            private String barcodeNo5;

            /** [TW local orders] Last 3 digits of the buyer phone. */
            private String twLastThreeDigitsBuyerPhone;

            /** [TW 30005] 7-ELEVEN store name. */
            private String twStoreName;

            /** [TW 30005] 7-ELEVEN store number. */
            private String twStoreNumber;

            /** [TW 30017] Buyer preferred delivery time. */
            private BuyerPreferDeliveryTimeEntry buyerPreferDeliveryTime;

            /** [TW 30017] Buyer preferred delivery time slot. */
            @Getter
            @Setter
            @ToString
            @EqualsAndHashCode
            public static class BuyerPreferDeliveryTimeEntry {

                private String slotId;

                private String startTime;

                private String endTime;

                private String description;
            }
        }
    }
}
