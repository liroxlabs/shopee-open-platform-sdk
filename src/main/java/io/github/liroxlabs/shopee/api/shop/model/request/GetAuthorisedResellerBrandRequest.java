package io.github.liroxlabs.shopee.api.shop.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop.get_authorised_reseller_brand}
 * ({@code GET /api/v2/shop/get_authorised_reseller_brand}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAuthorisedResellerBrandRequest {

    /** Page number, starting from 1 (default 1). */
    @Builder.Default
    private Integer pageNo = 1;

    /** Maximum entries per page (default 10, maximum 100). */
    @Builder.Default
    private Integer pageSize = 10;

    private GetAuthorisedResellerBrandRequest(Integer pageNo, Integer pageSize) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        validate();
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
}