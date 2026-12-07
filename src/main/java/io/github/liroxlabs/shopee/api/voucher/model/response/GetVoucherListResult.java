package io.github.liroxlabs.shopee.api.voucher.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.voucher.get_voucher_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVoucherListResult {

    /** Whether more pages exist. */
    private Boolean more;

    /** The vouchers of the current page. */
    private List<VoucherEntry> voucherList;

    /** One voucher in the list. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VoucherEntry {

        private Long voucherId;

        private String voucherCode;

        private String voucherName;

        private Integer voucherType;

        private Integer rewardType;

        private Integer usageQuantity;

        private Integer currentUsage;

        private Long startTime;

        private Long endTime;

        private Boolean isAdmin;

        private Integer voucherPurpose;

        private Double discountAmount;

        private Integer percentage;

        private Integer cmtVoucherStatus;

        private Long displayStartTime;

        private Integer targetVoucher;
    }
}