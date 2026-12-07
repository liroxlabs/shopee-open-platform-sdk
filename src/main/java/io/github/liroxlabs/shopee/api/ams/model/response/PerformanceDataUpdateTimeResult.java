package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of
 * {@code v2.ams.get_performance_data_update_time}: the latest update date
 * of the AMS dashboard metrics.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PerformanceDataUpdateTimeResult {

    /** The latest date of the AMS dashboard metrics update. */
    private String lastReportDate;
}