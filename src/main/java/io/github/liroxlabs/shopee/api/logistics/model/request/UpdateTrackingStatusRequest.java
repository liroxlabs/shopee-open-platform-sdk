package io.github.liroxlabs.shopee.api.logistics.model.request;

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

    private UpdateTrackingStatusRequest(Builder b) {
        this.orderSn = b.orderSn;
        this.trackingNumber = b.trackingNumber;
        this.trackingUrl = b.trackingUrl;
        this.logisticsStatus = b.logisticsStatus;
        this.failedReason = b.failedReason;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String orderSn;
        private String trackingNumber;
        private String trackingUrl;
        private String logisticsStatus;
        private String failedReason;

        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public Builder trackingNumber(String trackingNumber) {
            this.trackingNumber = trackingNumber;
            return this;
        }

        public Builder trackingUrl(String trackingUrl) {
            this.trackingUrl = trackingUrl;
            return this;
        }

        public Builder logisticsStatus(String logisticsStatus) {
            this.logisticsStatus = logisticsStatus;
            return this;
        }

        public Builder failedReason(String failedReason) {
            this.failedReason = failedReason;
            return this;
        }

        public UpdateTrackingStatusRequest build() {
            UpdateTrackingStatusRequest request = new UpdateTrackingStatusRequest(this);
            request.validate();
            return request;
        }
    }
}