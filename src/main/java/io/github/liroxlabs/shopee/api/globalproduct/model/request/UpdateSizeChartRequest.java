package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.update_size_chart}: set the size
 * chart image of a global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateSizeChartRequest {

    /** Id of global item (required). */
    private Long globalItemId;

    /** Image id of size chart (required). */
    private String sizeChart;

    private UpdateSizeChartRequest(Builder b) {
        this.globalItemId = b.globalItemId;
        this.sizeChart = b.sizeChart;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long globalItemId;
        private String sizeChart;

        public Builder globalItemId(Long globalItemId) {
            this.globalItemId = globalItemId;
            return this;
        }

        public Builder sizeChart(String sizeChart) {
            this.sizeChart = sizeChart;
            return this;
        }

        public UpdateSizeChartRequest build() {
            UpdateSizeChartRequest request =
                    new UpdateSizeChartRequest(this);
            request.validate();
            return request;
        }
    }
}