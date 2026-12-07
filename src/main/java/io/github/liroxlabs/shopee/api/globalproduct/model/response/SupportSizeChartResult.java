package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.support_size_chart}: whether the
 * category supports size charts.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SupportSizeChartResult {

    /** If the category supports size chart. */
    private Boolean supportSizeChart;
}