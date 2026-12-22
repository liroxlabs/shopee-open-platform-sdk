package io.github.liroxlabs.shopee.api.ams.model.request;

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
 * Request of {@code v2.ams.get_targeted_campaign_list}: list the targeted
 * campaigns of the shop with optional filters.
 */
@Builder(builderClassName = "Builder")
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

    private GetTargetedCampaignListRequest(
            Integer pageNo,
            Integer pageSize,
            String campaignIdList,
            String campaignName,
            String campaignStatus,
            Long periodStartTime,
            Long periodEndTime,
            Long itemId,
            String itemName) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.campaignIdList = campaignIdList;
        this.campaignName = campaignName;
        this.campaignStatus = campaignStatus;
        this.periodStartTime = periodStartTime;
        this.periodEndTime = periodEndTime;
        this.itemId = itemId;
        this.itemName = itemName;
        validate();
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
}