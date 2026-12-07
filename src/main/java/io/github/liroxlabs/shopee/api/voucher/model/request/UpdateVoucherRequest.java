package io.github.liroxlabs.shopee.api.voucher.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.voucher.update_voucher}
 * ({@code POST /api/v2/voucher/update_voucher}).
 *
 * <p>Only {@code voucherId} is unconditionally required; the reward
 * related fields are only meaningful for the matching voucher type and
 * are therefore optional.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateVoucherRequest {

    /** The unique identifier of the voucher to update. */
    private Long voucherId;

    /** The new name of the voucher. */
    private String voucherName;

    /** New validity start time (Unix seconds). */
    private Long startTime;

    /** New validity end time (Unix seconds). */
    private Long endTime;

    /** New total usage quantity. */
    private Integer usageQuantity;

    /** New minimum spend required for using the voucher. */
    private Double minBasketPrice;

    /** Discount amount; only for fix amount vouchers. */
    private Double discountAmount;

    /** Discount percentage; only for percentage/coin vouchers. */
    private Integer percentage;

    /** Max discount value; only for percentage/coin vouchers. */
    private Double maxPrice;

    /** Display channels (see {@code AddVoucherRequest}). */
    private List<Integer> displayChannelList;

    /** Applicable items; only for product vouchers. */
    private List<Long> itemIdList;

    /** When the voucher is displayed on shop pages. */
    private Long displayStartTime;

    private UpdateVoucherRequest(Builder b) {
        this.voucherId = b.voucherId;
        this.voucherName = b.voucherName;
        this.startTime = b.startTime;
        this.endTime = b.endTime;
        this.usageQuantity = b.usageQuantity;
        this.minBasketPrice = b.minBasketPrice;
        this.discountAmount = b.discountAmount;
        this.percentage = b.percentage;
        this.maxPrice = b.maxPrice;
        this.displayChannelList = b.displayChannelList;
        this.itemIdList = b.itemIdList;
        this.displayStartTime = b.displayStartTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * Validates the request.
     *
     * @throws IllegalArgumentException when the voucher id is missing or
     *         the provided time range is invalid
     */
    public void validate() {
        if (voucherId == null) {
            throw new IllegalArgumentException("voucherId is required");
        }
        if (startTime != null && endTime != null && endTime <= startTime) {
            throw new IllegalArgumentException("endTime must be after startTime");
        }
        if (usageQuantity != null && usageQuantity <= 0) {
            throw new IllegalArgumentException("usageQuantity must be a positive integer");
        }
        if (minBasketPrice != null && minBasketPrice < 0) {
            throw new IllegalArgumentException("minBasketPrice must be non-negative");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long voucherId;
        private String voucherName;
        private Long startTime;
        private Long endTime;
        private Integer usageQuantity;
        private Double minBasketPrice;
        private Double discountAmount;
        private Integer percentage;
        private Double maxPrice;
        private List<Integer> displayChannelList;
        private List<Long> itemIdList;
        private Long displayStartTime;

        public Builder voucherId(Long voucherId) {
            this.voucherId = voucherId;
            return this;
        }

        public Builder voucherName(String voucherName) {
            this.voucherName = voucherName;
            return this;
        }

        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        public Builder usageQuantity(Integer usageQuantity) {
            this.usageQuantity = usageQuantity;
            return this;
        }

        public Builder minBasketPrice(Double minBasketPrice) {
            this.minBasketPrice = minBasketPrice;
            return this;
        }

        public Builder discountAmount(Double discountAmount) {
            this.discountAmount = discountAmount;
            return this;
        }

        public Builder percentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }

        public Builder maxPrice(Double maxPrice) {
            this.maxPrice = maxPrice;
            return this;
        }

        public Builder displayChannelList(List<Integer> displayChannelList) {
            this.displayChannelList = displayChannelList;
            return this;
        }

        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public Builder displayStartTime(Long displayStartTime) {
            this.displayStartTime = displayStartTime;
            return this;
        }

        public UpdateVoucherRequest build() {
            UpdateVoucherRequest request = new UpdateVoucherRequest(this);
            request.validate();
            return request;
        }
    }
}