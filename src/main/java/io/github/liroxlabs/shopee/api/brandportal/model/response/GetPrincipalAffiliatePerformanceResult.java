package io.github.liroxlabs.shopee.api.brandportal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.principal.get_principal_affiliate_performance}:
 * the summary and per-region affiliate performance of a principal.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPrincipalAffiliatePerformanceResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-region detail records. */
    private List<RegionDetailEntry> details;

    public GetPrincipalAffiliatePerformanceResult() {
    }

    /** Aggregated affiliate summary metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SummaryEntry {

        /** The currency code of all monetary metrics (USD in the summary). */
        private String currency;

        /** The total value of placed affiliate orders. */
        private Double salesPlaced;

        /** The total value of confirmed affiliate orders. */
        private Double salesConfirmed;

        /** The total units sold in placed affiliate orders. */
        private Long unitsSoldPlaced;

        /** The total units sold in confirmed affiliate orders. */
        private Long unitsSoldConfirmed;

        /** The total number of placed affiliate orders. */
        private Long ordersPlaced;

        /** The total number of confirmed affiliate orders. */
        private Long ordersConfirmed;

        /** The estimated payout of placed affiliate orders. */
        private Double estimatedCommissionPlaced;

        /** The estimated payout of confirmed affiliate orders. */
        private Double estimatedCommissionConfirmed;

        /** ROI of placed orders = Sales Placed / Commission Placed. */
        private Double roiPlaced;

        /** ROI of confirmed orders = Sales Confirmed / Commission Confirmed. */
        private Double roiConfirmed;

        /** The unique buyers with placed affiliate orders. */
        private Long buyersPlaced;

        /** The unique buyers with confirmed affiliate orders. */
        private Long buyersConfirmed;

        /** The unique new buyers with placed affiliate orders. */
        private Long newBuyersPlaced;

        /** The unique new buyers with confirmed affiliate orders. */
        private Long newBuyersConfirmed;

        public SummaryEntry() {
        }
    }

    /** A per-region affiliate detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class RegionDetailEntry {

        /** The region code. */
        private String region;

        /** The currency code of all monetary metrics. */
        private String currency;

        /** The total value of placed affiliate orders. */
        private Double salesPlaced;

        /** The total value of confirmed affiliate orders. */
        private Double salesConfirmed;

        /** The total units sold in placed affiliate orders. */
        private Long unitsSoldPlaced;

        /** The total units sold in confirmed affiliate orders. */
        private Long unitsSoldConfirmed;

        /** The total number of placed affiliate orders. */
        private Long ordersPlaced;

        /** The total number of confirmed affiliate orders. */
        private Long ordersConfirmed;

        /** The estimated payout of placed affiliate orders. */
        private Double estimatedCommissionPlaced;

        /** The estimated payout of confirmed affiliate orders. */
        private Double estimatedCommissionConfirmed;

        /** ROI of placed orders = Sales Placed / Commission Placed. */
        private Double roiPlaced;

        /** ROI of confirmed orders = Sales Confirmed / Commission Confirmed. */
        private Double roiConfirmed;

        /** The unique buyers with placed affiliate orders. */
        private Long buyersPlaced;

        /** The unique buyers with confirmed affiliate orders. */
        private Long buyersConfirmed;

        /** The unique new buyers with placed affiliate orders. */
        private Long newBuyersPlaced;

        /** The unique new buyers with confirmed affiliate orders. */
        private Long newBuyersConfirmed;

        public RegionDetailEntry() {
        }
    }
}