package io.github.liroxlabs.shopee.api.voucher.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.voucher.add_voucher}
 * ({@code POST /api/v2/voucher/add_voucher}).
 *
 * <p>The doc parameter tree marks the reward related fields as required,
 * but the descriptions say they must only be filled in depending on the
 * voucher/reward type - this DTO enforces that conditional shape.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddVoucherRequest {

    /** The name of the voucher. */
    private String voucherName;

    /** The code of the voucher. */
    private String voucherCode;

    /** Validity start time (Unix seconds). */
    private Long startTime;

    /** Validity end time (Unix seconds). */
    private Long endTime;

    /** Voucher type: 1 = shop voucher, 2 = product voucher. */
    private Integer voucherType;

    /**
     * Reward type: 1 = fix amount, 2 = discount percentage,
     * 3 = coin cashback.
     */
    private Integer rewardType;

    /** Total number of times the voucher can be used. */
    private Integer usageQuantity;

    /** Minimum spend required for using the voucher. */
    private Double minBasketPrice;

    /** Discount amount; required for fix amount vouchers. */
    private Double discountAmount;

    /**
     * Discount percentage; required for discount percentage and coin
     * cashback vouchers.
     */
    private Integer percentage;

    /**
     * Max discount value the buyer can enjoy; required for discount
     * percentage and coin cashback vouchers.
     */
    private Double maxPrice;

    /**
     * Display channels: 1 = display all, 2 = order page, 3 = feed,
     * 4 = live streaming; an empty list hides the voucher on the FE.
     */
    private List<Integer> displayChannelList;

    /** Applicable items; required for product vouchers. */
    private List<Long> itemIdList;

    /**
     * When the voucher is displayed on shop pages; must be left empty
     * when {@code displayChannelList} contains display-all.
     */
    private Long displayStartTime;

    private AddVoucherRequest(
            String voucherName,
            String voucherCode,
            Long startTime,
            Long endTime,
            Integer voucherType,
            Integer rewardType,
            Integer usageQuantity,
            Double minBasketPrice,
            Double discountAmount,
            Integer percentage,
            Double maxPrice,
            List<Integer> displayChannelList,
            List<Long> itemIdList,
            Long displayStartTime) {
        this.voucherName = voucherName;
        this.voucherCode = voucherCode;
        this.startTime = startTime;
        this.endTime = endTime;
        this.voucherType = voucherType;
        this.rewardType = rewardType;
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
     * @throws IllegalArgumentException when required fields are missing,
     *         an enum value is out of range or the reward fields do not
     *         match the reward type
     */
    public void validate() {
        if (voucherName == null || voucherName.isEmpty()) {
            throw new IllegalArgumentException("voucherName is required");
        }
        if (voucherCode == null || voucherCode.isEmpty()) {
            throw new IllegalArgumentException("voucherCode is required");
        }
        if (startTime == null) {
            throw new IllegalArgumentException("startTime is required");
        }
        if (endTime == null) {
            throw new IllegalArgumentException("endTime is required");
        }
        if (endTime <= startTime) {
            throw new IllegalArgumentException("endTime must be after startTime");
        }
        if (voucherType == null || (voucherType != 1 && voucherType != 2)) {
            throw new IllegalArgumentException(
                    "voucherType must be 1 (shop) or 2 (product)");
        }
        if (rewardType == null || (rewardType < 1 || rewardType > 3)) {
            throw new IllegalArgumentException(
                    "rewardType must be 1 (fix amount), 2 (percentage) or 3 (coin cashback)");
        }
        if (usageQuantity == null || usageQuantity <= 0) {
            throw new IllegalArgumentException("usageQuantity must be a positive integer");
        }
        if (minBasketPrice == null || minBasketPrice < 0) {
            throw new IllegalArgumentException("minBasketPrice must be non-negative");
        }
        if (rewardType == 1) {
            if (discountAmount == null) {
                throw new IllegalArgumentException(
                        "discountAmount is required for fix amount vouchers");
            }
        } else {
            if (percentage == null) {
                throw new IllegalArgumentException(
                        "percentage is required for percentage/coin vouchers");
            }
            if (maxPrice == null) {
                throw new IllegalArgumentException(
                        "maxPrice is required for percentage/coin vouchers");
            }
        }
        if (voucherType == 2
                && (itemIdList == null || itemIdList.isEmpty())) {
            throw new IllegalArgumentException(
                    "itemIdList is required for product vouchers");
        }
    }
}