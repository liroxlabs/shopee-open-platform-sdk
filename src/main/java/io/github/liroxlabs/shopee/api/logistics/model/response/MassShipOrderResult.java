package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.mass_ship_order}
 * ({@code POST /api/v2/logistics/mass_ship_order}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MassShipOrderResult {

    /** The packages shipped successfully. */
    private List<PackageSuccessEntry> successList;

    /** The packages that failed to ship, with reasons. */
    private List<FailEntry> failList;
}