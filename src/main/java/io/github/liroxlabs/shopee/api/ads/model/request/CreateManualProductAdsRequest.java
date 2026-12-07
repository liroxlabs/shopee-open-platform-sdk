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
 * Request of {@code v2.ads.create_manual_product_ads}: creates a product
 * ad for a single product, in auto or manual bidding mode.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateManualProductAdsRequest {

    /** Applicable values of {@code bidding_method}. */
    public static final List<String> BIDDING_METHODS =
            Arrays.asList("auto", "manual");

    /** Applicable values of {@code match_type} on keywords. */
    public static final List<String> MATCH_TYPES =
            Arrays.asList("exact", "broad");

    /** Applicable values of {@code location} on discovery ads. */
    public static final List<String> DISCOVERY_LOCATIONS = Arrays.asList(
            "daily_discover", "you_may_also_like");

    /** Applicable values of {@code smart_creative_setting}. */
    public static final List<String> SMART_CREATIVE_SETTINGS = Arrays.asList(
            "", "default", "on", "off");

    /** A random string used to prevent duplicate ads. Required. */
    private String referenceId;

    /** The budget set for the ad. Required. */
    private Double budget;

    /** Start date (DD-MM-YYYY); pass today's date for an unlimited start. Required. */
    private String startDate;

    /** End date (DD-MM-YYYY); leave empty for an unlimited campaign. */
    private String endDate;

    /** Bidding method: auto or manual. Required. */
    private String biddingMethod;

    /** Product id. Required. */
    private Long itemId;

    /** ROAS target for auto bidding; 0 disables GMV Max / ROI. */
    private Double roasTarget;

    /** Selected keywords; required for manual bidding mode. */
    private List<KeywordEntry> selectedKeywords;

    /** The location settings for manual bidding method. */
    private List<DiscoveryLocationEntry> discoveryAdsLocations;

    /** Enhanced CPC functionality toggle. */
    private Boolean enhancedCpc;

    /**
     * Smart creative mode: "", default, on or off. Empty string is treated
     * as default.
     */
    private String smartCreativeSetting;

    private CreateManualProductAdsRequest(Builder b) {
        this.referenceId = b.referenceId;
        this.budget = b.budget;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.biddingMethod = b.biddingMethod;
        this.itemId = b.itemId;
        this.roasTarget = b.roasTarget;
        this.selectedKeywords = b.selectedKeywords;
        this.discoveryAdsLocations = b.discoveryAdsLocations;
        this.enhancedCpc = b.enhancedCpc;
        this.smartCreativeSetting = b.smartCreativeSetting;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("reference_id", referenceId);
        m.put("budget", budget);
        m.put("start_date", startDate);
        if (endDate != null) {
            m.put("end_date", endDate);
        }
        m.put("bidding_method", biddingMethod);
        m.put("item_id", itemId);
        if (roasTarget != null) {
            m.put("roas_target", roasTarget);
        }
        if (selectedKeywords != null) {
            m.put("selected_keywords", selectedKeywords);
        }
        if (discoveryAdsLocations != null) {
            m.put("discovery_ads_locations", discoveryAdsLocations);
        }
        if (enhancedCpc != null) {
            m.put("enhanced_cpc", enhancedCpc);
        }
        if (smartCreativeSetting != null) {
            m.put("smart_creative_setting", smartCreativeSetting);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (referenceId == null || referenceId.trim().isEmpty()) {
            throw new IllegalArgumentException("referenceId is required");
        }
        if (budget == null || budget <= 0) {
            throw new IllegalArgumentException("budget is required: " + budget);
        }
        AdsDateUtils.validate("startDate", startDate);
        if (endDate != null) {
            AdsDateUtils.validate("endDate", endDate);
        }
        if (biddingMethod == null || !BIDDING_METHODS.contains(biddingMethod)) {
            throw new IllegalArgumentException(
                    "biddingMethod must be one of " + BIDDING_METHODS
                            + ": " + biddingMethod);
        }
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (roasTarget != null && roasTarget < 0) {
            throw new IllegalArgumentException(
                    "roasTarget must be >= 0: " + roasTarget);
        }
        if (selectedKeywords != null) {
            for (KeywordEntry keyword : selectedKeywords) {
                validateKeywordEntry(keyword);
            }
        }
        if (discoveryAdsLocations != null) {
            for (DiscoveryLocationEntry location : discoveryAdsLocations) {
                validateDiscoveryEntry(location);
            }
        }
        if (smartCreativeSetting != null
                && !SMART_CREATIVE_SETTINGS.contains(smartCreativeSetting)) {
            throw new IllegalArgumentException(
                    "smartCreativeSetting must be one of "
                            + SMART_CREATIVE_SETTINGS + ": "
                            + smartCreativeSetting);
        }
    }

    static void validateKeywordEntry(KeywordEntry keyword) {
        if (keyword == null
                || keyword.getKeyword() == null
                || keyword.getKeyword().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "selectedKeywords[].keyword is required");
        }
        if (keyword.getMatchType() == null
                || !MATCH_TYPES.contains(keyword.getMatchType())) {
            throw new IllegalArgumentException(
                    "selectedKeywords[].matchType must be one of "
                            + MATCH_TYPES + ": " + keyword.getMatchType());
        }
        if (keyword.getBidPricePerClick() == null
                || keyword.getBidPricePerClick() <= 0) {
            throw new IllegalArgumentException(
                    "selectedKeywords[].bidPricePerClick is required: "
                            + keyword.getBidPricePerClick());
        }
    }

    static void validateDiscoveryEntry(DiscoveryLocationEntry location) {
        if (location == null
                || location.getLocation() == null
                || !DISCOVERY_LOCATIONS.contains(location.getLocation())) {
            throw new IllegalArgumentException(
                    "discoveryAdsLocations[].location must be one of "
                            + DISCOVERY_LOCATIONS + ": "
                            + (location == null ? null
                                    : location.getLocation()));
        }
        if (location.getBidPrice() == null
                || location.getBidPrice() <= 0) {
            throw new IllegalArgumentException(
                    "discoveryAdsLocations[].bidPrice is required: "
                            + (location == null ? null
                                    : location.getBidPrice()));
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String referenceId;
        private Double budget;
        private String startDate;
        private String endDate;
        private String biddingMethod;
        private Long itemId;
        private Double roasTarget;
        private List<KeywordEntry> selectedKeywords;
        private List<DiscoveryLocationEntry> discoveryAdsLocations;
        private Boolean enhancedCpc;
        private String smartCreativeSetting;

        public Builder referenceId(String referenceId) {
            this.referenceId = referenceId;
            return this;
        }

        public Builder budget(Double budget) {
            this.budget = budget;
            return this;
        }

        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder biddingMethod(String biddingMethod) {
            this.biddingMethod = biddingMethod;
            return this;
        }

        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder roasTarget(Double roasTarget) {
            this.roasTarget = roasTarget;
            return this;
        }

        public Builder selectedKeywords(List<KeywordEntry> selectedKeywords) {
            this.selectedKeywords = selectedKeywords;
            return this;
        }

        public Builder discoveryAdsLocations(
                List<DiscoveryLocationEntry> discoveryAdsLocations) {
            this.discoveryAdsLocations = discoveryAdsLocations;
            return this;
        }

        public Builder enhancedCpc(Boolean enhancedCpc) {
            this.enhancedCpc = enhancedCpc;
            return this;
        }

        public Builder smartCreativeSetting(String smartCreativeSetting) {
            this.smartCreativeSetting = smartCreativeSetting;
            return this;
        }

        public CreateManualProductAdsRequest build() {
            CreateManualProductAdsRequest request =
                    new CreateManualProductAdsRequest(this);
            request.validate();
            return request;
        }
    }

    /** A bid keyword entry of a manually created product ad. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class KeywordEntry {

        /** Bid keyword for the campaign. */
        private String keyword;

        /** Match type: exact or broad. */
        private String matchType;

        /** The bid price of the keyword. */
        private Double bidPricePerClick;

        public KeywordEntry() {
        }

        public KeywordEntry(String keyword, String matchType,
                            Double bidPricePerClick) {
            this.keyword = keyword;
            this.matchType = matchType;
            this.bidPricePerClick = bidPricePerClick;
        }
    }

    /** A discovery ads location entry of a manually created product ad. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class DiscoveryLocationEntry {

        /** Location: daily_discover or you_may_also_like. */
        private String location;

        /** Bid price of the location. */
        private Double bidPrice;

        public DiscoveryLocationEntry() {
        }

        public DiscoveryLocationEntry(String location, Double bidPrice) {
            this.location = location;
            this.bidPrice = bidPrice;
        }
    }
}