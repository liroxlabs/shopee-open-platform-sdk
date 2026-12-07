package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.get_targeted_campaign_list}: list the targeted
 * campaigns of the shop with optional filters.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTargetedCampaignListRequest {

    /** Applicable values of {@code campaign_status}. */
    public static final List<String> CAMPAIGN_STATUSES = Arrays.asList(
            "Upcoming", "Ongoing", "Ended", "Cancelled", "Draft",
            "Terminating", "Terminated");

    /** Maximum number of campaign ids per call. */
    public static final int MAX_CAMPAIGN_IDS = 50;

    /** Page number, starting from 1 (required). */
    private Integer pageNo;

    /** Page size (required, positive). */
    private Integer pageSize;

    /** Campaign ids for query, comma separated, at most 50. */
    private String campaignIdList;

    /** Campaign name for query. */
    private String campaignName;

    /** Campaign status for query. */
    private String campaignStatus;

    /** Campaign period start time for query, in seconds. */
    private Long periodStartTime;

    /** Campaign period end time for query, in seconds. */
    private Long periodEndTime;

    /** Item id for query. */
    private Long itemId;

    /** Item name for query. */
    private String itemName;

    private GetTargetedCampaignListRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.campaignIdList = b.campaignIdList;
        this.campaignName = b.campaignName;
        this.campaignStatus = b.campaignStatus;
        this.periodStartTime = b.periodStartTime;
        this.periodEndTime = b.periodEndTime;
        this.itemId = b.itemId;
        this.itemName = b.itemName;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        if (campaignIdList != null) {
            m.put("campaign_id_list", campaignIdList);
        }
        if (campaignName != null) {
            m.put("campaign_name", campaignName);
        }
        if (campaignStatus != null) {
            m.put("campaign_status", campaignStatus);
        }
        if (periodStartTime != null) {
            m.put("period_start_time", String.valueOf(periodStartTime));
        }
        if (periodEndTime != null) {
            m.put("period_end_time", String.valueOf(periodEndTime));
        }
        if (itemId != null) {
            m.put("item_id", String.valueOf(itemId));
        }
        if (itemName != null) {
            m.put("item_name", itemName);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required (>= 1)");
        }
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
        if (campaignIdList != null && !campaignIdList.trim().isEmpty()) {
            int count = 0;
            for (String part : campaignIdList.split(",")) {
                if (!part.trim().isEmpty()) {
                    count++;
                }
            }
            if (count > MAX_CAMPAIGN_IDS) {
                throw new IllegalArgumentException(
                        "campaignIdList must contain at most "
                                + MAX_CAMPAIGN_IDS + " ids");
            }
        }
        if (campaignStatus != null && !CAMPAIGN_STATUSES.contains(campaignStatus)) {
            throw new IllegalArgumentException(
                    "campaignStatus must be one of " + CAMPAIGN_STATUSES
                            + ": " + campaignStatus);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private String campaignIdList;
        private String campaignName;
        private String campaignStatus;
        private Long periodStartTime;
        private Long periodEndTime;
        private Long itemId;
        private String itemName;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder campaignIdList(String campaignIdList) {
            this.campaignIdList = campaignIdList;
            return this;
        }

        public Builder campaignName(String campaignName) {
            this.campaignName = campaignName;
            return this;
        }

        public Builder campaignStatus(String campaignStatus) {
            this.campaignStatus = campaignStatus;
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

        public Builder itemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        public GetTargetedCampaignListRequest build() {
            GetTargetedCampaignListRequest request =
                    new GetTargetedCampaignListRequest(this);
            request.validate();
            return request;
        }
    }
}