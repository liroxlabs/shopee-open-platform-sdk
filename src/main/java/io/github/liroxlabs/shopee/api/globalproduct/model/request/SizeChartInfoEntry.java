package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Size chart block ({@code size_chart_info} parameter) shared by
 * {@code add_global_item} and {@code update_global_item}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SizeChartInfoEntry {

    /**
     * ID of the size chart image; pass empty to remove the image size
     * chart.
     */
    private String sizeChart;

    /**
     * ID of the template size chart; pass 0 to remove the template size
     * chart.
     */
    private Long sizeChartId;

    public SizeChartInfoEntry(String sizeChart, Long sizeChartId) {
        this.sizeChart = sizeChart;
        this.sizeChartId = sizeChartId;
    }
}