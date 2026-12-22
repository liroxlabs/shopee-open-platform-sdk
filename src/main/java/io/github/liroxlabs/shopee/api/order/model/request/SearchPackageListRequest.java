package io.github.liroxlabs.shopee.api.order.model.request;

import io.github.liroxlabs.shopee.api.common.Pagination;
import lombok.Builder;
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
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class SearchPackageListRequest {

    private final SearchPackageFilter filter;
    private final Pagination pagination;
    private final SearchPackageSort sort;

    private SearchPackageListRequest(
            final SearchPackageFilter filter,
            final Pagination pagination,
            final SearchPackageSort sort) {
        this.filter = filter;
        this.pagination = pagination;
        this.sort = sort;
        validate();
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
}