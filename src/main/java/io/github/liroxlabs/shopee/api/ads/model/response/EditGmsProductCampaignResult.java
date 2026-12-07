package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.edit_gms_product_campaign}: the edited GMS
 * campaign id.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditGmsProductCampaignResult {

    /** The edited GMS campaign id. */
    private Long campaignId;
}