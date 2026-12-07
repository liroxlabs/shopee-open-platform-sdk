package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_managed_affiliate_list}: list the affiliates
 * the seller is managing (white-listed) for targeted campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetManagedAffiliateListRequest {

    /** Maximum page size per call. */
    public static final int MAX_PAGE_SIZE = 100;

    /** Page number, starting from 1 (required). */
    private Integer pageNo;

    /** Page size (required, 1..100). */
    private Integer pageSize;

    private GetManagedAffiliateListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (>= 1)");
        }
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
        if (pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be at most " + MAX_PAGE_SIZE);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetManagedAffiliateListRequest build() {
            GetManagedAffiliateListRequest request =
                    new GetManagedAffiliateListRequest(this);
            request.validate();
            return request;
        }
    }
}