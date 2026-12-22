package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * The affiliate block of a livestream item (shared by the item list,
 * item set, liked and recent item responses).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class LivestreamAffiliateInfoEntry {

    /** The affiliate commission rate. */
    private Double commissionRate;

    /** Whether the item is in an affiliate campaign. */
    private Boolean isCampaign;

    /** The name of the campaign MCN. */
    private String campaignMcnName;

    /** Campaign start time (unix seconds). */
    private Long campaignStartTime;

    /** Campaign end time (unix seconds). */
    private Long campaignEndTime;

    public LivestreamAffiliateInfoEntry(Double commissionRate, Boolean isCampaign,
                                        String campaignMcnName, Long campaignStartTime,
                                        Long campaignEndTime) {
        this.commissionRate = commissionRate;
        this.isCampaign = isCampaign;
        this.campaignMcnName = campaignMcnName;
        this.campaignStartTime = campaignStartTime;
        this.campaignEndTime = campaignEndTime;
    }
}