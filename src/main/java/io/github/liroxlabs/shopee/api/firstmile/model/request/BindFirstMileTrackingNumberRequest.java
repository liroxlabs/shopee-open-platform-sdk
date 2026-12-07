package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.bind_first_mile_tracking_number}: binds
 * orders to an existing first-mile tracking number (pickup / dropoff /
 * self_deliver).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BindFirstMileTrackingNumberRequest {

    /** Available shipment methods. */
    public static final String[] SHIPMENT_METHODS = { "pickup", "dropoff", "self_deliver" };

    /** Available regions. */
    public static final String[] REGIONS = { "cn", "kr" };

    /** The first-mile tracking number to bind the orders to. Required. */
    private String firstMileTrackingNumber;

    /** The shipment method (pickup / dropoff / self_deliver). Required. */
    private String shipmentMethod;

    /** The region to ship parcels from (cn / kr). Required. */
    private String region;

    /** The first-mile logistics channel id (from get_channel_list). Required. */
    private Integer logisticsChannelId;

    /** The volume of the parcel. */
    private Double volume;

    /** The weight of the parcel. */
    private Double weight;

    /** The width of the parcel. */
    private Double width;

    /** The length of the parcel. */
    private Double length;

    /** The height of the parcel. */
    private Double height;

    /** The orders to bind (up to 50). Required. */
    private List<FirstMileOrderEntry> orderList;

    /** The transit warehouse id (from get_transit_warehouse_list). */
    private String warehouseId;

    /** The warehouse type (0 = normal, 1 = vendor). */
    private Integer warehouseType;

    private BindFirstMileTrackingNumberRequest(Builder b) {
        this.firstMileTrackingNumber = b.firstMileTrackingNumber;
        this.shipmentMethod = b.shipmentMethod;
        this.region = b.region;
        this.logisticsChannelId = b.logisticsChannelId;
        this.volume = b.volume;
        this.weight = b.weight;
        this.width = b.width;
        this.length = b.length;
        this.height = b.height;
        this.orderList = b.orderList;
        this.warehouseId = b.warehouseId;
        this.warehouseType = b.warehouseType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("first_mile_tracking_number", firstMileTrackingNumber);
        m.put("shipment_method", shipmentMethod);
        m.put("region", region);
        m.put("logistics_channel_id", logisticsChannelId);
        if (volume != null) {
            m.put("volume", volume);
        }
        if (weight != null) {
            m.put("weight", weight);
        }
        if (width != null) {
            m.put("width", width);
        }
        if (length != null) {
            m.put("length", length);
        }
        if (height != null) {
            m.put("height", height);
        }
        m.put("order_list", orderList);
        if (warehouseId != null) {
            m.put("warehouse_id", warehouseId);
        }
        if (warehouseType != null) {
            m.put("warehouse_type", warehouseType);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (firstMileTrackingNumber == null || firstMileTrackingNumber.isEmpty()) {
            throw new IllegalArgumentException("firstMileTrackingNumber is required");
        }
        if (shipmentMethod == null) {
            throw new IllegalArgumentException("shipmentMethod is required (pickup/dropoff/self_deliver)");
        }
        boolean known = false;
        for (String sm : SHIPMENT_METHODS) {
            if (sm.equalsIgnoreCase(shipmentMethod)) {
                known = true;
                break;
            }
        }
        if (!known) {
            throw new IllegalArgumentException("shipmentMethod is invalid: " + shipmentMethod);
        }
        if (region == null) {
            throw new IllegalArgumentException("region is required (cn/kr)");
        }
        boolean knownRegion = false;
        for (String r : REGIONS) {
            if (r.equalsIgnoreCase(region)) {
                knownRegion = true;
                break;
            }
        }
        if (!knownRegion) {
            throw new IllegalArgumentException("region must be cn or kr: " + region);
        }
        if (logisticsChannelId == null) {
            throw new IllegalArgumentException("logisticsChannelId is required");
        }
        FirstMileValidate.orderList("orderList", orderList);
        if (warehouseType != null && warehouseType != 0 && warehouseType != 1) {
            throw new IllegalArgumentException("warehouseType must be 0 or 1: " + warehouseType);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String firstMileTrackingNumber;
        private String shipmentMethod;
        private String region;
        private Integer logisticsChannelId;
        private Double volume;
        private Double weight;
        private Double width;
        private Double length;
        private Double height;
        private List<FirstMileOrderEntry> orderList;
        private String warehouseId;
        private Integer warehouseType;

        public Builder firstMileTrackingNumber(String firstMileTrackingNumber) {
            this.firstMileTrackingNumber = firstMileTrackingNumber;
            return this;
        }

        public Builder shipmentMethod(String shipmentMethod) {
            this.shipmentMethod = shipmentMethod;
            return this;
        }

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public Builder logisticsChannelId(Integer logisticsChannelId) {
            this.logisticsChannelId = logisticsChannelId;
            return this;
        }

        public Builder volume(Double volume) {
            this.volume = volume;
            return this;
        }

        public Builder weight(Double weight) {
            this.weight = weight;
            return this;
        }

        public Builder width(Double width) {
            this.width = width;
            return this;
        }

        public Builder length(Double length) {
            this.length = length;
            return this;
        }

        public Builder height(Double height) {
            this.height = height;
            return this;
        }

        public Builder orderList(List<FirstMileOrderEntry> orderList) {
            this.orderList = orderList;
            return this;
        }

        public Builder warehouseId(String warehouseId) {
            this.warehouseId = warehouseId;
            return this;
        }

        public Builder warehouseType(Integer warehouseType) {
            this.warehouseType = warehouseType;
            return this;
        }

        public BindFirstMileTrackingNumberRequest build() {
            BindFirstMileTrackingNumberRequest request =
                    new BindFirstMileTrackingNumberRequest(this);
            request.validate();
            return request;
        }
    }
}