package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_tracking_number_list}: the
 * first-mile tracking numbers of a declare date range (paged by cursor).
 */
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

    private GetTrackingNumberListRequest(Builder b) {
        this.fromDate = b.fromDate;
        this.toDate = b.toDate;
        this.pageSize = b.pageSize;
        this.cursor = b.cursor;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String fromDate;
        private String toDate;
        private Integer pageSize;
        private String cursor;

        public Builder fromDate(String fromDate) {
            this.fromDate = fromDate;
            return this;
        }

        public Builder toDate(String toDate) {
            this.toDate = toDate;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetTrackingNumberListRequest build() {
            GetTrackingNumberListRequest request = new GetTrackingNumberListRequest(this);
            request.validate();
            return request;
        }
    }
}