package io.github.liroxlabs.shopee.api.brandportal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.principal.get_session_livestream_performance}:
 * the summary and per-session livestream performance, with cursor-based
 * pagination of the details.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSessionLivestreamPerformanceResult {

    /** The aggregated summary metrics for the requested period. */
    private List<SummaryEntry> summary;

    /** The per-session detail records. */
    private List<SessionDetailEntry> details;

    /** The offset for fetching the next page of details (when present). */
    private Long nextCursor;

    public GetSessionLivestreamPerformanceResult() {
    }

    /** Aggregated livestream summary metrics. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SummaryEntry {

        /** The currency code of all monetary metrics (USD in the summary). */
        private String currency;

        /** The total number of likes. */
        private Long likes;

        /** The total number of comments. */
        private Long comments;

        /** The number of unique buyers. */
        private Long buyers;

        /** The number of placed orders, including cancelled orders. */
        private Long orders;

        /** The total views. */
        private Long totalViews;

        /** The total unique viewers. */
        private Long uniqueViewers;

        /** The total duration of the selected sessions. */
        private Long totalLiveDuration;

        /** The average time viewers watch the selected sessions. */
        private Double averageViewsDuration;

        /** The total followers gained. */
        private Long newFollowers;

        /** The number of add-to-cart clicks. */
        private Long atcUnits;

        /** The number of units sold. */
        private Long unitsSold;

        /** The value of placed orders (gross). */
        private Double salesGross;

        /** The value of placed orders (net). */
        private Double salesNet;

        /** Conversion rate = Livestream orders / Livestream views. */
        private Double conversionRate;

        public SummaryEntry() {
        }
    }

    /** A per-session livestream detail record. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SessionDetailEntry {

        /** The region code of the shop that owns the session. */
        private String region;

        /** The currency code of all monetary metrics. */
        private String currency;

        /** The shop identifier that owns the session. */
        private Long shopId;

        /** The shop name that owns the session. */
        private String shopName;

        /** The livestream session identifier. */
        private Long sessionId;

        /** The livestream session name. */
        private String sessionName;

        /** The total number of likes. */
        private Long likes;

        /** The total number of comments. */
        private Long comments;

        /** The number of unique buyers. */
        private Long buyers;

        /** The number of placed orders, including cancelled orders. */
        private Long orders;

        /** The total views. */
        private Long totalViews;

        /** The total unique viewers. */
        private Long uniqueViewers;

        /** The total duration of this session. */
        private Long totalLiveDuration;

        /** The average time viewers watch this session. */
        private Double averageViewsDuration;

        /** The total followers gained. */
        private Long newFollowers;

        /** The number of add-to-cart clicks. */
        private Long atcUnits;

        /** The number of units sold. */
        private Long unitsSold;

        /** The value of placed orders (gross). */
        private Double salesGross;

        /** The value of placed orders (net). */
        private Double salesNet;

        /** Conversion rate = Livestream orders / Livestream views. */
        private Double conversionRate;

        public SessionDetailEntry() {
        }
    }
}