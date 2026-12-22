package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.get_unbind_order_list}: the orders of a
 * shop that are not yet bound to a first-mile tracking number (paged by
 * cursor).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetUnbindOrderListRequest {

    /** Starting entry of the page (default empty). */
    private String cursor;

    /** Maximum number of entries per page. */
    private Integer pageSize;

    /**
     * Comma separated list of optional response fields to include
     * (e.g. {@code logistics_status,package_number}).
     */
    private String responseOptionalFields;

    private GetUnbindOrderListRequest(String cursor, Integer pageSize, String responseOptionalFields) {
        this.cursor = cursor;
        this.pageSize = pageSize;
        this.responseOptionalFields = responseOptionalFields;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (cursor != null) {
            m.put("cursor", cursor);
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        if (responseOptionalFields != null) {
            m.put("response_optional_fields", responseOptionalFields);
        }
        return m;
    }

    /** @throws IllegalArgumentException when fields are invalid */
    public void validate() {
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be 1-100: " + pageSize);
        }
    }
}