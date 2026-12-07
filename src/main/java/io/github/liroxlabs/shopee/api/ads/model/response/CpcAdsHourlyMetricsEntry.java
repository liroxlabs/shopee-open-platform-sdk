package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code v2.ads.get_all_cpc_ads_hourly_performance}
 * response array: the shop-wide CPC ads metrics of one hour.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CpcAdsHourlyMetricsEntry {

    /** The hour (0-23) the record belongs to. */
    private Integer hour;

    /** The date the record belongs to (DD-MM-YYYY). */
    private String date;

    /** Number of times buyers saw the ads. */
    private Integer impression;

    /** Total number of clicks on the ads. */
    private Integer clicks;

    /** Click-through rate: clicks / impressions. */
    private Double ctr;

    /** Orders within 7 days after clicking the ads (clicked item). */
    private Integer directOrder;

    /** Orders within 7 days after clicking the ads (shop item). */
    private Integer broadOrder;

    /** Direct conversions: ad orders / clicks (clicked item). */
    private Double directConversions;

    /** Broad conversions: ad orders / clicks (shop item). */
    private Double broadConversions;

    /** Items sold within 7 days after clicking the ads (clicked item). */
    private Integer directItemSold;

    /** Items sold within 7 days after clicking the ads (shop item). */
    private Integer broadItemSold;

    /** Total direct sales generated from the ads. */
    private Double directGmv;

    /** Total broad sales generated from the ads. */
    private Double broadGmv;

    /** Ad expenditure. */
    private Double expense;

    /** Average cost per sales conversion. */
    private Double costPerConversion;

    /** Direct ROAS: direct ad GMV / ad expenditure. */
    private Double directRoas;

    /** Broad ROAS: broad ad GMV / ad expenditure. */
    private Double broadRoas;
}