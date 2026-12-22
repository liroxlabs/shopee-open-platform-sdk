package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.get_detail}: the detail of one
 * first-mile tracking number (orders paged by cursor).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetDetailResult {

    /** The identity of the first-mile logistics channel. */
    private Integer logisticsChannelId;

    /** The first-mile tracking number. */
    private String firstMileTrackingNumber;

    /** The shipment method (pickup / dropoff / self_deliver). */
    private String shipmentMethod;

    /**
     * The logistics status of the bound orders (NOT_AVAILABLE, INIT,
     * ORDER_CREATED, PICKED_UP, DELIVERED, ...).
     */
    private String status;

    /** The declare date (YYYY-MM-DD). */
    private String declareDate;

    /** Whether more orders exist beyond this page. */
    private Boolean more;

    /** The cursor for the next page when {@link #more} is true. */
    private String nextCursor;

    /** The orders of the current page. */
    private List<FirstMileDetailOrderEntry> orderList;

}