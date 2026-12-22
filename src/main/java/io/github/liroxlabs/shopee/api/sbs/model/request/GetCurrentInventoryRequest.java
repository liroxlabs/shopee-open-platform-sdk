package io.github.liroxlabs.shopee.api.sbs.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.sbs.get_current_inventory}: queries the current
 * warehouse inventory of the shop, with optional filters.
 *
 * <p>Only {@code whsRegion} is required - "block by gateway due to invalid
 * cid" is returned otherwise.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCurrentInventoryRequest {

    public static final String[] WHS_REGIONS = {
            "BR", "CN", "ID", "MY", "MX", "TH", "TW", "PH", "VN", "SG"
    };

    /**
     * The warehouse region to query (one region per request):
     * BR, CN, ID, MY, MX, TH, TW, PH, VN, SG. Required.
     */
    private String whsRegion;

    /** The page number, starting from 1. */
    private Integer pageNo;

    /** The page size. */
    private Integer pageSize;

    /** Search type: 0-All data; 1-Product Name; 2-SKU ID; 3-Variations; 4-Item ID. */
    private Integer searchType;

    /** The search keyword, bound with {@code searchType}. */
    private String keyword;

    /** Warehouse id list, comma-separated. */
    private String whsIds;

    /** Not-moving tag: blank-All; 0-No; 1-Yes. */
    private Integer notMovingTag;

    /** Inbound pending approval: blank-All; 0-No; 1-Yes. */
    private Long inboundPendingApproval;

    /** Products with inventory: blank-All; 0-No; 1-Yes. */
    private Integer productsWithInventory;

    /** The first-tier category id (from the get_category API). */
    private Long categoryId;

    /**
     * Stock levels filter, comma-separated: 1-Low Stock & No Sellable stock;
     * 2-Low Stock & To replenish; 3-Low Stock & Replenished; 4-Excess.
     */
    private String stockLevels;

    private GetCurrentInventoryRequest(
            String whsRegion,
            Integer pageNo,
            Integer pageSize,
            Integer searchType,
            String keyword,
            String whsIds,
            Integer notMovingTag,
            Long inboundPendingApproval,
            Integer productsWithInventory,
            Long categoryId,
            String stockLevels) {
        this.whsRegion = whsRegion;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.searchType = searchType;
        this.keyword = keyword;
        this.whsIds = whsIds;
        this.notMovingTag = notMovingTag;
        this.inboundPendingApproval = inboundPendingApproval;
        this.productsWithInventory = productsWithInventory;
        this.categoryId = categoryId;
        this.stockLevels = stockLevels;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("whs_region", whsRegion);
        if (pageNo != null) {
            m.put("page_no", String.valueOf(pageNo));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (searchType != null) {
            m.put("search_type", String.valueOf(searchType));
        }
        if (keyword != null) {
            m.put("keyword", keyword);
        }
        if (whsIds != null) {
            m.put("whs_ids", whsIds);
        }
        if (notMovingTag != null) {
            m.put("not_moving_tag", String.valueOf(notMovingTag));
        }
        if (inboundPendingApproval != null) {
            m.put("inbound_pending_approval", String.valueOf(inboundPendingApproval));
        }
        if (productsWithInventory != null) {
            m.put("products_with_inventory", String.valueOf(productsWithInventory));
        }
        if (categoryId != null) {
            m.put("category_id", String.valueOf(categoryId));
        }
        if (stockLevels != null) {
            m.put("stock_levels", stockLevels);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (whsRegion == null || !isValidRegion(whsRegion)) {
            throw new IllegalArgumentException(
                    "whsRegion is required, one of " + String.join(",", WHS_REGIONS)
                            + ": " + whsRegion);
        }
        if (pageNo != null && pageNo < 1) {
            throw new IllegalArgumentException("pageNo must be >= 1: " + pageNo);
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100: " + pageSize);
        }
    }

    /** Whether the region is one of BR, CN, ID, MY, MX, TH, TW, PH, VN, SG. */
    public static boolean isValidRegion(String region) {
        for (String r : WHS_REGIONS) {
            if (r.equals(region)) {
                return true;
            }
        }
        return false;
    }
}