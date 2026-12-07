package io.github.liroxlabs.shopee.api.voucher.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.voucher.get_voucher}: the full voucher details.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVoucherResult {

    /** The unique identifier of the voucher. */
    private Long voucherId;

    /** Voucher code. */
    private String voucherCode;

    /** Voucher name. */
    private String voucherName;

    /** Voucher type: 1 = shop voucher, 2 = product voucher. */
    private Integer voucherType;

    /** Reward type: 1 = fix amount, 2 = discount percentage, 3 = coin. */
    private Integer rewardType;

    /** Number of times the voucher can be used. */
    private Integer usageQuantity;

    /** Number of times the voucher has already been used. */
    private Integer currentUsage;

    /** Validity start time. */
    private Long startTime;

    /** Validity end time. */
    private Long endTime;

    /** Whether the voucher was created by Shopee. */
    private Boolean isAdmin;

    /**
     * Voucher purpose: 0 = normal, 1 = welcome, 2 = referral,
     * 3 = shop follow, 4 = shop game.
     */
    private Integer voucherPurpose;

    /** Minimum spend required for using the voucher. */
    private Double minBasketPrice;

    /** Discount percentage (percentage/coin vouchers only). */
    private Integer percentage;

    /** Max discount value (percentage/coin vouchers only). */
    private Double maxPrice;

    /** Discount amount (fix amount vouchers only). */
    private Double discountAmount;

    /** CMT voucher status: 1 = review, 2 = approved, 3 = reject. */
    private Integer cmtVoucherStatus;

    /** Applicable items (product vouchers only). */
    private List<Long> itemIdList;

    /** When the voucher is displayed on shop pages. */
    private Long displayStartTime;

    /** 1 = new user voucher, 2 = repeat buyer voucher. */
    private Integer targetVoucher;

    /** Specific business scenario the voucher is created for. */
    private Integer usecase;

    /** FE display channels. */
    private List<Integer> displayChannelList;
}