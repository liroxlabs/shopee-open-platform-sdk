package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.create_gms_product_campaign}: the created GMS
 * campaign id.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateGmsProductCampaignResult {

    /** The created GMS campaign id. */
    private Long campaignId;
}