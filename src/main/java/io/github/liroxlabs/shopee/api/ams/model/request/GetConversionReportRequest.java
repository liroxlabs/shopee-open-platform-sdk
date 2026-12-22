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
 * Request of {@code v2.ams.get_conversion_report}: query the AMS order
 * conversion records with optional filters. Pagination is the only
 * required part; every other parameter is a filter.
 */
@Builder(builderClassName = "Builder")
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

    private GetConversionReportRequest(
            Integer pageNo,
            Integer pageSize,
            String orderSn,
            Long affiliateId,
            Long itemId,
            String itemName,
            Long l1CategoryId,
            Long l2CategoryId,
            Long l3CategoryId,
            String orderStatus,
            String verifiedStatus,
            String buyerStatus,
            Long attrCampaignId,
            String campaignPartner,
            String sellerCampaignType,
            String deductionStatus,
            String deductionMethod,
            Long placeOrderTimeStart,
            Long placeOrderTimeEnd,
            Long orderCompletedTimeStart,
            Long orderCompletedTimeEnd,
            Long conversionCompletedTimeStart,
            Long conversionCompletedTimeEnd,
            Long amsDeductionTimeStart,
            Long amsDeductionTimeEnd) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.orderSn = orderSn;
        this.affiliateId = affiliateId;
        this.itemId = itemId;
        this.itemName = itemName;
        this.l1CategoryId = l1CategoryId;
        this.l2CategoryId = l2CategoryId;
        this.l3CategoryId = l3CategoryId;
        this.orderStatus = orderStatus;
        this.verifiedStatus = verifiedStatus;
        this.buyerStatus = buyerStatus;
        this.attrCampaignId = attrCampaignId;
        this.campaignPartner = campaignPartner;
        this.sellerCampaignType = sellerCampaignType;
        this.deductionStatus = deductionStatus;
        this.deductionMethod = deductionMethod;
        this.placeOrderTimeStart = placeOrderTimeStart;
        this.placeOrderTimeEnd = placeOrderTimeEnd;
        this.orderCompletedTimeStart = orderCompletedTimeStart;
        this.orderCompletedTimeEnd = orderCompletedTimeEnd;
        this.conversionCompletedTimeStart = conversionCompletedTimeStart;
        this.conversionCompletedTimeEnd = conversionCompletedTimeEnd;
        this.amsDeductionTimeStart = amsDeductionTimeStart;
        this.amsDeductionTimeEnd = amsDeductionTimeEnd;
        validate();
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
}