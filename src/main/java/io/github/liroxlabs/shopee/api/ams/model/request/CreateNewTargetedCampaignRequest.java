package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.create_new_targeted_campaign}: create a new
 * targeted campaign with a fixed set of items and affiliates.
 */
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

    private CreateNewTargetedCampaignRequest(Builder b) {
        this.campaignName = b.campaignName;
        this.periodStartTime = b.periodStartTime;
        this.periodEndTime = b.periodEndTime;
        this.isSetBudget = b.isSetBudget;
        this.budget = b.budget;
        this.sellerMessage = b.sellerMessage;
        this.itemList = b.itemList;
        this.affiliateList = b.affiliateList;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String campaignName;
        private Long periodStartTime;
        private Long periodEndTime;
        private Boolean isSetBudget;
        private Float budget;
        private String sellerMessage;
        private List<ItemRateEntry> itemList;
        private List<AffiliateIdEntry> affiliateList;

        public Builder campaignName(String campaignName) {
            this.campaignName = campaignName;
            return this;
        }

        public Builder periodStartTime(Long periodStartTime) {
            this.periodStartTime = periodStartTime;
            return this;
        }

        public Builder periodEndTime(Long periodEndTime) {
            this.periodEndTime = periodEndTime;
            return this;
        }

        public Builder isSetBudget(Boolean isSetBudget) {
            this.isSetBudget = isSetBudget;
            return this;
        }

        public Builder budget(Float budget) {
            this.budget = budget;
            return this;
        }

        public Builder sellerMessage(String sellerMessage) {
            this.sellerMessage = sellerMessage;
            return this;
        }

        public Builder itemList(List<ItemRateEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public Builder affiliateList(List<AffiliateIdEntry> affiliateList) {
            this.affiliateList = affiliateList;
            return this;
        }

        public CreateNewTargetedCampaignRequest build() {
            CreateNewTargetedCampaignRequest request =
                    new CreateNewTargetedCampaignRequest(this);
            request.validate();
            return request;
        }
    }
}