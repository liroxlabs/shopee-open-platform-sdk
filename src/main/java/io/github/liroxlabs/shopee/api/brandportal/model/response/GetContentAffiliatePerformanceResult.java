package io.github.liroxlabs.shopee.api.brandportal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.principal.get_content_affiliate_performance}:
 * the summary and per-content affiliate performance, with cursor-based
 * pagination of the details.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetContentAffiliatePerformanceResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-content detail records. */
    private List<ContentDetailEntry> details;

    /** The offset for fetching the next page of details (when present). */
    private Long nextCursor;

    public GetContentAffiliatePerformanceResult() {
    }

    /** Aggregated affiliate summary metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SummaryEntry {

        /** The currency code of all monetary metrics. */
        private String currency;

        /** The total content views. */
        private Long views;

        /** The total content likes. */
        private Long likes;

        /** The total content comments. */
        private Long comments;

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

        public SummaryEntry() {
        }
    }

    /** A per-content affiliate detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ContentDetailEntry {

        /** The region code of the shop that owns the content. */
        private String region;

        /** The currency code of all monetary metrics. */
        private String currency;

        /** The shop identifier that owns the content. */
        private Long shopId;

        /** The shop name that owns the content. */
        private String shopName;

        /** The affiliate content identifier. */
        private Long contentId;

        /** The affiliate content name. */
        private String contentName;

        /** The total content views. */
        private Long views;

        /** The total content likes. */
        private Long likes;

        /** The total content comments. */
        private Long comments;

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

        public ContentDetailEntry() {
        }
    }
}