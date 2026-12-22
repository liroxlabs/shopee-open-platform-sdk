package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.get_transit_warehouse_list}: the transit
 * warehouses of a region / shipment method.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTransitWarehouseListRequest {

    /** Available shipment methods. */
    public static final String[] SHIPMENT_METHODS = {
            "pickup", "dropoff", "self_deliver", "courier_delivery"
    };

    /** The region to ship parcels from (cn). */
    private String region;

    /** The shipment method (pickup / dropoff / self_deliver / courier_delivery). */
    private String shipmentMethod;

    private GetTransitWarehouseListRequest(String region, String shipmentMethod) {
        this.region = region;
        this.shipmentMethod = shipmentMethod;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (region != null) {
            m.put("region", region);
        }
        if (shipmentMethod != null) {
            m.put("shipment_method", shipmentMethod);
        }
        return m;
    }

    /** @throws IllegalArgumentException when the region is invalid */
    public void validate() {
        if (region == null || region.isEmpty()) {
            throw new IllegalArgumentException("region is required (cn)");
        }
        if (shipmentMethod != null && !shipmentMethod.isEmpty()) {
            boolean known = false;
            for (String sm : SHIPMENT_METHODS) {
                if (sm.equalsIgnoreCase(shipmentMethod)) {
                    known = true;
                    break;
                }
            }
            if (!known) {
                throw new IllegalArgumentException(
                        "shipmentMethod must be one of pickup/dropoff/self_deliver/"
                                + "courier_delivery: " + shipmentMethod);
            }
        }
    }
}