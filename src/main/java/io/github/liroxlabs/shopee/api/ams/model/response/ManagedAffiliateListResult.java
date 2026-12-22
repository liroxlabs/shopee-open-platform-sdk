package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ams.get_managed_affiliate_list}: the affiliates the
 * seller manages for targeted campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ManagedAffiliateListResult {

    /** The total count of managed affiliates. */
    private Integer totalCount;

    /** The managed affiliates. */
    private List<AffiliateEntry> affiliateList;
}