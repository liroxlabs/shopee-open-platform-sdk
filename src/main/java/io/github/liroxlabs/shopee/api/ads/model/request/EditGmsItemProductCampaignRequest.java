package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.edit_gms_item_product_campaign}: adds or
 * removes items from a GMS product campaign.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditGmsItemProductCampaignRequest {

    /** Applicable values of {@code edit_action}. */
    public static final List<String> EDIT_ACTIONS =
            Arrays.asList("add", "remove");

    /** Minimum and maximum item ids per request. */
    public static final int MIN_ITEM_IDS = 1;
    public static final int MAX_ITEM_IDS = 30;

    /** The GMS campaign id. */
    private Long campaignId;

    /** Action: add or remove. Required. */
    private String editAction;

    /** Item ids to add or remove (1-30). Required. */
    private List<Long> itemIdList;

    private EditGmsItemProductCampaignRequest(Builder b) {
        this.campaignId = b.campaignId;
        this.editAction = b.editAction;
        this.itemIdList = b.itemIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        if (campaignId != null) {
            m.put("campaign_id", campaignId);
        }
        m.put("edit_action", editAction);
        m.put("item_id_list", itemIdList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (editAction == null || !EDIT_ACTIONS.contains(editAction)) {
            throw new IllegalArgumentException(
                    "editAction must be one of " + EDIT_ACTIONS + ": "
                            + editAction);
        }
        if (itemIdList == null
                || itemIdList.size() < MIN_ITEM_IDS
                || itemIdList.size() > MAX_ITEM_IDS) {
            throw new IllegalArgumentException("itemIdList must contain "
                    + MIN_ITEM_IDS + "-" + MAX_ITEM_IDS + " entries: "
                    + (itemIdList == null ? null : itemIdList.size()));
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long campaignId;
        private String editAction;
        private List<Long> itemIdList;

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public Builder editAction(String editAction) {
            this.editAction = editAction;
            return this;
        }

        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public EditGmsItemProductCampaignRequest build() {
            EditGmsItemProductCampaignRequest request =
                    new EditGmsItemProductCampaignRequest(this);
            request.validate();
            return request;
        }
    }
}