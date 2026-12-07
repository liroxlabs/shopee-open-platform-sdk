package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code filter} object of {@code v2.order.search_package_list}.
 * All fields are optional; null fields are not sent (the API applies its own
 * defaults, e.g. {@code package_status=2}, {@code fulfillment_type=2}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchPackageFilter {

    /**
     * Package status filter. Applicable values: 0 All, 1 Pending, 2 ToProcess
     * (default), 3 Processed.
     */
    private Integer packageStatus;

    /** List of product_location_id: filter the packages under specific warehouses. */
    private java.util.List<String> productLocationIds;

    /** List of logistics_channel_id: filter the packages under specific logistics channels. */
    private java.util.List<Integer> logisticsChannelIds;

    /**
     * Fulfilment filter. Applicable values: 0 None (default: not applied),
     * 1 Shopee, 2 Seller (default).
     */
    private Integer fulfillmentType;

    /** Filter the packages under invoice_pending (default false). */
    private Boolean invoicePending;

    /**
     * [Only for TW 30029 channel] Sorting group of the parcel.
     * Only available for packages with package_status=3 and
     * logistics_channel_id=30029. Applicable values: 0 All, 1 North, 2 South.
     */
    private Integer sortingGroup;

    /**
     * Order type filter. Applicable values: 0 All (default), 1 Regular Order,
     * 2 Instant Order. For VN shops, 2 returns both Instant Delivery and
     * Same-day Delivery packages.
     */
    private Integer orderType;

    /**
     * Pre-order status filter. Applicable values: 0 All (default), 1 Pre-Order,
     * 2 Non Pre-Order.
     */
    private Integer isPreOrder;

    /**
     * Shipping priority filter. For MY/PH/TW/TH and VN Preferred/Mall shops:
     * 0 All (default), 1 Overdue, 2 Ship by Today, 3 Ship by Tomorrow.
     * For other shops: 0 All (default), 1 Overdue, 2 Within 24h, 3 Beyond 24h.
     */
    private Integer shippingPriority;
}