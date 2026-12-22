package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.batch_ship_order}
 * ({@code POST /api/v2/logistics/batch_ship_order}).
 *
 * <p>{@code pickup} / {@code dropoff} / {@code nonIntegrated} are only
 * required when the order's {@code info_needed} (from
 * get_shipping_parameter) contains the matching type.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchShipOrderRequest {

    private static final int MAX_ORDERS = 150;

    /** The list of orders to ship (limit 150). */
    private List<BatchOrderEntry> orderList;

    /** The pickup info (only for pickup orders). */
    private PickupShippingInfo pickup;

    /** The dropoff info (only for dropoff orders). */
    private DropoffShippingInfo dropoff;

    /** The non-integrated info (only for non-integrated orders). */
    private NonIntegratedShippingInfo nonIntegrated;

    private BatchShipOrderRequest(
            List<BatchOrderEntry> orderList,
            PickupShippingInfo pickup,
            DropoffShippingInfo dropoff,
            NonIntegratedShippingInfo nonIntegrated) {
        this.orderList = orderList;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.nonIntegrated = nonIntegrated;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the order list is invalid
     */
    public void validate() {
        if (orderList == null || orderList.isEmpty() || orderList.size() > MAX_ORDERS) {
            throw new IllegalArgumentException("orderList must contain 1-150 orders");
        }
        for (BatchOrderEntry e : orderList) {
            if (e == null || e.getOrderSn() == null || e.getOrderSn().isEmpty()
                    || e.getPackageNumber() == null) {
                throw new IllegalArgumentException("orderList[].orderSn and packageNumber are required");
            }
        }
    }

    /** One order of the batch. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BatchOrderEntry {

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /**
         * Shopee's unique identifier for the package under the order. Do
         * not fill an empty string when there is no package number.
         */
        private String packageNumber;
    }
}