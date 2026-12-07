package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Shared entry of the campaign id list responses
 * ({@code v2.ads.create_manual_product_ads} and
 * {@code v2.ads.edit_manual_product_ads}): the id of a created/updated
 * campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AdsCampaignIdEntry {

    /** The unique identifier for a campaign. */
    private Long campaignId;
}