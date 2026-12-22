package io.github.liroxlabs.shopee.api.livestream.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.livestream.get_session_metric}: the aggregated
 * metrics of a livestream session.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSessionMetricResult {

    /** Value of placed orders (paid and unpaid) during the livestream. */
    private Double gmv;

    /** Number of "Add To Cart" clicks for all products in the orange bag. */
    private Long atc;

    /** Product clicks divided by livestream views. */
    private Double ctr;

    /** Product orders from the stream divided by product clicks from the stream. */
    private Double co;

    /** Number of placed orders (paid and unpaid) during the livestream. */
    private Long orders;

    /** Number of concurrent viewers during the stream. */
    private Long ccu;

    /** Number of concurrent viewers who watched for more than 1 minute. */
    @JsonProperty("engage_ccu_1m")
    private Long engageCcu1m;

    /** Highest number of concurrent viewers during the stream. */
    private Long peakCcu;

    /** Number of "Like" clicks during the livestream. */
    private Long likes;

    /** Number of comments acquired during the stream. */
    private Long comments;

    /** Number of shares created during the stream. */
    private Long shares;

    /** Number of views from the stream. */
    private Long views;

    /** Average viewer duration watching the stream (seconds). */
    private Long avgViewingDuration;

}