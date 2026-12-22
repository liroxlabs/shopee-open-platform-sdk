package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.bind_first_mile_tracking_number}: binds
 * orders to an existing first-mile tracking number (pickup / dropoff /
 * self_deliver).
 */
@Builder(builderClassName = "Builder")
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

    private BindFirstMileTrackingNumberRequest(
            String firstMileTrackingNumber,
            String shipmentMethod,
            String region,
            Integer logisticsChannelId,
            Double volume,
            Double weight,
            Double width,
            Double length,
            Double height,
            List<FirstMileOrderEntry> orderList,
            String warehouseId,
            Integer warehouseType) {
        this.firstMileTrackingNumber = firstMileTrackingNumber;
        this.shipmentMethod = shipmentMethod;
        this.region = region;
        this.logisticsChannelId = logisticsChannelId;
        this.volume = volume;
        this.weight = weight;
        this.width = width;
        this.length = length;
        this.height = height;
        this.orderList = orderList;
        this.warehouseId = warehouseId;
        this.warehouseType = warehouseType;
        validate();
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
}