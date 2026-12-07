package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of
 * {@code v2.ams.get_campaign_key_metrics_performance}: the key metrics of
 * open and targeted campaigns over a date range.
 *
 * <p>Field names keep the doc's {@code metircs} spelling of the wire
 * format.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CampaignKeyMetricsPerformanceResult {

    /** Performance data of the open campaigns. */
    private KeyMetricsEntry openCampaignKeyMetircs;

    /** Performance data of the targeted campaigns. */
    private KeyMetricsEntry targetedCampaignKeyMetircs;

    /**
     * Effective query date range; invalid input ranges are shifted
     * automatically.
     */
    private String fetchedDateRange;

    /** Key metrics of one campaign family. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class KeyMetricsEntry {

        /** Total number of affiliates who drove orders. */
        private Long affiliates;

        /** Total number of items sold. */
        private Long itemsSold;

        /** Total value of the orders. */
        private String sales;

        /** Total estimated commission of the orders. */
        private String estCommission;
    }
}