package io.github.liroxlabs.shopee.api.ads.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.get_product_level_campaign_id_list}: a paged
 * list of the shop's product-level campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductLevelCampaignIdListResult {

    /** Shopee's unique identifier for a shop. */
    private Long shopId;

    /** Region the shop belongs to. */
    private String region;

    /** Indicates there are more campaigns on the next page. */
    private Boolean hasNextPage;

    /** The list of campaigns. */
    private List<CampaignIdEntry> campaignList;

    /** One campaign id entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class CampaignIdEntry {

        /** Ad type: auto or manual. */
        private String adType;

        /** The unique id per campaign. */
        private Long campaignId;
    }
}