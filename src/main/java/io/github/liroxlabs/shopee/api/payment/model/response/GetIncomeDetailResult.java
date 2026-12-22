package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.payment.get_income_detail}
 * ({@code GET /api/v2/payment/get_income_detail}).
 *
 * <p>The payload lives under the top-level {@code income_detail_list}
 * field (there is no standard {@code response} wrapper for this
 * endpoint).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetIncomeDetailResult {

    /** The income detail records of the page. */
    private List<IncomeDetailEntry> list;

    /** The pagination metadata of the next page. */
    private NextPageEntry nextPage;

    /** One income detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class IncomeDetailEntry {

        /** The payment channel/method used for the order. */
        private String paymentMethod;

        /** The unique order serial number. */
        private String orderSn;

        /** The type of income or billing item. */
        private String description;

        /** The status description of the order income or payout. */
        private String status;

        /** The currency of the income. */
        private String currency;

        /** The estimated escrow amount pending release. */
        private Double estimatedEscrowAmount;

        /** The estimated payout time (timestamp, Pending/To Release). */
        private Long estimatedPayoutTime;

        /** The amount queued for release (cross-border only). */
        private Double toReleaseAmount;

        /** The order creation timestamp. */
        private Long creationDate;

        /** The amount successfully released to the seller. */
        private Double releasedAmount;

        /** The actual payout time (timestamp). */
        private Long actualPayoutTime;
    }

    /** The pagination metadata of the next page. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NextPageEntry {

        /**
         * The cursor token for the next page; empty when there is no more
         * data.
         */
        private String cursor;

        /** The number of records returned per page. */
        private Integer pageSize;
    }
}