package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.search_attribute_value_list}
 * ({@code POST /api/v2/product/search_attribute_value_list}).
 *
 * <p>Note: this endpoint's envelope uses {@code msg} (not {@code message})
 * plus an extra {@code debug_message} field; both are read by the core.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchAttributeValueListRequest {

    private Long attributeId;

    /** Search keywords of the attribute value name. */
    private String valueName;

    /** Pagination cursor. */
    private Long cursor;

    /** Page size, 1 to 100. */
    private Long limit;

    private SearchAttributeValueListRequest(Builder b) {
        this.attributeId = b.attributeId;
        this.valueName = b.valueName;
        this.cursor = b.cursor == null ? 0L : b.cursor;
        this.limit = b.limit;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (attributeId == null) {
            throw new IllegalArgumentException("attributeId is required");
        }
        if (valueName == null || valueName.isEmpty()) {
            throw new IllegalArgumentException("valueName is required");
        }
        if (limit == null || limit < 1 || limit > 100) {
            throw new IllegalArgumentException("limit must be between 1 and 100");
        }
    }

    public static final class Builder {

        private Long attributeId;
        private String valueName;
        private Long cursor;
        private Long limit;

        /** Required: id of the attribute. */
        public Builder attributeId(long attributeId) {
            this.attributeId = attributeId;
            return this;
        }

        /** Required: search keywords of the attribute value. */
        public Builder valueName(String valueName) {
            this.valueName = valueName;
            return this;
        }

        /** Optional: pagination cursor (default 0). */
        public Builder cursor(long cursor) {
            this.cursor = cursor;
            return this;
        }

        /** Required: page size, 1 to 100. */
        public Builder limit(long limit) {
            this.limit = limit;
            return this;
        }

        public SearchAttributeValueListRequest build() {
            SearchAttributeValueListRequest request = new SearchAttributeValueListRequest(this);
            request.validate();
            return request;
        }
    }
}