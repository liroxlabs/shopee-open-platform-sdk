package io.github.liroxlabs.shopee.api.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request-side pagination of Shopee v2 list/search APIs that take a nested
 * {@code pagination} object: {@code page_size} plus an optional
 * {@code cursor}.
 *
 * <p>Shared across API modules (first user: {@code v2.order.search_package_list}).
 * Per-endpoint limits (e.g. page_size 1-100) are enforced by the request
 * DTO's {@code validate()}, not here.
 * @author lizhibao
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Pagination {

    /** Entries per page (range per endpoint, e.g. 1-100). */
    private Integer pageSize;

    /** Starting entry of this call (first call: null or ""). */
    private String cursor;
}
