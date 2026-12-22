package io.github.liroxlabs.shopee.api.accounthealth.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.account_health.get_shop_performance}
 * ({@code GET /api/v2/account_health/get_shop_performance}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopPerformanceResult {

    /** The overall performance rating of the shop. */
    private OverallPerformance overallPerformance;

    /** The metrics of the shop. */
    private List<MetricEntry> metricList;

    /** Overall performance summary. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OverallPerformance {

        /** 1 = Poor, 2 = ImprovementNeeded, 3 = Good, 4 = Excellent. */
        private Integer rating;

        /** Metrics missed under Fulfillment Performance. */
        private Integer fulfillmentFailed;

        /** Metrics missed under Listing Performance. */
        private Integer listingFailed;

        /** Metrics missed under Customer Service Performance. */
        private Integer customServiceFailed;
    }

    /** One shop performance metric. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MetricEntry {

        /** 1 = Fulfillment, 2 = Listing, 3 = Customer Service Performance. */
        private Integer metricType;

        /** Negative metric_id marks a group of metrics. */
        private Long metricId;

        private Long parentMetricId;

        /** Default name of the metric. */
        private String metricName;

        private Double currentPeriod;

        private Double lastPeriod;

        /** 1 = Number, 2 = Percentage, 3 = Second, 4 = Day, 5 = Hour. */
        private Integer unit;

        /** The target of the metric. */
        private MetricTarget target;

        /** TW whitelist sellers only; empty otherwise. */
        private String exemptionEndDate;
    }

    /** The target of a metric. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MetricTarget {

        private Double value;

        /** One of &lt;, &lt;=, &gt;, &gt;=, =. */
        private String comparator;
    }
}