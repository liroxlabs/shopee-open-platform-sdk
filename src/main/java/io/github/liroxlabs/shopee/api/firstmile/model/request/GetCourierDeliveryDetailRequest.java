package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_courier_delivery_detail}: the detail
 * of one courier delivery binding id (orders paged by cursor).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryDetailRequest {

    /** The binding id. Required. */
    private String bindingId;

    /** Starting entry of the page (default empty). */
    private String cursor;

    /** Maximum number of entries per page. */
    private Long pageSize;

    private GetCourierDeliveryDetailRequest(Builder b) {
        this.bindingId = b.bindingId;
        this.cursor = b.cursor;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("binding_id", bindingId);
        if (cursor != null) {
            m.put("cursor", cursor);
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (bindingId == null || bindingId.isEmpty()) {
            throw new IllegalArgumentException("bindingId is required");
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("pageSize must be 1-100: " + pageSize);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String bindingId;
        private String cursor;
        private Long pageSize;

        public Builder bindingId(String bindingId) {
            this.bindingId = bindingId;
            return this;
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetCourierDeliveryDetailRequest build() {
            GetCourierDeliveryDetailRequest request =
                    new GetCourierDeliveryDetailRequest(this);
            request.validate();
            return request;
        }
    }
}