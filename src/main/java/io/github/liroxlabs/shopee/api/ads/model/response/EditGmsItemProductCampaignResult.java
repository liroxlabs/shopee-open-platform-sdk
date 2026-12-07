package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.edit_gms_item_product_campaign}: the GMS
 * campaign id the item ids were added to or removed from.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditGmsItemProductCampaignResult {

    /** The affected GMS campaign id. */
    private Long campaignId;
}