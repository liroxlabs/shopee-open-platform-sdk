package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.update_size_chart}: set the size
 * chart image of a global item.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateSizeChartRequest {

    /** Id of global item (required). */
    private Long globalItemId;

    /** Image id of size chart (required). */
    private String sizeChart;

    private UpdateSizeChartRequest(Long globalItemId, String sizeChart) {
        this.globalItemId = globalItemId;
        this.sizeChart = sizeChart;
        validate();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        m.put("size_chart", sizeChart);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
        if (sizeChart == null || sizeChart.trim().isEmpty()) {
            throw new IllegalArgumentException("sizeChart is required");
        }
    }
}