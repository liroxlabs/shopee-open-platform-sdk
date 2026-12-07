package io.github.liroxlabs.shopee.api.shop.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop.get_authorised_reseller_brand}
 * ({@code GET /api/v2/shop/get_authorised_reseller_brand}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAuthorisedResellerBrandRequest {

    /** Page number, starting from 1 (default 1). */
    private Integer pageNo = 1;

    /** Maximum entries per page (default 10, maximum 100). */
    private Integer pageSize = 10;

    private GetAuthorisedResellerBrandRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters (null values omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (pageNo != null) {
            m.put("page_no", String.valueOf(pageNo));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        return m;
    }

    /**
     * Validates the request.
     *
     * @throws IllegalArgumentException when paging values are out of range
     */
    public void validate() {
        if (pageNo != null && pageNo < 1) {
            throw new IllegalArgumentException("pageNo must start from 1");
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo = 1;
        private Integer pageSize = 10;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetAuthorisedResellerBrandRequest build() {
            GetAuthorisedResellerBrandRequest request = new GetAuthorisedResellerBrandRequest(this);
            request.validate();
            return request;
        }
    }
}