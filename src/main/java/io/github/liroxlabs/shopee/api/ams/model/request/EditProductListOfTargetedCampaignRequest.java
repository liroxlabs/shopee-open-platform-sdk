package io.github.liroxlabs.shopee.api.ams.model.request;

import io.github.liroxlabs.shopee.api.ams.model.request.CreateNewTargetedCampaignRequest.ItemRateEntry;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of
 * {@code v2.ams.edit_product_list_of_targeted_campaign}: add, delete or
 * update the items of a targeted campaign.
 */
@Builder(builderClassName = "Builder")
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

    private EditProductListOfTargetedCampaignRequest(
            Long campaignId,
            String editType,
            List<ItemRateEntry> itemList) {
        this.campaignId = campaignId;
        this.editType = editType;
        this.itemList = itemList;
        validate();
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
}