package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_size_chart_detail}: get the
 * template of a size chart.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSizeChartDetailRequest {

    /** ID of the size chart (required). */
    private Integer sizeChartId;

    /** Language: "en" or "zh-Hans". */
    private String language;

    private GetSizeChartDetailRequest(Integer sizeChartId, String language) {
        this.sizeChartId = sizeChartId;
        this.language = language;
        validate();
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
}