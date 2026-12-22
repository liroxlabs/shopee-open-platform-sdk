package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Map;

/**
 * Response of {@code v2.video.get_video_detail_metric_trend}: the daily
 * trend of one metric of a posted video.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailMetricTrendResult {

    /**
     * The metric trend: the key is the date (millisecond timestamp string)
     * and the value is the metric count of that day.
     */
    private Map<String, Long> metricTrend;

    public GetVideoDetailMetricTrendResult(Map<String, Long> metricTrend) {
        this.metricTrend = metricTrend;
    }
}