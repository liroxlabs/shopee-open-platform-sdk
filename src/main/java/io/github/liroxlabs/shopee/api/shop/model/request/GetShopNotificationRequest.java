package io.github.liroxlabs.shopee.api.shop.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop.get_shop_notification}
 * ({@code GET /api/v2/shop/get_shop_notification}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopNotificationRequest {

    /**
     * The last notification id returned on the previous page; pass 0 (the
     * default) to start from the beginning.
     */
    private Long cursor = 0L;

    /** Page size; default 10, maximum 50. */
    private Integer pageSize = 10;

    private GetShopNotificationRequest(Builder b) {
        this.cursor = b.cursor;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters (null values omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (cursor != null) {
            m.put("cursor", String.valueOf(cursor));
        }
        if (pageSize != null) {
            m.put("page_size", String.valueOf(pageSize));
        }
        return m;
    }

    /**
     * Validates the request.
     *
     * @throws IllegalArgumentException when page_size is out of range
     */
    public void validate() {
        if (cursor != null && cursor < 0) {
            throw new IllegalArgumentException("cursor must be a non-negative integer");
        }
        if (pageSize != null && (pageSize < 1 || pageSize > 50)) {
            throw new IllegalArgumentException("pageSize must be between 1 and 50");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long cursor = 0L;
        private Integer pageSize = 10;

        public Builder cursor(Long cursor) {
            this.cursor = cursor;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetShopNotificationRequest build() {
            GetShopNotificationRequest request = new GetShopNotificationRequest(this);
            request.validate();
            return request;
        }
    }
}