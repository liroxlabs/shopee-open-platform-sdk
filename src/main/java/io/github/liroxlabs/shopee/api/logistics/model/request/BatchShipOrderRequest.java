package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.batch_ship_order}
 * ({@code POST /api/v2/logistics/batch_ship_order}).
 *
 * <p>{@code pickup} / {@code dropoff} / {@code nonIntegrated} are only
 * required when the order's {@code info_needed} (from
 * get_shipping_parameter) contains the matching type.
 */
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

    private BatchShipOrderRequest(Builder b) {
        this.orderList = b.orderList;
        this.pickup = b.pickup;
        this.dropoff = b.dropoff;
        this.nonIntegrated = b.nonIntegrated;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<BatchOrderEntry> orderList;
        private PickupShippingInfo pickup;
        private DropoffShippingInfo dropoff;
        private NonIntegratedShippingInfo nonIntegrated;

        public Builder orderList(List<BatchOrderEntry> orderList) {
            this.orderList = orderList;
            return this;
        }

        public Builder pickup(PickupShippingInfo pickup) {
            this.pickup = pickup;
            return this;
        }

        public Builder dropoff(DropoffShippingInfo dropoff) {
            this.dropoff = dropoff;
            return this;
        }

        public Builder nonIntegrated(NonIntegratedShippingInfo nonIntegrated) {
            this.nonIntegrated = nonIntegrated;
            return this;
        }

        public BatchShipOrderRequest build() {
            BatchShipOrderRequest request = new BatchShipOrderRequest(this);
            request.validate();
            return request;
        }
    }
}