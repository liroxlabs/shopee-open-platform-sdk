package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_optimization_suggestion_product}: list the
 * products with commission optimization suggestions.
 */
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

    private GetOptimizationSuggestionProductRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.rcmdReasonFilter = b.rcmdReasonFilter;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private String rcmdReasonFilter;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder rcmdReasonFilter(String rcmdReasonFilter) {
            this.rcmdReasonFilter = rcmdReasonFilter;
            return this;
        }

        public GetOptimizationSuggestionProductRequest build() {
            GetOptimizationSuggestionProductRequest request =
                    new GetOptimizationSuggestionProductRequest(this);
            request.validate();
            return request;
        }
    }
}