package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ams.get_recommended_affiliate_list}: the
 * affiliates recommended for the shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RecommendedAffiliateListResult {

    /** The total count of recommended affiliates. */
    private Integer totalCount;

    /** The recommended affiliates. */
    private List<AffiliateEntry> affiliateList;
}