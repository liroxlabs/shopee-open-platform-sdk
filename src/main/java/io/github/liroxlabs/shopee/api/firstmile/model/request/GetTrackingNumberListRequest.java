package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.get_tracking_number_list}: the
 * first-mile tracking numbers of a declare date range (paged by cursor).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTrackingNumberListRequest {

    /** The start of the declare_date range (YYYY-MM-DD). Required. */
    private String fromDate;

    /** The end of the declare_date range (YYYY-MM-DD). Required. */
    private String toDate;

    /** Maximum number of entries per page. */
    private Integer pageSize;

    /** Starting entry of the page (default empty). */
    private String cursor;

    private GetTrackingNumberListRequest(String fromDate, String toDate, Integer pageSize, String cursor) {
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.pageSize = pageSize;
        this.cursor = cursor;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("from_date", fromDate);
        m.put("to_date", toDate);
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (cursor != null) {
            m.put("cursor", cursor);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        FirstMileValidate.date("fromDate", fromDate);
        FirstMileValidate.date("toDate", toDate);
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be 1-100: " + pageSize);
        }
    }
}