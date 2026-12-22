package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.get_product_level_campaign_setting_info}: the
 * full settings of a set of product campaigns.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductLevelCampaignSettingInfoRequest {

    /** Maximum number of campaign ids per request. */
    public static final int MAX_CAMPAIGN_IDS = 100;

    /**
     * Info type values, comma separated:
     * 1=Common Info, 2=Manual Bidding Info, 3=Auto Bidding Info,
     * 4=Auto Product Ads Info. Required.
     */
    private String infoTypeList;

    /** Campaign ids, comma separated (max 100). Required. */
    private String campaignIdList;

    private GetProductLevelCampaignSettingInfoRequest(String infoTypeList, String campaignIdList) {
        this.infoTypeList = infoTypeList;
        this.campaignIdList = campaignIdList;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("info_type_list", infoTypeList);
        m.put("campaign_id_list", campaignIdList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (infoTypeList == null || infoTypeList.trim().isEmpty()) {
            throw new IllegalArgumentException("infoTypeList is required");
        }
        AdsIdListUtils.validate("campaignIdList", campaignIdList,
                MAX_CAMPAIGN_IDS);
    }
}