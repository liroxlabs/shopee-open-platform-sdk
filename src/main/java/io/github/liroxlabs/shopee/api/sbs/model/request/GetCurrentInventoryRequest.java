package io.github.liroxlabs.shopee.api.sbs.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sbs.get_current_inventory}: queries the current
 * warehouse inventory of the shop, with optional filters.
 *
 * <p>Only {@code whsRegion} is required - "block by gateway due to invalid
 * cid" is returned otherwise.
 */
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

    private GetCurrentInventoryRequest(Builder b) {
        this.whsRegion = b.whsRegion;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.searchType = b.searchType;
        this.keyword = b.keyword;
        this.whsIds = b.whsIds;
        this.notMovingTag = b.notMovingTag;
        this.inboundPendingApproval = b.inboundPendingApproval;
        this.productsWithInventory = b.productsWithInventory;
        this.categoryId = b.categoryId;
        this.stockLevels = b.stockLevels;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String whsRegion;
        private Integer pageNo;
        private Integer pageSize;
        private Integer searchType;
        private String keyword;
        private String whsIds;
        private Integer notMovingTag;
        private Long inboundPendingApproval;
        private Integer productsWithInventory;
        private Long categoryId;
        private String stockLevels;

        public Builder whsRegion(String whsRegion) {
            this.whsRegion = whsRegion;
            return this;
        }

        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder searchType(Integer searchType) {
            this.searchType = searchType;
            return this;
        }

        public Builder keyword(String keyword) {
            this.keyword = keyword;
            return this;
        }

        public Builder whsIds(String whsIds) {
            this.whsIds = whsIds;
            return this;
        }

        public Builder notMovingTag(Integer notMovingTag) {
            this.notMovingTag = notMovingTag;
            return this;
        }

        public Builder inboundPendingApproval(Long inboundPendingApproval) {
            this.inboundPendingApproval = inboundPendingApproval;
            return this;
        }

        public Builder productsWithInventory(Integer productsWithInventory) {
            this.productsWithInventory = productsWithInventory;
            return this;
        }

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public Builder stockLevels(String stockLevels) {
            this.stockLevels = stockLevels;
            return this;
        }

        public GetCurrentInventoryRequest build() {
            GetCurrentInventoryRequest request = new GetCurrentInventoryRequest(this);
            request.validate();
            return request;
        }
    }
}