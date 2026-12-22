package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.ads.edit_manual_product_ad_keywords}: adds,
 * deletes, restores or re-bids the keywords of a manual product ad.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditManualProductAdKeywordsRequest {

    /** Applicable values of {@code edit_action} on a keyword. */
    public static final List<String> EDIT_ACTIONS = Arrays.asList(
            "add", "delete", "restore", "change_bid_price",
            "change_match_type");

    /** Applicable values of {@code match_type} on keywords. */
    public static final List<String> MATCH_TYPES =
            Arrays.asList("exact", "broad");

    /** A random string used to prevent duplicate ads. Required. */
    private String referenceId;

    /** The unique identifier for a campaign. Required. */
    private Long campaignId;

    /** Keyword edits to apply; at least one. Required. */
    private List<KeywordEditEntry> selectedKeywords;

    private EditManualProductAdKeywordsRequest(Builder b) {
        this.referenceId = b.referenceId;
        this.campaignId = b.campaignId;
        this.selectedKeywords = b.selectedKeywords;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("reference_id", referenceId);
        m.put("campaign_id", campaignId);
        m.put("selected_keywords", selectedKeywords);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (referenceId == null || referenceId.trim().isEmpty()) {
            throw new IllegalArgumentException("referenceId is required");
        }
        if (campaignId == null) {
            throw new IllegalArgumentException("campaignId is required");
        }
        if (selectedKeywords == null || selectedKeywords.isEmpty()) {
            throw new IllegalArgumentException(
                    "selectedKeywords must contain at least one entry");
        }
        for (KeywordEditEntry keyword : selectedKeywords) {
            if (keyword == null
                    || keyword.getEditAction() == null
                    || !EDIT_ACTIONS.contains(keyword.getEditAction())) {
                throw new IllegalArgumentException(
                        "selectedKeywords[].editAction must be one of "
                                + EDIT_ACTIONS + ": "
                                + (keyword == null ? null
                                        : keyword.getEditAction()));
            }
            if (keyword.getKeyword() == null
                    || keyword.getKeyword().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "selectedKeywords[].keyword is required");
            }
            if (keyword.getMatchType() != null
                    && !MATCH_TYPES.contains(keyword.getMatchType())) {
                throw new IllegalArgumentException(
                        "selectedKeywords[].matchType must be one of "
                                + MATCH_TYPES + ": "
                                + keyword.getMatchType());
            }
            if (keyword.getBidPricePerClick() != null
                    && keyword.getBidPricePerClick() <= 0) {
                throw new IllegalArgumentException(
                        "selectedKeywords[].bidPricePerClick must be > 0: "
                                + keyword.getBidPricePerClick());
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String referenceId;
        private Long campaignId;
        private List<KeywordEditEntry> selectedKeywords;

        public Builder referenceId(String referenceId) {
            this.referenceId = referenceId;
            return this;
        }

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public Builder selectedKeywords(List<KeywordEditEntry> keywords) {
            this.selectedKeywords = keywords;
            return this;
        }

        public EditManualProductAdKeywordsRequest build() {
            EditManualProductAdKeywordsRequest request =
                    new EditManualProductAdKeywordsRequest(this);
            request.validate();
            return request;
        }
    }

    /** A keyword edit of an existing manual product ad. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class KeywordEditEntry {

        /**
         * Update behaviour: add, delete, restore, change_bid_price or
         * change_match_type.
         */
        private String editAction;

        /** Bid keyword for the campaign. */
        private String keyword;

        /** Match type: exact or broad; required if changing match type. */
        private String matchType;

        /** Bid price; required if changing bid price. */
        private Double bidPricePerClick;

        public KeywordEditEntry() {
        }

        public KeywordEditEntry(String editAction, String keyword,
                                String matchType, Double bidPricePerClick) {
            this.editAction = editAction;
            this.keyword = keyword;
            this.matchType = matchType;
            this.bidPricePerClick = bidPricePerClick;
        }
    }
}