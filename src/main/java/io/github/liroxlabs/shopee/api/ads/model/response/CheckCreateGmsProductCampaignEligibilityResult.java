package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.check_create_gms_product_campaign_eligibility}:
 * whether the seller can create a GMS campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CheckCreateGmsProductCampaignEligibilityResult {

    /** Indicates if the seller is eligible to create a GMS campaign. */
    private Boolean isEligible;

    /**
     * Reason when not eligible, e.g. {@code active_campaign},
     * {@code exclusive_with_other_campaign}.
     */
    private String reason;
}