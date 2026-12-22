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
 * Request of
 * {@code v2.ams.get_targeted_campaign_addable_product_list}: list the
 * products of the shop that can be added to a targeted campaign.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTargetedCampaignAddableProductListRequest {

    /** Applicable values of {@code search_type}. */
    public static final List<String> SEARCH_TYPES =
            Arrays.asList("ITEM_NAME", "ITEM_ID");

    /** Page size (required, positive). */
    private Integer pageSize;

    /** Cursor from the previous page; omit on the first page. */
    private String cursor;

    /** Sort field, e.g. {@code -sales}. */
    private String sortBy;

    /** Search type: ITEM_NAME or ITEM_ID. */
    private String searchType;

    /** Search content matching {@code searchType}. */
    private String searchContent;

    private GetTargetedCampaignAddableProductListRequest(
            Integer pageSize,
            String cursor,
            String sortBy,
            String searchType,
            String searchContent) {
        this.pageSize = pageSize;
        this.cursor = cursor;
        this.sortBy = sortBy;
        this.searchType = searchType;
        this.searchContent = searchContent;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("page_size", String.valueOf(pageSize));
        if (cursor != null) {
            m.put("cursor", cursor);
        }
        if (sortBy != null) {
            m.put("sort_by", sortBy);
        }
        if (searchType != null) {
            m.put("search_type", searchType);
        }
        if (searchContent != null) {
            m.put("search_content", searchContent);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (pageSize == null || pageSize <= 0) {
            throw new IllegalArgumentException("pageSize is required");
        }
        if (searchType != null && !SEARCH_TYPES.contains(searchType)) {
            throw new IllegalArgumentException(
                    "searchType must be ITEM_NAME or ITEM_ID: " + searchType);
        }
    }
}