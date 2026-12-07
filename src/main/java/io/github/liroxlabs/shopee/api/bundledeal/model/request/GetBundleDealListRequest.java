package io.github.liroxlabs.shopee.api.bundledeal.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.bundle_deal.get_bundle_deal_list}
 * ({@code GET /api/v2/bundle_deal/get_bundle_deal_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBundleDealListRequest {

    public static final int TIME_STATUS_ALL = 1;

    public static final int TIME_STATUS_UPCOMING = 2;

    public static final int TIME_STATUS_ONGOING = 3;

    public static final int TIME_STATUS_EXPIRED = 4;

    /** Maximum allowed page size. */
    public static final int MAX_PAGE_SIZE = 1000;

    /** all = 1, upcoming = 2, ongoing = 3, expired = 4. */
    private Integer timeStatus;

    /** Starts from 1. */
    private Integer pageNo;

    /** 1..1000, default 20 on the server side. */
    private Integer pageSize;

    private GetBundleDealListRequest(Builder b) {
        this.timeStatus = b.timeStatus;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("time_status", String.valueOf(timeStatus));
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (timeStatus == null
                || timeStatus < TIME_STATUS_ALL
                || timeStatus > TIME_STATUS_EXPIRED) {
            throw new IllegalArgumentException(
                    "timeStatus is required (1 = all, 2 = upcoming, 3 = ongoing,"
                            + " 4 = expired)");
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

        private Integer timeStatus;
        private Integer pageNo;
        private Integer pageSize;

        public Builder timeStatus(Integer timeStatus) {
            this.timeStatus = timeStatus;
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

        public GetBundleDealListRequest build() {
            GetBundleDealListRequest request = new GetBundleDealListRequest(this);
            request.validate();
            return request;
        }
    }
}