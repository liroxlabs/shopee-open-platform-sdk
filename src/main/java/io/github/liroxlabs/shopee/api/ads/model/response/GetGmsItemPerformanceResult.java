package io.github.liroxlabs.shopee.api.ads.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.get_gms_item_performance}: the per-item
 * reports of a GMS campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGmsItemPerformanceResult {

    /** The GMS campaign id. */
    private Long campaignId;

    /** Per-item reports, sorted by item id. */
    private List<ItemReportEntry> resultList;

    /** Total number of item reports. */
    private Long total;

    /** Indicates there are more item reports. */
    private Boolean hasNextPage;

    /** One item and its report. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class ItemReportEntry {

        /** The item id. */
        private Long itemId;

        /** The 16-metric item report. */
        private ReportEntry report;
    }

    /** The 16-metric GMS item report. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class ReportEntry {

        /** Broad advertising cost of sales (ACOS). */
        private Double broadCir;

        /** Sales revenue within 7 days of an ad click (shop item). */
        private Double broadGmv;

        /** Purchases of any shop product within 7 days of an ad click. */
        private Long broadOrder;

        /** Total quantity purchased within 7 days of an ad click. */
        private Long broadOrderAmount;

        /** Broad return on ad spend. */
        private Double broadRoi;

        /** Number of times shoppers clicked on the ad. */
        private Long clicks;

        /** The amount spent on the ad. */
        private Double expense;

        /** Cost per conversion. */
        private Double cpc;

        /** Cost per direct conversion. */
        private Double cpdc;

        /** Shop-wide conversion rate. */
        private Double cr;

        /** Direct conversion rate. */
        private Double directCr;

        /** Direct advertising cost of sales (ACOS). */
        private Double directCir;

        /** Purchases of the advertised product within 7 days of a click. */
        private Long directOrder;

        /** Total quantity of the advertised product purchased. */
        private Long directOrderAmount;

        /** Direct return on ad spend. */
        private Double directRoi;

        /** Number of times shoppers saw the ad. */
        private Long impression;
    }
}