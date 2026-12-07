package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_validation_list}: the AMS billing entries
 * of the shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ValidationListResult {

    /** The billing entries. */
    private List<ValidationEntry> validationList;

    /** One billing entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ValidationEntry {

        /** Unique identifier of the billing entry. */
        private String validationId;

        /** Payment method: 1 = Online, 2 = Offline. */
        private Integer paymentMethod;

        /** Billing month in YYYYMM (e.g. 202508). */
        private Integer validationMonth;

        /** Source of campaign setup: ShopeeManaged or Seller. */
        private String campaignSource;

        /** Billing details when the payment method is Online. */
        private OnlineBillEntry onlineBill;

        /**
         * Billing details when the payment method is Offline, grouped by
         * order placement month.
         */
        private List<OfflineBillEntry> offlineBills;
    }

    /** One online billing detail. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OnlineBillEntry {

        /** Total commission amount of the billing month. */
        private Float totalAmount;

        /**
         * Billing status: 1 = Pending, 2 = Completed, 3 = In process,
         * 4 = To pay via payment link.
         */
        private Integer billStatus;

        /** Commission amount already deducted. */
        private Float deductedAmount;

        /** Commission amount paid using AMS Credits. */
        private Float amsCreditDeductedAmount;

        /** Commission amount pending deduction. */
        private Long pendingAmount;
    }

    /** One offline billing detail, per order placement month. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OfflineBillEntry {

        /** Order placement month in YYYYMM. */
        private Integer orderPlaceMonth;

        /**
         * Total commission amount =
         * commission_amount_after_tax + ams_credit_deducted_amount.
         */
        private Float totalAmount;

        /** Offline commission amount before tax. */
        private Float commissionAmount;

        /** Offline commission amount including tax. */
        private Float commissionAmountAfterTax;

        /** Commission amount already paid using AMS Credits. */
        private Float amsCreditDeductedAmount;
    }
}