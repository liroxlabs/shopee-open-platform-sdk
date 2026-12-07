package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code sort} object of {@code v2.order.search_package_list}.
 * Both fields are optional; the API default is
 * {@code sort_type=1 (ShipByDate), ascending=true}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchPackageSort {

    /** Which field to sort by. Applicable values: 1 ShipByDate (default), 2 CreateDate, 3 ConfirmedDate. */
    private Integer sortType;

    /** Ascending (default true) or descending. */
    private Boolean ascending;
}