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
 * Request of {@code v2.ads.edit_manual_product_ads}: changes the state or
 * settings of an existing product ad.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditManualProductAdsRequest {

    /**
     * Applicable values of {@code edit_action}. The doc list is truncated
     * upstream; the known actions are start, pause, resume, stop, delete,
     * change_budget, change_duration, change_smart_creative and the
     * location settings action.
     */
    public static final List<String> KNOWN_EDIT_ACTIONS = Arrays.asList(
            "start", "pause", "resume", "stop", "delete", "change_budget",
            "change_duration", "change_smart_creative");

    /** Applicable values of {@code location} on discovery ads. */
    public static final List<String> DISCOVERY_LOCATIONS = Arrays.asList(
            "daily_discover", "you_may_also_like");

    /** Applicable values of {@code status} on discovery ads. */
    public static final List<String> LOCATION_STATUSES =
            Arrays.asList("active", "inactive");

    /** Applicable values of {@code smart_creative_setting}. */
    public static final List<String> SMART_CREATIVE_SETTINGS = Arrays.asList(
            "", "default", "on", "off");

    /** A random string used to prevent duplicate ads. Required. */
    private String referenceId;

    /** The unique identifier for a campaign. Required. */
    private Long campaignId;

    /** Action to perform, e.g. start, pause, change_budget. Required. */
    private String editAction;

    /** The budget set for the ad. */
    private Double budget;

    /** Start date (DD-MM-YYYY). */
    private String startDate;

    /** End date (DD-MM-YYYY); leave empty for an unlimited campaign. */
    private String endDate;

    /** ROAS target for auto bidding. */
    private Double roasTarget;

    /** The location settings for manual bidding method. */
    private List<LocationStatusEntry> discoveryAdsLocations;

    /** Enhanced CPC functionality toggle. */
    private Boolean enhancedCpc;

    /** Smart creative mode: "", default, on or off. */
    private String smartCreativeSetting;

    private EditManualProductAdsRequest(Builder b) {
        this.referenceId = b.referenceId;
        this.campaignId = b.campaignId;
        this.editAction = b.editAction;
        this.budget = b.budget;
        this.startDate = b.startDate;
        this.endDate = b.endDate;
        this.roasTarget = b.roasTarget;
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
        m.put("campaign_id", campaignId);
        m.put("edit_action", editAction);
        if (budget != null) {
            m.put("budget", budget);
        }
        if (startDate != null) {
            m.put("start_date", startDate);
        }
        if (endDate != null) {
            m.put("end_date", endDate);
        }
        if (roasTarget != null) {
            m.put("roas_target", roasTarget);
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
        if (campaignId == null) {
            throw new IllegalArgumentException("campaignId is required");
        }
        if (editAction == null || editAction.trim().isEmpty()) {
            throw new IllegalArgumentException("editAction is required");
        }
        if (budget != null && budget <= 0) {
            throw new IllegalArgumentException("budget must be > 0: " + budget);
        }
        if (startDate != null) {
            AdsDateUtils.validate("startDate", startDate);
        }
        if (endDate != null) {
            AdsDateUtils.validate("endDate", endDate);
        }
        if (roasTarget != null && roasTarget < 0) {
            throw new IllegalArgumentException(
                    "roasTarget must be >= 0: " + roasTarget);
        }
        if (discoveryAdsLocations != null) {
            for (LocationStatusEntry location : discoveryAdsLocations) {
                if (location == null
                        || location.getLocation() == null
                        || !DISCOVERY_LOCATIONS.contains(location.getLocation())) {
                    throw new IllegalArgumentException(
                            "discoveryAdsLocations[].location must be one of "
                                    + DISCOVERY_LOCATIONS + ": "
                                    + (location == null ? null
                                            : location.getLocation()));
                }
                if (location.getStatus() != null
                        && !LOCATION_STATUSES.contains(location.getStatus())) {
                    throw new IllegalArgumentException(
                            "discoveryAdsLocations[].status must be one of "
                                    + LOCATION_STATUSES + ": "
                                    + location.getStatus());
                }
                if (location.getBidPrice() != null
                        && location.getBidPrice() <= 0) {
                    throw new IllegalArgumentException(
                            "discoveryAdsLocations[].bidPrice must be > 0: "
                                    + location.getBidPrice());
                }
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String referenceId;
        private Long campaignId;
        private String editAction;
        private Double budget;
        private String startDate;
        private String endDate;
        private Double roasTarget;
        private List<LocationStatusEntry> discoveryAdsLocations;
        private Boolean enhancedCpc;
        private String smartCreativeSetting;

        public Builder referenceId(String referenceId) {
            this.referenceId = referenceId;
            return this;
        }

        public Builder campaignId(Long campaignId) {
            this.campaignId = campaignId;
            return this;
        }

        public Builder editAction(String editAction) {
            this.editAction = editAction;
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

        public Builder roasTarget(Double roasTarget) {
            this.roasTarget = roasTarget;
            return this;
        }

        public Builder discoveryAdsLocations(
                List<LocationStatusEntry> discoveryAdsLocations) {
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

        public EditManualProductAdsRequest build() {
            EditManualProductAdsRequest request =
                    new EditManualProductAdsRequest(this);
            request.validate();
            return request;
        }
    }

    /** A discovery ads location entry with an on/off status. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class LocationStatusEntry {

        /** Location: daily_discover or you_may_also_like. */
        private String location;

        /** Toggle state: active or inactive. */
        private String status;

        /** Bid price of the location. */
        private Double bidPrice;

        public LocationStatusEntry() {
        }

        public LocationStatusEntry(String location, String status,
                                   Double bidPrice) {
            this.location = location;
            this.status = status;
            this.bidPrice = bidPrice;
        }
    }
}