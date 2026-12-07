package io.github.liroxlabs.shopee.api.order.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;


/**
 * Request of {@code v2.order.get_shipment_list}
 * ({@code GET /api/v2/order/get_shipment_list}).
 *
 * <p>Orders with status READY_TO_SHIP or RETRY_SHIP are returned.
 * Shopee limitations enforced by {@link #validate()} (called from
 * {@link Builder#build()}): {@code page_size} between 1 and 100.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetShipmentListRequest {

    private final int pageSize;
    private final String cursor;

    private GetShipmentListRequest(Builder b) {
        this.pageSize = b.pageSize;
        this.cursor = b.cursor;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Serializes non-null fields to snake_case query parameters. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("page_size", String.valueOf(pageSize));
        if (cursor != null && !cursor.isEmpty()) {
            m.put("cursor", cursor);
        }
        return m;
    }

    /** Validates the required fields. */
    public void validate() {
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
    }

    public static final class Builder {

        private int pageSize;
        private String cursor;

        /** Required: entries per page, 1-100. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Cursor of the next page (from {@code GetShipmentListResult.getNextCursor()}). */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public GetShipmentListRequest build() {
            GetShipmentListRequest request = new GetShipmentListRequest(this);
            request.validate();
            return request;
        }
    }
}