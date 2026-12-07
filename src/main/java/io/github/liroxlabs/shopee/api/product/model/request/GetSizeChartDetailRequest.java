package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_size_chart_detail}
 * ({@code GET /api/v2/product/get_size_chart_detail}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetSizeChartDetailRequest {

    private final long sizeChartId;

    private GetSizeChartDetailRequest(Builder b) {
        this.sizeChartId = b.sizeChartId;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private long sizeChartId;

        /** Required: id of the size chart. */
        public Builder sizeChartId(long sizeChartId) {
            this.sizeChartId = sizeChartId;
            return this;
        }

        public GetSizeChartDetailRequest build() {
            GetSizeChartDetailRequest request = new GetSizeChartDetailRequest(this);
            request.validate();
            return request;
        }
    }
}