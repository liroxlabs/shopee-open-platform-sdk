package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of
 * {@code v2.ams.batch_remove_products_open_campaign_setting}: remove a batch
 * of products (at most 50) from their open campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchRemoveProductsOpenCampaignSettingRequest {

    /** Maximum number of campaign ids per call. */
    public static final int MAX_CAMPAIGN_IDS = 50;

    /** Open campaign ids of the products to remove (1..50). */
    private List<Long> campaignIds;

    private BatchRemoveProductsOpenCampaignSettingRequest(Builder b) {
        this.campaignIds = b.campaignIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("campaign_ids", campaignIds);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (campaignIds == null || campaignIds.isEmpty()) {
            throw new IllegalArgumentException("campaignIds is required");
        }
        if (campaignIds.size() > MAX_CAMPAIGN_IDS) {
            throw new IllegalArgumentException(
                    "campaignIds must contain at most " + MAX_CAMPAIGN_IDS + " ids");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<Long> campaignIds;

        public Builder campaignIds(List<Long> campaignIds) {
            this.campaignIds = campaignIds;
            return this;
        }

        public BatchRemoveProductsOpenCampaignSettingRequest build() {
            BatchRemoveProductsOpenCampaignSettingRequest request =
                    new BatchRemoveProductsOpenCampaignSettingRequest(this);
            request.validate();
            return request;
        }
    }
}