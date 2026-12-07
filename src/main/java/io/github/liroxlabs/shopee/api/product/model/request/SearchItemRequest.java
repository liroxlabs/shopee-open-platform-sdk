package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.search_item}
 * ({@code GET /api/v2/product/search_item}).
 *
 * <p>{@code itemStatus} is sent as repeated query parameters. Searching by
 * {@code itemSku} and {@code itemName} together only returns items matching
 * {@code itemSku}; searching by either alone narrows on that field.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class SearchItemRequest {

    private final String offset;
    private final int pageSize;
    private final String itemName;
    private final Integer attributeStatus;
    private final String itemSku;
    private final List<ItemStatus> itemStatus;
    private final Boolean deboostOnly;

    private SearchItemRequest(Builder b) {
        this.offset = b.offset;
        this.pageSize = b.pageSize;
        this.itemName = b.itemName;
        this.attributeStatus = b.attributeStatus;
        this.itemSku = b.itemSku;
        this.itemStatus = b.itemStatus;
        this.deboostOnly = b.deboostOnly;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted); item_status is repeated. */
    public Map<String, List<String>> toQueryParamsMulti() {
        Map<String, List<String>> m = new LinkedHashMap<String, List<String>>();
        if (offset != null && !offset.isEmpty()) {
            m.put("offset", single(offset));
        }
        m.put("page_size", single(String.valueOf(pageSize)));
        if (itemName != null && !itemName.isEmpty()) {
            m.put("item_name", single(itemName));
        }
        if (attributeStatus != null) {
            m.put("attribute_status", single(String.valueOf(attributeStatus)));
        }
        if (itemSku != null && !itemSku.isEmpty()) {
            m.put("item_sku", single(itemSku));
        }
        if (itemStatus != null && !itemStatus.isEmpty()) {
            List<String> values = new ArrayList<String>();
            for (ItemStatus status : itemStatus) {
                if (status != null && status.value() != null) {
                    values.add(status.value());
                }
            }
            m.put("item_status", values);
        }
        if (deboostOnly != null) {
            m.put("deboost_only", single(String.valueOf(deboostOnly)));
        }
        return m;
    }

    private static List<String> single(String value) {
        List<String> list = new ArrayList<String>(1);
        list.add(value);
        return list;
    }

    public void validate() {
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
        if (attributeStatus != null && attributeStatus != 1 && attributeStatus != 2) {
            throw new IllegalArgumentException("attributeStatus must be 1 or 2");
        }
        if ((itemName == null || itemName.isEmpty()) && (itemSku == null || itemSku.isEmpty())) {
            throw new IllegalArgumentException("itemName or itemSku must be provided");
        }
    }

    public static final class Builder {

        private String offset;
        private int pageSize;
        private String itemName;
        private Integer attributeStatus;
        private String itemSku;
        private List<ItemStatus> itemStatus;
        private Boolean deboostOnly;

        /** Cursor from the previous {@code next_offset}; empty for the first page. */
        public Builder offset(String offset) {
            this.offset = offset;
            return this;
        }

        /** Entries per page, 1-100. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Item name to search for. */
        public Builder itemName(String itemName) {
            this.itemName = itemName;
            return this;
        }

        /** 1 = items lacking a required attribute, 2 = items lacking an optional attribute. */
        public Builder attributeStatus(int attributeStatus) {
            this.attributeStatus = attributeStatus;
            return this;
        }

        /** Item SKU to search for. */
        public Builder itemSku(String itemSku) {
            this.itemSku = itemSku;
            return this;
        }

        /** Optional status filter (one or several). */
        public Builder itemStatus(List<ItemStatus> itemStatus) {
            this.itemStatus = itemStatus;
            return this;
        }

        public Builder itemStatus(ItemStatus... itemStatus) {
            return itemStatus(itemStatus == null ? null : java.util.Arrays.asList(itemStatus));
        }

        /** Only return deboosted items. */
        public Builder deboostOnly(boolean deboostOnly) {
            this.deboostOnly = deboostOnly;
            return this;
        }

        public SearchItemRequest build() {
            SearchItemRequest request = new SearchItemRequest(this);
            request.validate();
            return request;
        }
    }
}