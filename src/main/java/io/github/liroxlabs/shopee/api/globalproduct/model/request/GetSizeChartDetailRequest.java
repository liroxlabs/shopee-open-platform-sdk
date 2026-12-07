package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_size_chart_detail}: get the
 * template of a size chart.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSizeChartDetailRequest {

    /** ID of the size chart (required). */
    private Integer sizeChartId;

    /** Language: "en" or "zh-Hans". */
    private String language;

    private GetSizeChartDetailRequest(Builder b) {
        this.sizeChartId = b.sizeChartId;
        this.language = b.language;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("size_chart_id", String.valueOf(sizeChartId));
        if (language != null && !language.isEmpty()) {
            m.put("language", language);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sizeChartId == null) {
            throw new IllegalArgumentException("sizeChartId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer sizeChartId;
        private String language;

        public Builder sizeChartId(Integer sizeChartId) {
            this.sizeChartId = sizeChartId;
            return this;
        }

        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public GetSizeChartDetailRequest build() {
            GetSizeChartDetailRequest request =
                    new GetSizeChartDetailRequest(this);
            request.validate();
            return request;
        }
    }
}