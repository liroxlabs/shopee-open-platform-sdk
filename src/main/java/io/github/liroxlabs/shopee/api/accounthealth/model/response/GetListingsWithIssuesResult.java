package io.github.liroxlabs.shopee.api.accounthealth.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.account_health.get_listings_with_issues}
 * ({@code GET /api/v2/account_health/get_listings_with_issues}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetListingsWithIssuesResult {

    /** The listings with issues. */
    private List<ListingWithIssueEntry> listingList;

    /** Total number of listings with issues. */
    private Integer totalCount;

    /** One listing with an issue. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ListingWithIssueEntry {

        private Long itemId;

        /** 1 = Prohibited, 2 = Counterfeit, 3 = Spam, 4 = Inappropriate, ... */
        private Integer reason;
    }
}