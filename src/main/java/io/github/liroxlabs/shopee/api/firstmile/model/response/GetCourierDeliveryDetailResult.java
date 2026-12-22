package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.first_mile.get_courier_delivery_detail}: the detail
 * of one courier delivery binding id (orders paged by cursor).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryDetailResult {

    /** The binding id. */
    private String bindingId;

    /** The first-mile tracking number of this binding. */
    private String firstMileTrackingNumber;

    /**
     * The logistics status of the first-mile tracking number
     * (CANCELED, CANCELING, DELIVERED, ...).
     */
    private String status;

    /** The declared delivery date. */
    private String declareDate;

    /** Whether more entries exist beyond this page. */
    private Boolean more;

    /** The cursor for the next page when {@link #more} is true. */
    private String nextCursor;

    /** The orders of the current page. */
    private List<FirstMileDetailOrderEntry> orderList;

}