package io.github.liroxlabs.shopee.api.accounthealth.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.account_health.get_penalty_point_history}
 * ({@code GET /api/v2/account_health/get_penalty_point_history}).
 */
@Builder(builderClassName = "Builder")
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

    private GetPenaltyPointHistoryRequest(Integer pageNo, Integer pageSize, Long violationType) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.violationType = violationType;
        validate();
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
}