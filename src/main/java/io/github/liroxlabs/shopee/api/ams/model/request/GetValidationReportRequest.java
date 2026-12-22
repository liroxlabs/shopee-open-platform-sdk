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
 * Request of {@code v2.ams.get_validation_report}: query the order records
 * of one AMS billing entry with optional filters. Pagination is the only
 * required part; every other parameter is a filter.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetValidationReportRequest {

    /** Maximum page size per call. */
    public static final int MAX_PAGE_SIZE = 500;

    /** Maximum of pageNo * pageSize per call. */
    public static final int MAX_PAGE_PRODUCT = 10000;

    /** Applicable values of {@code campaign_source}. */
    public static final List<String> CAMPAIGN_SOURCES =
            Arrays.asList("ShopeeManaged", "Seller");

    /** Applicable values of {@code verified_status}. */
    public static final List<String> VERIFIED_STATUSES =
            Arrays.asList("Valid", "Invalid");

    /** Page number, starting from 1 (required). */
    private Integer pageNo;

    /** Page size (required, at most 500). */
    private Integer pageSize;

    /** Billing entry id filter. */
    private String validationId;

    /** Billing month filter in YYYYMM (e.g. 202502). */
    private Integer validationMonth;

    /** Campaign source filter: ShopeeManaged or Seller. */
    private String campaignSource;

    /** Order serial number filter. */
    private String orderSn;

    /** L1 category id filter. */
    private Long l1CategoryId;

    /** L2 category id filter. */
    private Long l2CategoryId;

    /** L3 category id filter. */
    private Long l3CategoryId;

    /** Item id filter. */
    private Long itemId;

    /** Item name filter. */
    private String itemName;

    /** Verified status filter: Valid or Invalid. */
    private String verifiedStatus;

    /** Campaign id filter. */
    private Long attrCampaignId;

    /** Order placement start time (inclusive), in seconds. */
    private Long placeOrderTimeStart;

    /** Order placement end time (inclusive), in seconds. */
    private Long placeOrderTimeEnd;

    private GetValidationReportRequest(
            Integer pageNo,
            Integer pageSize,
            String validationId,
            Integer validationMonth,
            String campaignSource,
            String orderSn,
            Long l1CategoryId,
            Long l2CategoryId,
            Long l3CategoryId,
            Long itemId,
            String itemName,
            String verifiedStatus,
            Long attrCampaignId,
            Long placeOrderTimeStart,
            Long placeOrderTimeEnd) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.validationId = validationId;
        this.validationMonth = validationMonth;
        this.campaignSource = campaignSource;
        this.orderSn = orderSn;
        this.l1CategoryId = l1CategoryId;
        this.l2CategoryId = l2CategoryId;
        this.l3CategoryId = l3CategoryId;
        this.itemId = itemId;
        this.itemName = itemName;
        this.verifiedStatus = verifiedStatus;
        this.attrCampaignId = attrCampaignId;
        this.placeOrderTimeStart = placeOrderTimeStart;
        this.placeOrderTimeEnd = placeOrderTimeEnd;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        if (validationId != null) {
            m.put("validation_id", validationId);
        }
        if (validationMonth != null) {
            m.put("validation_month", String.valueOf(validationMonth));
        }
        if (campaignSource != null) {
            m.put("campaign_source", campaignSource);
        }
        if (orderSn != null) {
            m.put("order_sn", orderSn);
        }
        if (l1CategoryId != null) {
            m.put("l1_category_id", String.valueOf(l1CategoryId));
        }
        if (l2CategoryId != null) {
            m.put("l2_category_id", String.valueOf(l2CategoryId));
        }
        if (l3CategoryId != null) {
            m.put("l3_category_id", String.valueOf(l3CategoryId));
        }
        if (itemId != null) {
            m.put("item_id", String.valueOf(itemId));
        }
        if (itemName != null) {
            m.put("item_name", itemName);
        }
        if (verifiedStatus != null) {
            m.put("verified_status", verifiedStatus);
        }
        if (attrCampaignId != null) {
            m.put("attr_campaign_id", String.valueOf(attrCampaignId));
        }
        if (placeOrderTimeStart != null) {
            m.put("place_order_time_start", String.valueOf(placeOrderTimeStart));
        }
        if (placeOrderTimeEnd != null) {
            m.put("place_order_time_end", String.valueOf(placeOrderTimeEnd));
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
        if (pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "pageSize must be at most " + MAX_PAGE_SIZE);
        }
        if (pageNo.longValue() * pageSize > MAX_PAGE_PRODUCT) {
            throw new IllegalArgumentException(
                    "pageNo * pageSize must be at most " + MAX_PAGE_PRODUCT);
        }
        if (campaignSource != null
                && !CAMPAIGN_SOURCES.contains(campaignSource)) {
            throw new IllegalArgumentException(
                    "campaignSource must be one of " + CAMPAIGN_SOURCES
                            + ": " + campaignSource);
        }
        if (verifiedStatus != null
                && !VERIFIED_STATUSES.contains(verifiedStatus)) {
            throw new IllegalArgumentException(
                    "verifiedStatus must be one of " + VERIFIED_STATUSES
                            + ": " + verifiedStatus);
        }
    }
}