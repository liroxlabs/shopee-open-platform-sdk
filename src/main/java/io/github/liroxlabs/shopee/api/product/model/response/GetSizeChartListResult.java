package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_size_chart_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSizeChartListResult {

    private List<SizeChartIdEntry> sizeChartList;

    /** Total number of size charts under the requested category. */
    private Integer totalCount;

    /** Set to the next request cursor when it has a value. */
    private String nextCursor;

    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SizeChartIdEntry {
        /** Numeric in the doc sample (the parameter tree says string). */
        private Long sizeChartId;
    }
}