package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of
 * {@code v2.global_product.search_global_attribute_value_list}: search
 * attribute values by name (limit 1..100).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchGlobalAttributeValueListRequest {

    /** Maximum page size per call. */
    public static final long MAX_LIMIT = 100;

    /** Attribute id (required). */
    private Integer attributeId;

    /** Value name to search. */
    private String valueName;

    /** Pagination cursor (0 on the first page). */
    private Long cursor;

    /** Page size (required, 1..100). */
    private Long limit;

    private SearchGlobalAttributeValueListRequest(Builder b) {
        this.attributeId = b.attributeId;
        this.valueName = b.valueName;
        this.cursor = b.cursor;
        this.limit = b.limit;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("attribute_id", attributeId);
        if (valueName != null) {
            m.put("value_name", valueName);
        }
        if (cursor != null) {
            m.put("cursor", cursor);
        }
        m.put("limit", limit);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (attributeId == null) {
            throw new IllegalArgumentException("attributeId is required");
        }
        if (limit == null || limit <= 0) {
            throw new IllegalArgumentException("limit is required");
        }
        if (limit > MAX_LIMIT) {
            throw new IllegalArgumentException(
                    "limit must be at most " + MAX_LIMIT);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer attributeId;
        private String valueName;
        private Long cursor;
        private Long limit;

        public Builder attributeId(Integer attributeId) {
            this.attributeId = attributeId;
            return this;
        }

        public Builder valueName(String valueName) {
            this.valueName = valueName;
            return this;
        }

        public Builder cursor(Long cursor) {
            this.cursor = cursor;
            return this;
        }

        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        public SearchGlobalAttributeValueListRequest build() {
            SearchGlobalAttributeValueListRequest request =
                    new SearchGlobalAttributeValueListRequest(this);
            request.validate();
            return request;
        }
    }
}