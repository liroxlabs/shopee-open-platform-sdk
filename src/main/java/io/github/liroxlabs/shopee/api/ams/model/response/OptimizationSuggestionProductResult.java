package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_optimization_suggestion_product}: the
 * products with commission optimization suggestions.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OptimizationSuggestionProductResult {

    /** The suggested products. */
    private List<ItemEntry> itemList;

    /** Total number of items that match the condition. */
    private Integer total;

    /** Whether there is another page. */
    private Boolean hasMore;

    /** One product with its optimization suggestion. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        /** Item id. */
        private Long itemId;

        /** Item name. */
        private String itemName;

        /**
         * Recommend reasons, e.g. severe_shortage, high_popularity,
         * optimize_commission_rate.
         */
        private List<String> rcmdReason;

        /** Campaign id. */
        private Long campaignId;

        /** Current commission rate; 1.11 means 1.11%. */
        private Float commissionRate;

        /** Period start time, in seconds. */
        private Long periodStartTime;

        /** Period end time, in seconds; 32503651199 means no limit. */
        private Long periodEndTime;

        /** Affiliates who shared the product in the last 90 days. */
        private Long affiliateCount;

        /** Item sales (or the related metric per rcmd reason). */
        private Long itemSold;

        /** Campaign status: Upcoming, Ongoing or Terminating. */
        private String campaignStatus;

        /** AMS orders of the item's L2 category in the last 30 days. */
        private Long l2CategoryOrderCount;

        /** Minimum suggested commission rate; 1.1 means 1.1%. */
        private Float suggestMinRate;

        /** Maximum suggested commission rate; 1.2 means 1.2%. */
        private Float suggestMaxRate;

        /** Prefill rate; 1.1 means 1.1%. */
        private Float prefillRate;

        /** Prefill platform subsidy rate; 1.2 means 1.2%. */
        private Float prefillSubsidyRate;

        /** Display price. */
        private String displayPrice;

        /** Whether the subsidy rate is available. */
        private Boolean hasSubsidyData;
    }
}