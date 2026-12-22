package io.github.liroxlabs.shopee.api.ams.model.response;

import io.github.liroxlabs.shopee.api.ams.model.common.FailedAffiliateEntry;
import io.github.liroxlabs.shopee.api.ams.model.common.FailedItemEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.ams.create_new_targeted_campaign}. Successful
 * elements are not returned; only the created campaign id and the failed
 * items/affiliates.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateNewTargetedCampaignResult {

    /** The unique key of the created campaign. */
    private Long campaignId;

    /** The items that failed to join the campaign. */
    private List<FailedItemEntry> failItemList;

    /** The affiliates that failed to join the campaign. */
    private List<FailedAffiliateEntry> failAffiliateList;

    /** One failed item with the error details. */

    /** One failed affiliate with the error details. */
}
