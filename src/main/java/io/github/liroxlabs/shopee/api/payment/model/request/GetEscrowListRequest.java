package io.github.liroxlabs.shopee.api.payment.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.get_escrow_list}
 * ({@code GET /api/v2/payment/get_escrow_list}).
 */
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

    private GetEscrowListRequest(Builder b) {
        this.releaseTimeFrom = b.releaseTimeFrom;
        this.releaseTimeTo = b.releaseTimeTo;
        this.pageSize = b.pageSize;
        this.pageNo = b.pageNo;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long releaseTimeFrom;
        private Long releaseTimeTo;
        private Long pageSize;
        private Long pageNo;

        public Builder releaseTimeFrom(Long releaseTimeFrom) {
            this.releaseTimeFrom = releaseTimeFrom;
            return this;
        }

        public Builder releaseTimeTo(Long releaseTimeTo) {
            this.releaseTimeTo = releaseTimeTo;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder pageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public GetEscrowListRequest build() {
            GetEscrowListRequest request = new GetEscrowListRequest(this);
            request.validate();
            return request;
        }
    }
}