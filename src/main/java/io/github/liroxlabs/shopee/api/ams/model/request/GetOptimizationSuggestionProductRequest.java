package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ams.get_optimization_suggestion_product}: list the
 * products with commission optimization suggestions.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOptimizationSuggestionProductRequest {

    /** Page number, starting from 1 (required). */
    private Integer pageNo;

    /** Page size (required, positive). */
    private Integer pageSize;

    /**
     * Recommended type, e.g. {@code product_opportunities},
     * {@code optimize_increase_commission_rate},
     * {@code optimize_extend_promotion_period}.
     */
    private String rcmdReasonFilter;

    private GetOptimizationSuggestionProductRequest(
            Integer pageNo,
            Integer pageSize,
            String rcmdReasonFilter) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.rcmdReasonFilter = rcmdReasonFilter;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        if (rcmdReasonFilter != null) {
            m.put("rcmd_reason_filter", rcmdReasonFilter);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (>= 1)");
        }
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
    }
}