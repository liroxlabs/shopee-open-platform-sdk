package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_all_vehicle_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAllVehicleListResult {

    private List<VehicleEntry> vehicleList;

    /** Whether the item list has more than one page. */
    private Boolean hasNextPage;

    /** Set to the next request offset when hasNextPage is true. */
    private Long nextOffset;
}