package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.payment.get_payout_info}
 * ({@code GET /api/v2/payment/get_payout_info}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPayoutInfoRequest {

    /** Max page size. */
    public static final long MAX_PAGE_SIZE = 100L;

    /** Start time (maximum range 15 days). */
    private Long payoutTimeFrom;

    /** Payout end time. */
    private Long payoutTimeTo;

    /** Number of entries returned (max 100). */
    private Long pageSize;

    /**
     * Cursor for the starting entry of the current call; default "" (empty
     * string).
     */
    private String cursor;

    private GetPayoutInfoRequest(Long payoutTimeFrom, Long payoutTimeTo, Long pageSize, String cursor) {
        this.payoutTimeFrom = payoutTimeFrom;
        this.payoutTimeTo = payoutTimeTo;
        this.pageSize = pageSize;
        this.cursor = cursor;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("payout_time_from", String.valueOf(payoutTimeFrom));
        m.put("payout_time_to", String.valueOf(payoutTimeTo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("cursor", cursor);
        return m;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (payoutTimeFrom == null) {
            throw new IllegalArgumentException("payoutTimeFrom is required");
        }
        if (payoutTimeTo == null) {
            throw new IllegalArgumentException("payoutTimeTo is required");
        }
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be between 1 and " + MAX_PAGE_SIZE);
        }
        if (cursor == null) {
            throw new IllegalArgumentException("cursor is required (use \"\" for the first call)");
        }
    }
}