package io.github.liroxlabs.shopee.api.voucher.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.voucher.update_voucher}
 * ({@code POST /api/v2/voucher/update_voucher}).
 *
 * <p>Only {@code voucherId} is unconditionally required; the reward
 * related fields are only meaningful for the matching voucher type and
 * are therefore optional.
 */
@Builder(builderClassName = "Builder")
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

    private UpdateVoucherRequest(
            Long voucherId,
            String voucherName,
            Long startTime,
            Long endTime,
            Integer usageQuantity,
            Double minBasketPrice,
            Double discountAmount,
            Integer percentage,
            Double maxPrice,
            List<Integer> displayChannelList,
            List<Long> itemIdList,
            Long displayStartTime) {
        this.voucherId = voucherId;
        this.voucherName = voucherName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.usageQuantity = usageQuantity;
        this.minBasketPrice = minBasketPrice;
        this.discountAmount = discountAmount;
        this.percentage = percentage;
        this.maxPrice = maxPrice;
        this.displayChannelList = displayChannelList;
        this.itemIdList = itemIdList;
        this.displayStartTime = displayStartTime;
        validate();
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
}