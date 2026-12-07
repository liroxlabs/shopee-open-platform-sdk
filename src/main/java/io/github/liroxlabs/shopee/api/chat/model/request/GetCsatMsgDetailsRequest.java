package io.github.liroxlabs.shopee.api.chat.model.request;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.get_csat_msg_details}
 * ({@code GET /api/v2/sellerchat/get_csat_msg_details}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCsatMsgDetailsRequest {

    /** Rated CSAT result: Good, Bad or Average. */
    private String csatResult;

    /** Starting entry of the page (default 0). */
    private Long pageNo = 0L;

    /** Page size; default 25, maximum 60. */
    private Long pageSize = 25L;

    /** Start date range as YYYYMMDD (int64); last 180 days supported. */
    private Long timeFrom;

    /** End date range as YYYYMMDD (int64); at most 15 days after time_from. */
    private Long timeTo;

    private static final List<String> RESULTS = Arrays.asList("Good", "Bad", "Average");

    private GetCsatMsgDetailsRequest(Builder b) {
        this.csatResult = b.csatResult;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.timeFrom = b.timeFrom;
        this.timeTo = b.timeTo;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters (nulls omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (csatResult != null) {
            m.put("csat_result", csatResult);
        }
        if (pageNo != null) {
            m.put("page_no", String.valueOf(pageNo));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (timeFrom != null) {
            m.put("time_from", String.valueOf(timeFrom));
        }
        if (timeTo != null) {
            m.put("time_to", String.valueOf(timeTo));
        }
        return m;
    }

    /**
     * @throws IllegalArgumentException when the CSAT result is unknown or
     *         the paging values are invalid
     */
    public void validate() {
        if (csatResult == null || !RESULTS.contains(csatResult)) {
            throw new IllegalArgumentException("csatResult must be Good, Bad or Average");
        }
        if (pageNo != null && pageNo < 0) {
            throw new IllegalArgumentException("pageNo must be a non-negative integer");
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 60)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 60");
        }
        if (timeFrom != null && timeTo != null && timeTo < timeFrom) {
            throw new IllegalArgumentException("timeTo must be after timeFrom");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String csatResult;
        private Long pageNo = 0L;
        private Long pageSize = 25L;
        private Long timeFrom;
        private Long timeTo;

        public Builder csatResult(String csatResult) {
            this.csatResult = csatResult;
            return this;
        }

        public Builder pageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder timeFrom(Long timeFrom) {
            this.timeFrom = timeFrom;
            return this;
        }

        public Builder timeTo(Long timeTo) {
            this.timeTo = timeTo;
            return this;
        }

        public GetCsatMsgDetailsRequest build() {
            GetCsatMsgDetailsRequest request = new GetCsatMsgDetailsRequest(this);
            request.validate();
            return request;
        }
    }
}