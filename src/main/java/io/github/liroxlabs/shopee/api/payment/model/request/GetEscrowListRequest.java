package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.payment.get_escrow_list}
 * ({@code GET /api/v2/payment/get_escrow_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetEscrowListRequest {

    /** Max page size. */
    public static final long MAX_PAGE_SIZE = 100L;

    /** Query start time. */
    private Long releaseTimeFrom;

    /** Query end time. */
    private Long releaseTimeTo;

    /** Number of entries returned (max 100, default 40). */
    private Long pageSize;

    /** The page number (min 1, default 1). */
    private Long pageNo;

    private GetEscrowListRequest(Long releaseTimeFrom, Long releaseTimeTo, Long pageSize, Long pageNo) {
        this.releaseTimeFrom = releaseTimeFrom;
        this.releaseTimeTo = releaseTimeTo;
        this.pageSize = pageSize;
        this.pageNo = pageNo;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("release_time_from", String.valueOf(releaseTimeFrom));
        m.put("release_time_to", String.valueOf(releaseTimeTo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("page_no", String.valueOf(pageNo));
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (releaseTimeFrom == null) {
            throw new IllegalArgumentException("releaseTimeFrom is required");
        }
        if (releaseTimeTo == null) {
            throw new IllegalArgumentException("releaseTimeTo is required");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be between 1 and " + MAX_PAGE_SIZE);
        }
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo must be >= 1");
        }
    }
}