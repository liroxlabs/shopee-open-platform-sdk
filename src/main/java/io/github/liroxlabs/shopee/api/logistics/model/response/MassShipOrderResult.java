package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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