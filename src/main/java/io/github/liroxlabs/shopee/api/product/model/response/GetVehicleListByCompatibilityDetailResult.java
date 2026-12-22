package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_vehicle_list_by_compatibility_detail}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVehicleListByCompatibilityDetailResult {

    private List<VehicleEntry> vehicleList;
}