package io.github.liroxlabs.shopee.api.bundledeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Full bundle deal info, shared by {@code v2.bundle_deal.get_bundle_deal},
 * {@code update_bundle_deal} and the
 * {@code get_bundle_deal_list} list entries.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BundleDealInfoResult {

    private Long bundleDealId;

    /** Title of the bundle deal. */
    private String name;

    private Long startTime;

    private Long endTime;

    /** The pricing model of the bundle deal. */
    private BundleDealRuleResult bundleDealRule;

    /** Max number of bundle deals a buyer can get. */
    private Integer purchaseLimit;
}