package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.update_tracking_status}
 * ({@code POST /api/v2/logistics/update_tracking_status}).
 *
 * <p>{@code trackingNumber} is only sendable with
 * {@code logistics_pickup_done}, {@code trackingUrl} only with
 * {@code logistics_delivery_done}, and {@code failedReason} only with
 * {@code logistics_delivery_failed} (BR Instant Delivery channel); only
 * {@code orderSn} and {@code logisticsStatus} are strictly required.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateTrackingStatusRequest {

    /** Shopee's unique identifier for the order. */
    private String orderSn;

    /**
     * The order tracking number (only with
     * {@code logistics_status = logistics_pickup_done}).
     */
    private String trackingNumber;

    /**
     * The tracking website URL, max 2048 characters (only with
     * {@code logistics_status = logistics_delivery_done}).
     */
    private String trackingUrl;

    /**
     * The new logistics status: logistics_pickup_done,
     * logistics_delivery_done or logistics_delivery_failed.
     */
    private String logisticsStatus;

    /**
     * The failed reason, e.g. buyer_unreachable (only with
     * {@code logistics_status = logistics_delivery_failed}, BR Instant
     * Delivery channel).
     */
    private String failedReason;

    private UpdateTrackingStatusRequest(
            String orderSn,
            String trackingNumber,
            String trackingUrl,
            String logisticsStatus,
            String failedReason) {
        this.orderSn = orderSn;
        this.trackingNumber = trackingNumber;
        this.trackingUrl = trackingUrl;
        this.logisticsStatus = logisticsStatus;
        this.failedReason = failedReason;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (orderSn == null || orderSn.isEmpty()) {
            throw new IllegalArgumentException("orderSn is required");
        }
        if (logisticsStatus == null || logisticsStatus.isEmpty()) {
            throw new IllegalArgumentException("logisticsStatus is required");
        }
    }
}