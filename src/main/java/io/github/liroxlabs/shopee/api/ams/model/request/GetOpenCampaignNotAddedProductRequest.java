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
 * Request of {@code v2.ams.get_open_campaign_not_added_product}: list the
 * products of the shop that are not added to open campaigns yet.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetOpenCampaignNotAddedProductRequest {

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

    private GetOpenCampaignNotAddedProductRequest(Builder b) {
        this.pageSize = b.pageSize;
        this.cursor = b.cursor;
        this.sortBy = b.sortBy;
        this.searchType = b.searchType;
        this.searchContent = b.searchContent;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer pageSize;
        private String cursor;
        private String sortBy;
        private String searchType;
        private String searchContent;

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public Builder sortBy(String sortBy) {
            this.sortBy = sortBy;
            return this;
        }

        public Builder searchType(String searchType) {
            this.searchType = searchType;
            return this;
        }

        public Builder searchContent(String searchContent) {
            this.searchContent = searchContent;
            return this;
        }

        public GetOpenCampaignNotAddedProductRequest build() {
            GetOpenCampaignNotAddedProductRequest request =
                    new GetOpenCampaignNotAddedProductRequest(this);
            request.validate();
            return request;
        }
    }
}