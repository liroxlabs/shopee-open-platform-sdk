package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ams.query_affiliate_list}: the affiliate details
 * matched by the query.
 *
 * <p>The doc sample carries {@code affiliate_list} as a single object; the
 * SDK normalizes it to a list, so both shapes deserialize.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryAffiliateListResult {

    /** The total count of affiliates matched by the query. */
    private Integer totalCount;

    /** The matched affiliates. */
    private List<AffiliateEntry> affiliateList;
}