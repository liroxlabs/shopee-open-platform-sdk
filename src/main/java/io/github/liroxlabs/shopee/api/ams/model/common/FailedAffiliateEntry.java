package io.github.liroxlabs.shopee.api.ams.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the ams module.

 * <p>Extracted from identical nested definitions: CreateNewTargetedCampaignResult, EditAffiliateListOfTargetedCampaignResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FailedAffiliateEntry {

    /** Affiliate ID. */
    private Long affiliateId;

    /** Failure error code. */
    private String failError;

    /** Failure message. */
    private String failMessage;

    public FailedAffiliateEntry() {
    }
}
