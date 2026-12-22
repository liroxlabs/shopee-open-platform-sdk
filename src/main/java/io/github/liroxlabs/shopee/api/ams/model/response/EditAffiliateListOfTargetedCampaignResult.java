package io.github.liroxlabs.shopee.api.ams.model.response;

import io.github.liroxlabs.shopee.api.ams.model.common.FailedAffiliateEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of
 * {@code v2.ams.edit_affiliate_list_of_targeted_campaign}. Successful
 * affiliates are not returned; only the failed ones.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditAffiliateListOfTargetedCampaignResult {

    /** The affiliates that failed to be edited. */
    private List<FailedAffiliateEntry> failAffiliateList;

    /** One failed affiliate with the error details. */
}
