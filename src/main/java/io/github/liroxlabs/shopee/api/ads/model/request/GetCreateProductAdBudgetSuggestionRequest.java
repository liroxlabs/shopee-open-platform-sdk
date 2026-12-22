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
 * Request of {@code v2.ads.get_create_product_ad_budget_suggestion}: a
 * suggested budget for a not-yet-created product ad.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCreateProductAdBudgetSuggestionRequest {

    /** Applicable values of {@code product_selection}. */
    public static final List<String> PRODUCT_SELECTIONS =
            Arrays.asList("auto", "manual");

    /** Applicable values of {@code campaign_placement}. */
    public static final List<String> CAMPAIGN_PLACEMENTS =
            Arrays.asList("search", "discovery", "all");

    /** Applicable values of {@code bidding_method}. */
    public static final List<String> BIDDING_METHODS =
            Arrays.asList("auto", "manual");

    /** A random string used to prevent duplicate ads. Required. */
    private String referenceId;

    /** Product selection: auto or manual. Required. */
    private String productSelection;

    /** Campaign placement: search, discovery or all. Required. */
    private String campaignPlacement;

    /** Bidding method: auto or manual. Required. */
    private String biddingMethod;

    /**
     * Enhanced CPC toggle as the string "true" or "false". Mandatory for
     * product_selection=manual, bidding_method=manual.
     */
    private String enhancedCpc;

    /**
     * Comma separated discovery locations: daily_discover,
     * you_may_also_like. Mandatory for manual placement=discovery.
     */
    private String discoveryAdsLocationNames;

    /** ROAS target for auto bidding; 0 disables GMV Max / ROI. */
    private Double roasTarget;

    /** Product id. Mandatory for product_selection=manual. */
    private Long itemId;

    private GetCreateProductAdBudgetSuggestionRequest(Builder b) {
        this.referenceId = b.referenceId;
        this.productSelection = b.productSelection;
        this.campaignPlacement = b.campaignPlacement;
        this.biddingMethod = b.biddingMethod;
        this.enhancedCpc = b.enhancedCpc;
        this.discoveryAdsLocationNames = b.discoveryAdsLocationNames;
        this.roasTarget = b.roasTarget;
        this.itemId = b.itemId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("reference_id", referenceId);
        m.put("product_selection", productSelection);
        m.put("campaign_placement", campaignPlacement);
        m.put("bidding_method", biddingMethod);
        if (enhancedCpc != null) {
            m.put("enhanced_cpc", enhancedCpc);
        }
        if (discoveryAdsLocationNames != null) {
            m.put("discovery_ads_location_names", discoveryAdsLocationNames);
        }
        if (roasTarget != null) {
            m.put("roas_target", String.valueOf(roasTarget));
        }
        if (itemId != null) {
            m.put("item_id", String.valueOf(itemId));
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (referenceId == null || referenceId.trim().isEmpty()) {
            throw new IllegalArgumentException("referenceId is required");
        }
        if (productSelection == null
                || !PRODUCT_SELECTIONS.contains(productSelection)) {
            throw new IllegalArgumentException(
                    "productSelection must be one of " + PRODUCT_SELECTIONS
                            + ": " + productSelection);
        }
        if (campaignPlacement == null
                || !CAMPAIGN_PLACEMENTS.contains(campaignPlacement)) {
            throw new IllegalArgumentException(
                    "campaignPlacement must be one of "
                            + CAMPAIGN_PLACEMENTS + ": " + campaignPlacement);
        }
        if (biddingMethod == null
                || !BIDDING_METHODS.contains(biddingMethod)) {
            throw new IllegalArgumentException(
                    "biddingMethod must be one of " + BIDDING_METHODS
                            + ": " + biddingMethod);
        }
        if (enhancedCpc != null
                && !"true".equals(enhancedCpc) && !"false".equals(enhancedCpc)) {
            throw new IllegalArgumentException(
                    "enhancedCpc must be \"true\" or \"false\": "
                            + enhancedCpc);
        }
        if (roasTarget != null && roasTarget < 0) {
            throw new IllegalArgumentException(
                    "roasTarget must be >= 0: " + roasTarget);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String referenceId;
        private String productSelection;
        private String campaignPlacement;
        private String biddingMethod;
        private String enhancedCpc;
        private String discoveryAdsLocationNames;
        private Double roasTarget;
        private Long itemId;

        public Builder referenceId(String referenceId) {
            this.referenceId = referenceId;
            return this;
        }

        public Builder productSelection(String productSelection) {
            this.productSelection = productSelection;
            return this;
        }

        public Builder campaignPlacement(String campaignPlacement) {
            this.campaignPlacement = campaignPlacement;
            return this;
        }

        public Builder biddingMethod(String biddingMethod) {
            this.biddingMethod = biddingMethod;
            return this;
        }

        public Builder enhancedCpc(String enhancedCpc) {
            this.enhancedCpc = enhancedCpc;
            return this;
        }

        public Builder discoveryAdsLocationNames(String names) {
            this.discoveryAdsLocationNames = names;
            return this;
        }

        public Builder roasTarget(Double roasTarget) {
            this.roasTarget = roasTarget;
            return this;
        }

        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public GetCreateProductAdBudgetSuggestionRequest build() {
            GetCreateProductAdBudgetSuggestionRequest request =
                    new GetCreateProductAdBudgetSuggestionRequest(this);
            request.validate();
            return request;
        }
    }
}