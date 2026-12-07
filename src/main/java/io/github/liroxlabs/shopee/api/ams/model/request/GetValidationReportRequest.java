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
 * Request of {@code v2.ams.get_validation_report}: query the order records
 * of one AMS billing entry with optional filters. Pagination is the only
 * required part; every other parameter is a filter.
 */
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

    private GetValidationReportRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.validationId = b.validationId;
        this.validationMonth = b.validationMonth;
        this.campaignSource = b.campaignSource;
        this.orderSn = b.orderSn;
        this.l1CategoryId = b.l1CategoryId;
        this.l2CategoryId = b.l2CategoryId;
        this.l3CategoryId = b.l3CategoryId;
        this.itemId = b.itemId;
        this.itemName = b.itemName;
        this.verifiedStatus = b.verifiedStatus;
        this.attrCampaignId = b.attrCampaignId;
        this.placeOrderTimeStart = b.placeOrderTimeStart;
        this.placeOrderTimeEnd = b.placeOrderTimeEnd;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private String validationId;
        private Integer validationMonth;
        private String campaignSource;
        private String orderSn;
        private Long l1CategoryId;
        private Long l2CategoryId;
        private Long l3CategoryId;
        private Long itemId;
        private String itemName;
        private String verifiedStatus;
        private Long attrCampaignId;
        private Long placeOrderTimeStart;
        private Long placeOrderTimeEnd;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder validationId(String validationId) {
            this.validationId = validationId;
            return this;
        }

        public Builder validationMonth(Integer validationMonth) {
            this.validationMonth = validationMonth;
            return this;
        }

        public Builder campaignSource(String campaignSource) {
            this.campaignSource = campaignSource;
            return this;
        }

        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public Builder l1CategoryId(Long l1CategoryId) {
            this.l1CategoryId = l1CategoryId;
            return this;
        }

        public Builder l2CategoryId(Long l2CategoryId) {
            this.l2CategoryId = l2CategoryId;
            return this;
        }

        public Builder l3CategoryId(Long l3CategoryId) {
            this.l3CategoryId = l3CategoryId;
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

        public Builder verifiedStatus(String verifiedStatus) {
            this.verifiedStatus = verifiedStatus;
            return this;
        }

        public Builder attrCampaignId(Long attrCampaignId) {
            this.attrCampaignId = attrCampaignId;
            return this;
        }

        public Builder placeOrderTimeStart(Long placeOrderTimeStart) {
            this.placeOrderTimeStart = placeOrderTimeStart;
            return this;
        }

        public Builder placeOrderTimeEnd(Long placeOrderTimeEnd) {
            this.placeOrderTimeEnd = placeOrderTimeEnd;
            return this;
        }

        public GetValidationReportRequest build() {
            GetValidationReportRequest request = new GetValidationReportRequest(this);
            request.validate();
            return request;
        }
    }
}