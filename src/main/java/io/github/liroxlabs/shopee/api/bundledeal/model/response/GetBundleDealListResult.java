package io.github.liroxlabs.shopee.api.bundledeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.bundle_deal.get_bundle_deal_list}
 * ({@code GET /api/v2/bundle_deal/get_bundle_deal_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBundleDealListResult {

    /** The bundle deals of the shop. */
    private List<BundleDealInfoResult> bundleDealList;

    /** Whether there are more bundle deals on the next page. */
    private Boolean more;
}