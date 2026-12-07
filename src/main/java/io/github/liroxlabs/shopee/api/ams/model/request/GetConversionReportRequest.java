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
 * Request of {@code v2.ams.get_conversion_report}: query the AMS order
 * conversion records with optional filters. Pagination is the only
 * required part; every other parameter is a filter.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetConversionReportRequest {

    /** Maximum page size per call. */
    public static final int MAX_PAGE_SIZE = 500;

    /** Maximum of pageNo * pageSize per call. */
    public static final int MAX_PAGE_PRODUCT = 10000;

    /** Applicable values of {@code order_status}. */
    public static final List<String> ORDER_STATUSES = Arrays.asList(
            "Unpaid", "Pending", "Completed", "Cancelled");

    /** Applicable values of {@code verified_status}. */
    public static final List<String> VERIFIED_STATUSES =
            Arrays.asList("Unverified", "Valid", "Invalid");

    /** Applicable values of {@code buyer_status}. */
    public static final List<String> BUYER_STATUSES =
            Arrays.asList("New", "Existing");

    /** Applicable values of {@code seller_campaign_type}. */
    public static final List<String> SELLER_CAMPAIGN_TYPES = Arrays.asList(
            "TargetCampaign", "OpenCampaign", "MCNCampaign");

    /** Applicable values of {@code deduction_status}. */
    public static final List<String> DEDUCTION_STATUSES =
            Arrays.asList("PendingDeduction", "Deducted");

    /** Page number, starting from 1 (required). */
    private Integer pageNo;

    /** Page size (required, at most 500). */
    private Integer pageSize;

    /** Order serial number filter. */
    private String orderSn;

    /** Affiliate id filter. */
    private Long affiliateId;

    /** Item id filter. */
    private Long itemId;

    /** Item name filter. */
    private String itemName;

    /** L1 category id filter. */
    private Long l1CategoryId;

    /** L2 category id filter. */
    private Long l2CategoryId;

    /** L3 category id filter. */
    private Long l3CategoryId;

    /** Order status filter. */
    private String orderStatus;

    /** Verified status filter. */
    private String verifiedStatus;

    /** Buyer status filter. */
    private String buyerStatus;

    /** Campaign id filter. */
    private Long attrCampaignId;

    /** Campaign partner filter. */
    private String campaignPartner;

    /** Seller campaign type filter. */
    private String sellerCampaignType;

    /** Deduction status filter. */
    private String deductionStatus;

    /** Deduction method filter (e.g. OrderEscrow, SellerWallet). */
    private String deductionMethod;

    /** Order placement start time (inclusive), in seconds. */
    private Long placeOrderTimeStart;

    /** Order placement end time (inclusive), in seconds. */
    private Long placeOrderTimeEnd;

    /** Order completion start time (inclusive), in seconds. */
    private Long orderCompletedTimeStart;

    /** Order completion end time (inclusive), in seconds. */
    private Long orderCompletedTimeEnd;

    /** Conversion completion start time (inclusive), in seconds. */
    private Long conversionCompletedTimeStart;

    /** Conversion completion end time (inclusive), in seconds. */
    private Long conversionCompletedTimeEnd;

    /** AMS fee deduction start time (inclusive), in seconds. */
    private Long amsDeductionTimeStart;

    /** AMS fee deduction end time (inclusive), in seconds. */
    private Long amsDeductionTimeEnd;

    private GetConversionReportRequest(Builder b) {
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.orderSn = b.orderSn;
        this.affiliateId = b.affiliateId;
        this.itemId = b.itemId;
        this.itemName = b.itemName;
        this.l1CategoryId = b.l1CategoryId;
        this.l2CategoryId = b.l2CategoryId;
        this.l3CategoryId = b.l3CategoryId;
        this.orderStatus = b.orderStatus;
        this.verifiedStatus = b.verifiedStatus;
        this.buyerStatus = b.buyerStatus;
        this.attrCampaignId = b.attrCampaignId;
        this.campaignPartner = b.campaignPartner;
        this.sellerCampaignType = b.sellerCampaignType;
        this.deductionStatus = b.deductionStatus;
        this.deductionMethod = b.deductionMethod;
        this.placeOrderTimeStart = b.placeOrderTimeStart;
        this.placeOrderTimeEnd = b.placeOrderTimeEnd;
        this.orderCompletedTimeStart = b.orderCompletedTimeStart;
        this.orderCompletedTimeEnd = b.orderCompletedTimeEnd;
        this.conversionCompletedTimeStart = b.conversionCompletedTimeStart;
        this.conversionCompletedTimeEnd = b.conversionCompletedTimeEnd;
        this.amsDeductionTimeStart = b.amsDeductionTimeStart;
        this.amsDeductionTimeEnd = b.amsDeductionTimeEnd;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_no", String.valueOf(pageNo));
        m.put("page_size", String.valueOf(pageSize));
        if (orderSn != null) {
            m.put("order_sn", orderSn);
        }
        if (affiliateId != null) {
            m.put("affiliate_id", String.valueOf(affiliateId));
        }
        if (itemId != null) {
            m.put("item_id", String.valueOf(itemId));
        }
        if (itemName != null) {
            m.put("item_name", itemName);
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
        if (orderStatus != null) {
            m.put("order_status", orderStatus);
        }
        if (verifiedStatus != null) {
            m.put("verified_status", verifiedStatus);
        }
        if (buyerStatus != null) {
            m.put("buyer_status", buyerStatus);
        }
        if (attrCampaignId != null) {
            m.put("attr_campaign_id", String.valueOf(attrCampaignId));
        }
        if (campaignPartner != null) {
            m.put("campaign_partner", campaignPartner);
        }
        if (sellerCampaignType != null) {
            m.put("seller_campaign_type", sellerCampaignType);
        }
        if (deductionStatus != null) {
            m.put("deduction_status", deductionStatus);
        }
        if (deductionMethod != null) {
            m.put("deduction_method", deductionMethod);
        }
        if (placeOrderTimeStart != null) {
            m.put("place_order_time_start", String.valueOf(placeOrderTimeStart));
        }
        if (placeOrderTimeEnd != null) {
            m.put("place_order_time_end", String.valueOf(placeOrderTimeEnd));
        }
        if (orderCompletedTimeStart != null) {
            m.put("order_completed_time_start",
                    String.valueOf(orderCompletedTimeStart));
        }
        if (orderCompletedTimeEnd != null) {
            m.put("order_completed_time_end",
                    String.valueOf(orderCompletedTimeEnd));
        }
        if (conversionCompletedTimeStart != null) {
            m.put("conversion_completed_time_start",
                    String.valueOf(conversionCompletedTimeStart));
        }
        if (conversionCompletedTimeEnd != null) {
            m.put("conversion_completed_time_end",
                    String.valueOf(conversionCompletedTimeEnd));
        }
        if (amsDeductionTimeStart != null) {
            m.put("ams_deduction_time_start",
                    String.valueOf(amsDeductionTimeStart));
        }
        if (amsDeductionTimeEnd != null) {
            m.put("ams_deduction_time_end", String.valueOf(amsDeductionTimeEnd));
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
        if (orderStatus != null && !ORDER_STATUSES.contains(orderStatus)) {
            throw new IllegalArgumentException(
                    "orderStatus must be one of " + ORDER_STATUSES
                            + ": " + orderStatus);
        }
        if (verifiedStatus != null
                && !VERIFIED_STATUSES.contains(verifiedStatus)) {
            throw new IllegalArgumentException(
                    "verifiedStatus must be one of " + VERIFIED_STATUSES
                            + ": " + verifiedStatus);
        }
        if (buyerStatus != null && !BUYER_STATUSES.contains(buyerStatus)) {
            throw new IllegalArgumentException(
                    "buyerStatus must be one of " + BUYER_STATUSES
                            + ": " + buyerStatus);
        }
        if (sellerCampaignType != null
                && !SELLER_CAMPAIGN_TYPES.contains(sellerCampaignType)) {
            throw new IllegalArgumentException(
                    "sellerCampaignType must be one of "
                            + SELLER_CAMPAIGN_TYPES + ": " + sellerCampaignType);
        }
        if (deductionStatus != null
                && !DEDUCTION_STATUSES.contains(deductionStatus)) {
            throw new IllegalArgumentException(
                    "deductionStatus must be one of " + DEDUCTION_STATUSES
                            + ": " + deductionStatus);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageNo;
        private Integer pageSize;
        private String orderSn;
        private Long affiliateId;
        private Long itemId;
        private String itemName;
        private Long l1CategoryId;
        private Long l2CategoryId;
        private Long l3CategoryId;
        private String orderStatus;
        private String verifiedStatus;
        private String buyerStatus;
        private Long attrCampaignId;
        private String campaignPartner;
        private String sellerCampaignType;
        private String deductionStatus;
        private String deductionMethod;
        private Long placeOrderTimeStart;
        private Long placeOrderTimeEnd;
        private Long orderCompletedTimeStart;
        private Long orderCompletedTimeEnd;
        private Long conversionCompletedTimeStart;
        private Long conversionCompletedTimeEnd;
        private Long amsDeductionTimeStart;
        private Long amsDeductionTimeEnd;

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder orderSn(String orderSn) {
            this.orderSn = orderSn;
            return this;
        }

        public Builder affiliateId(Long affiliateId) {
            this.affiliateId = affiliateId;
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

        public Builder orderStatus(String orderStatus) {
            this.orderStatus = orderStatus;
            return this;
        }

        public Builder verifiedStatus(String verifiedStatus) {
            this.verifiedStatus = verifiedStatus;
            return this;
        }

        public Builder buyerStatus(String buyerStatus) {
            this.buyerStatus = buyerStatus;
            return this;
        }

        public Builder attrCampaignId(Long attrCampaignId) {
            this.attrCampaignId = attrCampaignId;
            return this;
        }

        public Builder campaignPartner(String campaignPartner) {
            this.campaignPartner = campaignPartner;
            return this;
        }

        public Builder sellerCampaignType(String sellerCampaignType) {
            this.sellerCampaignType = sellerCampaignType;
            return this;
        }

        public Builder deductionStatus(String deductionStatus) {
            this.deductionStatus = deductionStatus;
            return this;
        }

        public Builder deductionMethod(String deductionMethod) {
            this.deductionMethod = deductionMethod;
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

        public Builder orderCompletedTimeStart(Long orderCompletedTimeStart) {
            this.orderCompletedTimeStart = orderCompletedTimeStart;
            return this;
        }

        public Builder orderCompletedTimeEnd(Long orderCompletedTimeEnd) {
            this.orderCompletedTimeEnd = orderCompletedTimeEnd;
            return this;
        }

        public Builder conversionCompletedTimeStart(Long conversionCompletedTimeStart) {
            this.conversionCompletedTimeStart = conversionCompletedTimeStart;
            return this;
        }

        public Builder conversionCompletedTimeEnd(Long conversionCompletedTimeEnd) {
            this.conversionCompletedTimeEnd = conversionCompletedTimeEnd;
            return this;
        }

        public Builder amsDeductionTimeStart(Long amsDeductionTimeStart) {
            this.amsDeductionTimeStart = amsDeductionTimeStart;
            return this;
        }

        public Builder amsDeductionTimeEnd(Long amsDeductionTimeEnd) {
            this.amsDeductionTimeEnd = amsDeductionTimeEnd;
            return this;
        }

        public GetConversionReportRequest build() {
            GetConversionReportRequest request = new GetConversionReportRequest(this);
            request.validate();
            return request;
        }
    }
}