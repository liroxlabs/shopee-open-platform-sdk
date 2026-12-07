package io.github.liroxlabs.shopee.api.publicapi.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.public.get_merchants_by_partner}: lists the
 * merchants authorized to the partner, paginated.
 *
 * <p>This is a public (unscoped) endpoint.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMerchantsByPartnerRequest {

    /** The page number, starting from 1. Required. */
    private Integer pageNo;

    /** The maximum entries per page (1..100). Required. */
    private Integer pageSize;

    private GetMerchantsByPartnerRequest(Builder b) {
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
            throw new IllegalArgumentException("pageNo is required and must be >= 1: " + pageNo);
        }
        if (pageSize == null || pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100: " + pageSize);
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

        public GetMerchantsByPartnerRequest build() {
            GetMerchantsByPartnerRequest request = new GetMerchantsByPartnerRequest(this);
            request.validate();
            return request;
        }
    }
}