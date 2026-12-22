package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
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
@Builder(builderClassName = "Builder")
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

    private SearchAttributeValueListRequest(Long attributeId, String valueName, Long cursor, Long limit) {
        this.attributeId = attributeId;
        this.valueName = valueName;
        this.cursor = cursor == null ? 0L : cursor;
        this.limit = limit;
        validate();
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
}