package io.github.liroxlabs.shopee.api.accounthealth.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.account_health.get_penalty_point_history}
 * ({@code GET /api/v2/account_health/get_penalty_point_history}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPenaltyPointHistoryRequest {

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 1000;

    /** Starts from 1. */
    private Integer pageNo;

    private Integer pageSize;

    /** The violation type (5, 6, 7, 8, ...). */
    private Long violationType;

    private GetPenaltyPointHistoryRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.violationType = b.violationType;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("violation_type", String.valueOf(violationType));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (starts from 1)");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize is required (1.." + MAX_PAGE_SIZE + ")");
        }
        if (violationType == null || violationType < 1L) {
            throw new IllegalArgumentException("violationType is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private Long violationType;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder violationType(Long violationType) {
            this.violationType = violationType;
            return this;
        }

        public GetPenaltyPointHistoryRequest build() {
            GetPenaltyPointHistoryRequest request = new GetPenaltyPointHistoryRequest(this);
            request.validate();
            return request;
        }
    }
}