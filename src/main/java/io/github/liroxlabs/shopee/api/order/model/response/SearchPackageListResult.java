package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.order.search_package_list} (the {@code response} object).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchPackageListResult {

    /** The packages of this page. */
    private List<SearchPackageItem> packagesList;

    /** Pagination info of this page. */
    private Pagination pagination;

    /** The sort actually applied (mirrors the request). */
    private Sort sort;

    /** One unshipped package found by the search. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SearchPackageItem {

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** Shopee's unique identifier for the package under the order. */
        private String packageNumber;

        /** The identity of the logistics channel. */
        private Integer logisticsChannelId;

        /** Pass through to the next step of Mass ArrangeShipment. */
        private String productLocationId;

        /** [Only for TW 30029 channel] Sorting group value of the package. */
        private String sortingGroup;

        /**
         * Only effective when the package status is LOGISTICS_READY:
         * true = shipment already arranged (no duplicate action needed).
         */
        private Boolean isShipmentArranged;
    }

    /** Pagination info (cursor based). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Pagination {

        /** Total packages that match the query. */
        private Long totalCount;

        /** Cursor to pass as {@code pagination.cursor} in the next call. */
        private String nextCursor;

        /** Whether this is the last page. */
        private Boolean more;
    }

    /** The sort actually applied. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Sort {

        /** As the request: 1 ShipByDate, 2 CreateDate, 3 ConfirmedDate. */
        private Integer sortType;

        /** As the request: ascending or not (note: the response key is {@code is_asc}). */
        private Boolean isAsc;
    }
}