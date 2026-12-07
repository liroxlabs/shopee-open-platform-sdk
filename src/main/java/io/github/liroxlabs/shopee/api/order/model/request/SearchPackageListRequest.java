package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.api.common.Pagination;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.order.search_package_list}
 * ({@code POST /api/v2/order/search_package_list}).
 *
 * <p>Searches the packages that have not been SHIPPED, with filters and
 * sorting. Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}):
 * <ul>
 *   <li>{@code pagination} required</li>
 *   <li>{@code pagination.page_size} between 1 and 100</li>
 * </ul>
 */
@Getter
@ToString
@EqualsAndHashCode
public final class SearchPackageListRequest {

    private final SearchPackageFilter filter;
    private final Pagination pagination;
    private final SearchPackageSort sort;

    private SearchPackageListRequest(Builder b) {
        this.filter = b.filter;
        this.pagination = b.pagination;
        this.sort = b.sort;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    /** Validates the required fields. */
    public void validate() {
        if (pagination == null) {
            throw new IllegalArgumentException("pagination is required");
        }
        if (pagination.getPageSize() == null
                || pagination.getPageSize() < 1 || pagination.getPageSize() > 100) {
            throw new IllegalArgumentException("pagination.pageSize must be between 1 and 100");
        }
    }

    public static final class Builder {

        private SearchPackageFilter filter;
        private Pagination pagination;
        private SearchPackageSort sort;

        /** Optional filters (all filter fields themselves are optional). */
        public Builder filter(SearchPackageFilter filter) {
            this.filter = filter;
            return this;
        }

        /** Required: page size (1-100) and the optional cursor. */
        public Builder pagination(Pagination pagination) {
            this.pagination = pagination;
            return this;
        }

        /** Optional sort (defaults: ShipByDate ascending). */
        public Builder sort(SearchPackageSort sort) {
            this.sort = sort;
            return this;
        }

        public SearchPackageListRequest build() {
            SearchPackageListRequest request = new SearchPackageListRequest(this);
            request.validate();
            return request;
        }
    }
}