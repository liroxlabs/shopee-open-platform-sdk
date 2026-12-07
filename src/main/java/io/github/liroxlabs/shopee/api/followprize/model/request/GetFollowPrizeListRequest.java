package io.github.liroxlabs.shopee.api.followprize.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.follow_prize.get_follow_prize_list}: lists the
 * follow prize campaigns of a shop, filtered by status.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetFollowPrizeListRequest {

    /** Status filter: upcoming follow prizes. */
    public static final String STATUS_UPCOMING = "upcoming";
    /** Status filter: ongoing follow prizes. */
    public static final String STATUS_ONGOING = "ongoing";
    /** Status filter: expired follow prizes. */
    public static final String STATUS_EXPIRED = "expired";
    /** Status filter: all follow prizes. */
    public static final String STATUS_ALL = "all";

    /** The page number (1..5000). Required. */
    private Integer pageNo;

    /** The page size (1..100). Required. */
    private Integer pageSize;

    /** The status filter (upcoming / ongoing / expired / all). Required. */
    private String status;

    private GetFollowPrizeListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.status = b.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        m.put("status", status);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageNo == null || pageNo < 1 || pageNo > 5000) {
            throw new IllegalArgumentException("pageNo must be between 1 and 5000: " + pageNo);
        }
        if (pageSize == null || pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100: " + pageSize);
        }
        if (!STATUS_UPCOMING.equals(status) && !STATUS_ONGOING.equals(status)
                && !STATUS_EXPIRED.equals(status) && !STATUS_ALL.equals(status)) {
            throw new IllegalArgumentException(
                    "status must be upcoming, ongoing, expired or all: " + status);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private String status;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public GetFollowPrizeListRequest build() {
            GetFollowPrizeListRequest request = new GetFollowPrizeListRequest(this);
            request.validate();
            return request;
        }
    }
}