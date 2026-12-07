package io.github.liroxlabs.shopee.api.sbs.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sbs.get_expiry_report}: queries the stock expiry
 * report of the shop, with optional filters.
 *
 * <p>Only {@code whsRegion} is required.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetExpiryReportRequest {

    /**
     * The warehouse region to query: BR, CN, ID, MY, MX, TH, TW, PH, VN, SG.
     * Required.
     */
    private String whsRegion;

    /** The page number, starting from 1. */
    private Integer pageNo;

    /** The page size. */
    private Integer pageSize;

    /** Warehouse id list, comma-separated. */
    private String whsIds;

    /**
     * Expiry status filter, comma-separated: 0-Expired, 2-Expiring,
     * 4-expiry_blocked, 5-damaged, 6-normal.
     */
    private String expiryStatus;

    /** The Level 1 category id. */
    private Long categoryIdL1;

    /** The warehouse sku id filter. */
    private String skuId;

    /** The warehouse item id filter. */
    private String itemId;

    /** The variation filter. */
    private String variation;

    /** The item name filter. */
    private String itemName;

    private GetExpiryReportRequest(Builder b) {
        this.whsRegion = b.whsRegion;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.whsIds = b.whsIds;
        this.expiryStatus = b.expiryStatus;
        this.categoryIdL1 = b.categoryIdL1;
        this.skuId = b.skuId;
        this.itemId = b.itemId;
        this.variation = b.variation;
        this.itemName = b.itemName;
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
        if (whsIds != null) {
            m.put("whs_ids", whsIds);
        }
        if (expiryStatus != null) {
            m.put("expiry_status", expiryStatus);
        }
        if (categoryIdL1 != null) {
            m.put("category_id_l1", String.valueOf(categoryIdL1));
        }
        if (skuId != null) {
            m.put("sku_id", skuId);
        }
        if (itemId != null) {
            m.put("item_id", itemId);
        }
        if (variation != null) {
            m.put("variation", variation);
        }
        if (itemName != null) {
            m.put("item_name", itemName);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (whsRegion == null || !GetCurrentInventoryRequest.isValidRegion(whsRegion)) {
            throw new IllegalArgumentException(
                    "whsRegion is required, one of "
                            + String.join(",", GetCurrentInventoryRequest.WHS_REGIONS)
                            + ": " + whsRegion);
        }
        if (pageNo != null && pageNo < 1) {
            throw new IllegalArgumentException("pageNo must be >= 1: " + pageNo);
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100: " + pageSize);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String whsRegion;
        private Integer pageNo;
        private Integer pageSize;
        private String whsIds;
        private String expiryStatus;
        private Long categoryIdL1;
        private String skuId;
        private String itemId;
        private String variation;
        private String itemName;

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

        public Builder whsIds(String whsIds) {
            this.whsIds = whsIds;
            return this;
        }

        public Builder expiryStatus(String expiryStatus) {
            this.expiryStatus = expiryStatus;
            return this;
        }

        public Builder categoryIdL1(Long categoryIdL1) {
            this.categoryIdL1 = categoryIdL1;
            return this;
        }

        public Builder skuId(String skuId) {
            this.skuId = skuId;
            return this;
        }

        public Builder itemId(String itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder variation(String variation) {
            this.variation = variation;
            return this;
        }

        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        public GetExpiryReportRequest build() {
            GetExpiryReportRequest request = new GetExpiryReportRequest(this);
            request.validate();
            return request;
        }
    }
}