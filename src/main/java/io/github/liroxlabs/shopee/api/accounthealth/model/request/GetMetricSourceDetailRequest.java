package io.github.liroxlabs.shopee.api.accounthealth.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.account_health.get_metric_source_detail}
 * ({@code GET /api/v2/account_health/get_metric_source_detail}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMetricSourceDetailRequest {

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 1000;

    /** The metric to query (1, 3, 4, 42, 43, 25, 28, ...). */
    private Long metricId;

    /** Starts from 1. */
    private Integer pageNo;

    private Integer pageSize;

    private GetMetricSourceDetailRequest(Builder b) {
        this.metricId = b.metricId;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("metric_id", String.valueOf(metricId));
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (metricId == null || metricId < 1L) {
            throw new IllegalArgumentException("metricId is required");
        }
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (starts from 1)");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize is required (1.." + MAX_PAGE_SIZE + ")");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long metricId;
        private Integer pageNo;
        private Integer pageSize;

        public Builder metricId(Long metricId) {
            this.metricId = metricId;
            return this;
        }

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetMetricSourceDetailRequest build() {
            GetMetricSourceDetailRequest request = new GetMetricSourceDetailRequest(this);
            request.validate();
            return request;
        }
    }
}