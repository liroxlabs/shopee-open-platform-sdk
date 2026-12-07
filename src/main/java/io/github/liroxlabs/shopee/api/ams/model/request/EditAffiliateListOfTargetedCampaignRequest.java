package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.ams.model.request.CreateNewTargetedCampaignRequest.AffiliateIdEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of
 * {@code v2.ams.edit_affiliate_list_of_targeted_campaign}: add or delete
 * the affiliates of a targeted campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditAffiliateListOfTargetedCampaignRequest {

    /** Applicable values of {@code edit_type}. */
    public static final List<String> EDIT_TYPES =
            Arrays.asList("add", "delete");

    /** The campaign id to update. */
    private Long campaignId;

    /** Edit type: add or delete. */
    private String editType;

    /** The affiliates to modify (required, non-empty). */
    private List<AffiliateIdEntry> affiliateList;

    private EditAffiliateListOfTargetedCampaignRequest(Builder b) {
        this.campaignId = b.campaignId;
        this.editType = b.editType;
        this.affiliateList = b.affiliateList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("campaign_id", campaignId);
        m.put("edit_type", editType);
        m.put("affiliate_list", affiliateList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (campaignId == null) {
            throw new IllegalArgumentException("campaignId is required");
        }
        if (editType == null || !EDIT_TYPES.contains(editType)) {
            throw new IllegalArgumentException(
                    "editType must be add or delete: " + editType);
        }
        if (affiliateList == null || affiliateList.isEmpty()) {
            throw new IllegalArgumentException("affiliateList is required");
        }
        for (AffiliateIdEntry entry : affiliateList) {
            if (entry.getAffiliateId() == null) {
                throw new IllegalArgumentException("affiliateList[].affiliateId is required");
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long campaignId;
        private String editType;
        private List<AffiliateIdEntry> affiliateList;

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public Builder editType(String editType) {
            this.editType = editType;
            return this;
        }

        public Builder affiliateList(List<AffiliateIdEntry> affiliateList) {
            this.affiliateList = affiliateList;
            return this;
        }

        public EditAffiliateListOfTargetedCampaignRequest build() {
            EditAffiliateListOfTargetedCampaignRequest request =
                    new EditAffiliateListOfTargetedCampaignRequest(this);
            request.validate();
            return request;
        }
    }
}