package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.get_size_chart_list}: the template
 * size charts of a category.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSizeChartListResult {

    /** Size chart entries. */
    private List<SizeChartEntry> sizeChartList;

    /** Total count. */
    private Integer totalCount;

    /** Cursor for the next page. */
    private String nextCursor;

    /** One size chart. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SizeChartEntry {

        /** ID of the size chart. */
        private Integer sizeChartId;

        public SizeChartEntry() {
        }
    }
}