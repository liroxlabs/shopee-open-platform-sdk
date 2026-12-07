package io.github.liroxlabs.shopee.api.sbs.model.request;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sbs.get_stock_movement}: queries the stock
 * movement report of the shop for a date range (max 90 days).
 *
 * <p>{@code whsRegion}, {@code startTime} and {@code endTime} are required.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetStockMovementRequest {

    /** Maximum query range in days. */
    public static final int MAX_RANGE_DAYS = 90;

    /**
     * The warehouse region to query: BR, CN, ID, MY, MX, TH, TW, PH, VN, SG.
     * Required.
     */
    private String whsRegion;

    /** The start date (YYYY-MM-DD). Required. */
    private String startTime;

    /** The end date (YYYY-MM-DD), within 90 days after the start date. Required. */
    private String endTime;

    /** The page number, starting from 1. */
    private Integer pageNo;

    /** The page size. */
    private Integer pageSize;

    /** Warehouse id list, comma-separated. */
    private String whsIds;

    /** The L1-level category id. */
    private Long categoryIdL1;

    /** The warehouse sku id filter. */
    private String skuId;

    /** The warehouse item id filter. */
    private String itemId;

    /** The item name filter. */
    private String itemName;

    /** The variation filter. */
    private String variation;

    private GetStockMovementRequest(Builder b) {
        this.whsRegion = b.whsRegion;
        this.startTime = b.startTime;
        this.endTime = b.endTime;
        this.pageNo = b.pageNo;
        this.pageSize = b.pageSize;
        this.whsIds = b.whsIds;
        this.categoryIdL1 = b.categoryIdL1;
        this.skuId = b.skuId;
        this.itemId = b.itemId;
        this.itemName = b.itemName;
        this.variation = b.variation;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("whs_region", whsRegion);
        m.put("start_time", startTime);
        m.put("end_time", endTime);
        if (pageNo != null) {
            m.put("page_no", String.valueOf(pageNo));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (whsIds != null) {
            m.put("whs_ids", whsIds);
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
        if (itemName != null) {
            m.put("item_name", itemName);
        }
        if (variation != null) {
            m.put("variation", variation);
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
        Date start = parseDate(startTime);
        if (start == null) {
            throw new IllegalArgumentException(
                    "startTime must be in YYYY-MM-DD format: " + startTime);
        }
        Date end = parseDate(endTime);
        if (end == null) {
            throw new IllegalArgumentException(
                    "endTime must be in YYYY-MM-DD format: " + endTime);
        }
        long days = (end.getTime() - start.getTime()) / (1000L * 60L * 60L * 24L);
        if (days < 0) {
            throw new IllegalArgumentException("endTime must be after startTime");
        }
        if (days > MAX_RANGE_DAYS) {
            throw new IllegalArgumentException(
                    "the time range must not exceed " + MAX_RANGE_DAYS + " days: " + days);
        }
        if (pageNo != null && pageNo < 1) {
            throw new IllegalArgumentException("pageNo must be >= 1: " + pageNo);
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100: " + pageSize);
        }
    }

    /** @return the parsed date, or null when not in YYYY-MM-DD format */
    static Date parseDate(String value) {
        if (value == null) {
            return null;
        }
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        fmt.setLenient(false);
        try {
            return fmt.parse(value);
        } catch (ParseException e) {
            return null;
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String whsRegion;
        private String startTime;
        private String endTime;
        private Integer pageNo;
        private Integer pageSize;
        private String whsIds;
        private Long categoryIdL1;
        private String skuId;
        private String itemId;
        private String itemName;
        private String variation;

        public Builder whsRegion(String whsRegion) {
            this.whsRegion = whsRegion;
            return this;
        }

        public Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder endTime(String endTime) {
            this.endTime = endTime;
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

        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        public Builder variation(String variation) {
            this.variation = variation;
            return this;
        }

        public GetStockMovementRequest build() {
            GetStockMovementRequest request = new GetStockMovementRequest(this);
            request.validate();
            return request;
        }
    }
}