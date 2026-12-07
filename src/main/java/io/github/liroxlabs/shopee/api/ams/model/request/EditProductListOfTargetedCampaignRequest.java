package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.ams.model.request.CreateNewTargetedCampaignRequest.ItemRateEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of
 * {@code v2.ams.edit_product_list_of_targeted_campaign}: add, delete or
 * update the items of a targeted campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditProductListOfTargetedCampaignRequest {

    /** Applicable values of {@code edit_type}. */
    public static final List<String> EDIT_TYPES =
            Arrays.asList("add", "delete", "update");

    /** The campaign id to update. */
    private Long campaignId;

    /** Edit type: add, delete or update. */
    private String editType;

    /** The items to modify (required, non-empty). */
    private List<ItemRateEntry> itemList;

    private EditProductListOfTargetedCampaignRequest(Builder b) {
        this.campaignId = b.campaignId;
        this.editType = b.editType;
        this.itemList = b.itemList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("campaign_id", campaignId);
        m.put("edit_type", editType);
        m.put("item_list", itemList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (campaignId == null) {
            throw new IllegalArgumentException("campaignId is required");
        }
        if (editType == null || !EDIT_TYPES.contains(editType)) {
            throw new IllegalArgumentException(
                    "editType must be add, delete or update: " + editType);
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
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long campaignId;
        private String editType;
        private List<ItemRateEntry> itemList;

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public Builder editType(String editType) {
            this.editType = editType;
            return this;
        }

        public Builder itemList(List<ItemRateEntry> itemList) {
            this.itemList = itemList;
            return this;
        }

        public EditProductListOfTargetedCampaignRequest build() {
            EditProductListOfTargetedCampaignRequest request =
                    new EditProductListOfTargetedCampaignRequest(this);
            request.validate();
            return request;
        }
    }
}