package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_unbind_order_list}: the orders of a
 * shop that are not yet bound to a first-mile tracking number (paged by
 * cursor).
 */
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

    private GetUnbindOrderListRequest(Builder b) {
        this.cursor = b.cursor;
        this.pageSize = b.pageSize;
        this.responseOptionalFields = b.responseOptionalFields;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String cursor;
        private Integer pageSize;
        private String responseOptionalFields;

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder responseOptionalFields(String responseOptionalFields) {
            this.responseOptionalFields = responseOptionalFields;
            return this;
        }

        public GetUnbindOrderListRequest build() {
            GetUnbindOrderListRequest request = new GetUnbindOrderListRequest(this);
            request.validate();
            return request;
        }
    }
}