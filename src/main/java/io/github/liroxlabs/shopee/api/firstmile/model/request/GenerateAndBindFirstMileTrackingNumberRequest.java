package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.generate_and_bind_first_mile_tracking_number}:
 * generates a first-mile tracking number (courier delivery) and binds the
 * given orders to it in one call.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateAndBindFirstMileTrackingNumberRequest {

    /** The shipment method (courier_delivery only). Required. */
    private String shipmentMethod;

    /** The region to ship parcels from (cn). */
    private String region;

    /** The orders to bind (up to 50). Required. */
    private List<FirstMileOrderEntry> orderList;

    /** The courier delivery information. Required. */
    private CourierDeliveryInfoEntry courierDeliveryInfo;

    private GenerateAndBindFirstMileTrackingNumberRequest(Builder b) {
        this.shipmentMethod = b.shipmentMethod;
        this.region = b.region;
        this.orderList = b.orderList;
        this.courierDeliveryInfo = b.courierDeliveryInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("shipment_method", shipmentMethod);
        if (region != null) {
            m.put("region", region);
        }
        m.put("order_list", orderList);
        m.put("courier_delivery_info", courierDeliveryInfo);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shipmentMethod == null
                || !"courier_delivery".equalsIgnoreCase(shipmentMethod)) {
            throw new IllegalArgumentException(
                    "shipmentMethod must be courier_delivery: " + shipmentMethod);
        }
        FirstMileValidate.orderList("orderList", orderList);
        if (courierDeliveryInfo == null) {
            throw new IllegalArgumentException("courierDeliveryInfo is required");
        }
        courierDeliveryInfo.validate();
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String shipmentMethod;
        private String region;
        private List<FirstMileOrderEntry> orderList;
        private CourierDeliveryInfoEntry courierDeliveryInfo;

        public Builder shipmentMethod(String shipmentMethod) {
            this.shipmentMethod = shipmentMethod;
            return this;
        }

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public Builder orderList(List<FirstMileOrderEntry> orderList) {
            this.orderList = orderList;
            return this;
        }

        public Builder courierDeliveryInfo(CourierDeliveryInfoEntry courierDeliveryInfo) {
            this.courierDeliveryInfo = courierDeliveryInfo;
            return this;
        }

        public GenerateAndBindFirstMileTrackingNumberRequest build() {
            GenerateAndBindFirstMileTrackingNumberRequest request =
                    new GenerateAndBindFirstMileTrackingNumberRequest(this);
            request.validate();
            return request;
        }
    }

    /**
     * The {@code courier_delivery_info} object: the information needed to
     * generate the FM tracking number and bind the orders.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CourierDeliveryInfoEntry {

        /**
         * The address id (from v2.logistics.get_address_list,
         * address_type FIRST_MILE_PICKUP_ADDRESS). Required.
         */
        private Long addressId;

        /** The transit warehouse id (from get_transit_warehouse_list). Required. */
        private String warehouseId;

        /**
         * The logistics product id (1010003 = kuaidi100 to C, 1010004 =
         * kuaidi100 prepaid MP). Required.
         */
        private Long logisticsProductId;

        /**
         * The prepaid account id (from
         * v2.merchant.get_merchant_prepaid_account_list). Required.
         */
        private Long prepaidAccountId;

        /** The courier service id (from get_courier_delivery_channel_list). Required. */
        private String courierServiceId;

        public CourierDeliveryInfoEntry() {
        }

        public CourierDeliveryInfoEntry(Long addressId, String warehouseId,
                                        Long logisticsProductId, Long prepaidAccountId,
                                        String courierServiceId) {
            this.addressId = addressId;
            this.warehouseId = warehouseId;
            this.logisticsProductId = logisticsProductId;
            this.prepaidAccountId = prepaidAccountId;
            this.courierServiceId = courierServiceId;
        }

        public void validate() {
            if (addressId == null) {
                throw new IllegalArgumentException("courierDeliveryInfo.addressId is required");
            }
            if (warehouseId == null || warehouseId.isEmpty()) {
                throw new IllegalArgumentException(
                        "courierDeliveryInfo.warehouseId is required");
            }
            if (logisticsProductId == null) {
                throw new IllegalArgumentException(
                        "courierDeliveryInfo.logisticsProductId is required");
            }
            if (prepaidAccountId == null) {
                throw new IllegalArgumentException(
                        "courierDeliveryInfo.prepaidAccountId is required");
            }
            if (courierServiceId == null || courierServiceId.isEmpty()) {
                throw new IllegalArgumentException(
                        "courierDeliveryInfo.courierServiceId is required");
            }
        }
    }
}