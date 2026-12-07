package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.get_shipment_list} (the {@code response} object).
 * Cursor-based pagination: when {@code more} is true, pass
 * {@code nextCursor} as {@code cursor} in the next call.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShipmentListResult {

    /** Whether there are more orders beyond this page. */
    private boolean more;

    /** Cursor for the next page (empty when no more pages). */
    private String nextCursor;

    /** Orders of this page (status READY_TO_SHIP or RETRY_SHIP). */
    private List<ShipmentOrder> orderList;

    /** One order entry of the shipment list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShipmentOrder {

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** The package number of the order (present in the official sample). */
        private String packageNumber;
    }
}