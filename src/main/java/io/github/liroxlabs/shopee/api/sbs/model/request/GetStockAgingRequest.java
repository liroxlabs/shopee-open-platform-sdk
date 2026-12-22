package io.github.liroxlabs.shopee.api.sbs.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.sbs.get_stock_aging}: queries the stock aging
 * report of the shop, with optional filters.
 *
 * <p>Only {@code whsRegion} is required.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetStockAgingRequest {

    /**
     * The warehouse region to query: BR, CN, ID, MY, MX, TH, TW, PH, VN, SG.
     * Required.
     */
    private String whsRegion;

    /** The page number, starting from 1. */
    private Integer pageNo;

    /** The page size. */
    private Integer pageSize;

    /** Search type: 1-Product Name; 2-SKU ID; 3-Variations; 4-Item ID. */
    private Integer searchType;

    /** The search keyword, bound with {@code searchType}. */
    private String keyword;

    /** Warehouse id list, comma-separated. */
    private String whsIds;

    /** Aging storage tag: 0-false; 1-true. */
    private Integer agingStorageTag;

    /** Excess storage tag: 0-false; 1-true. */
    private Integer excessStorageTag;

    /** The L1-level product category id. */
    private Long categoryId;

    private GetStockAgingRequest(
            String whsRegion,
            Integer pageNo,
            Integer pageSize,
            Integer searchType,
            String keyword,
            String whsIds,
            Integer agingStorageTag,
            Integer excessStorageTag,
            Long categoryId) {
        this.whsRegion = whsRegion;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.searchType = searchType;
        this.keyword = keyword;
        this.whsIds = whsIds;
        this.agingStorageTag = agingStorageTag;
        this.excessStorageTag = excessStorageTag;
        this.categoryId = categoryId;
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
        if (agingStorageTag != null) {
            m.put("aging_storage_tag", String.valueOf(agingStorageTag));
        }
        if (excessStorageTag != null) {
            m.put("excess_storage_tag", String.valueOf(excessStorageTag));
        }
        if (categoryId != null) {
            m.put("category_id", String.valueOf(categoryId));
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
}