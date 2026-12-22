package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.ams.create_new_targeted_campaign}: create a new
 * targeted campaign with a fixed set of items and affiliates.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateNewTargetedCampaignRequest {

    /** The name of the campaign. */
    private String campaignName;

    /** Campaign period start time, in seconds. */
    private Long periodStartTime;

    /**
     * Campaign period end time, in seconds; 32503651199 (2999-12-31
     * 23:59:59) means no limit.
     */
    private Long periodEndTime;

    /** Budget allocation toggle (not supported in TH). */
    private Boolean isSetBudget;

    /** Budget value of the campaign (not supported in TH). */
    private Float budget;

    /** The message displayed to the affiliates. */
    private String sellerMessage;

    /** Items associated with the campaign (required, non-empty). */
    private List<ItemRateEntry> itemList;

    /** Affiliates associated with the campaign (required, non-empty). */
    private List<AffiliateIdEntry> affiliateList;

    private CreateNewTargetedCampaignRequest(
            String campaignName,
            Long periodStartTime,
            Long periodEndTime,
            Boolean isSetBudget,
            Float budget,
            String sellerMessage,
            List<ItemRateEntry> itemList,
            List<AffiliateIdEntry> affiliateList) {
        this.campaignName = campaignName;
        this.periodStartTime = periodStartTime;
        this.periodEndTime = periodEndTime;
        this.isSetBudget = isSetBudget;
        this.budget = budget;
        this.sellerMessage = sellerMessage;
        this.itemList = itemList;
        this.affiliateList = affiliateList;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("campaign_name", campaignName);
        m.put("period_start_time", periodStartTime);
        m.put("period_end_time", periodEndTime);
        m.put("is_set_budget", isSetBudget);
        m.put("budget", budget);
        m.put("seller_message", sellerMessage);
        m.put("item_list", itemList);
        m.put("affiliate_list", affiliateList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (campaignName == null || campaignName.trim().isEmpty()) {
            throw new IllegalArgumentException("campaignName is required");
        }
        if (periodStartTime == null) {
            throw new IllegalArgumentException("periodStartTime is required");
        }
        if (periodEndTime == null) {
            throw new IllegalArgumentException("periodEndTime is required");
        }
        if (isSetBudget == null) {
            throw new IllegalArgumentException("isSetBudget is required");
        }
        if (budget == null || budget < 0f) {
            throw new IllegalArgumentException("budget is required and must not be negative");
        }
        if (sellerMessage == null || sellerMessage.trim().isEmpty()) {
            throw new IllegalArgumentException("sellerMessage is required");
        }
        if (itemList == null || itemList.isEmpty()) {
            throw new IllegalArgumentException("itemList is required");
        }
        for (ItemRateEntry entry : itemList) {
            if (entry.getItemId() == null) {
                throw new IllegalArgumentException("itemList[].itemId is required");
            }
            if (entry.getRate() == null || entry.getRate() <= 0f) {
                throw new IllegalArgumentException(
                        "itemList[].rate is required and must be positive");
            }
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

    /** One item of the campaign with its commission rate. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemRateEntry {

        /** The item id. */
        private Long itemId;

        /** Commission rate of the item; 1.1 means 1.1%. */
        private Float rate;

        public ItemRateEntry() {
        }

        public ItemRateEntry(Long itemId, Float rate) {
            this.itemId = itemId;
            this.rate = rate;
        }
    }

    /** One affiliate of the campaign. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AffiliateIdEntry {

        /** The unique key of the affiliate. */
        private Long affiliateId;

        public AffiliateIdEntry() {
        }

        public AffiliateIdEntry(Long affiliateId) {
            this.affiliateId = affiliateId;
        }
    }
}