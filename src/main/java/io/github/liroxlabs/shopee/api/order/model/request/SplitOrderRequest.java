package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.order.split_order}
 * ({@code POST /api/v2/order/split_order}).
 *
 * <p>Splits an order into multiple packages. Orders that include installation
 * services cannot be split by quantity; the request must contain all items of
 * the order. At most 30 parcels (TW) / 5 parcels (other regions).
 *
 * <p>Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code order_sn} required</li>
 *   <li>{@code package_list} required, non-empty, at most 30 packages</li>
 * </ul>
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class SplitOrderRequest {

    private static final int MAX_PARCELS = 30;

    private final String orderSn;
    private final List<SplitOrderPackage> packageList;

    private SplitOrderRequest(final String orderSn, final List<SplitOrderPackage> packageList) {
        this.orderSn = orderSn;
        this.packageList = packageList;
        validate();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (orderSn == null || orderSn.trim().isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
        if (packageList == null || packageList.isEmpty()) {
            throw new IllegalArgumentException("packageList is required (non-empty)");
        }
        if (packageList.size() > MAX_PARCELS) {
            throw new IllegalArgumentException(
                    "packageList may contain at most " + MAX_PARCELS + " packages (Shopee limitation)");
        }
        for (SplitOrderPackage packageItem : packageList) {
            if (packageItem == null) {
                throw new IllegalArgumentException("packageList must not contain null packages");
            }
            packageItem.validate();
        }
    }
}