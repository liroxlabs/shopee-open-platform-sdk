package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_size_chart_detail}
 * ({@code GET /api/v2/product/get_size_chart_detail}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetSizeChartDetailRequest {

    private final long sizeChartId;

    private GetSizeChartDetailRequest(final long sizeChartId) {
        this.sizeChartId = sizeChartId;
        validate();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("size_chart_id", String.valueOf(sizeChartId));
        return m;
    }

    public void validate() {
        if (sizeChartId <= 0) {
            throw new IllegalArgumentException("sizeChartId is required");
        }
    }
}