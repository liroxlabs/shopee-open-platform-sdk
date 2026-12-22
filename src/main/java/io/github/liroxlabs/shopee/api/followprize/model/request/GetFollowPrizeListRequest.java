package io.github.liroxlabs.shopee.api.followprize.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.follow_prize.get_follow_prize_list}: lists the
 * follow prize campaigns of a shop, filtered by status.
 */
@Builder(builderClassName = "Builder")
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

    private GetFollowPrizeListRequest(Integer pageNo, Integer pageSize, String status) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.status = status;
        validate();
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
}