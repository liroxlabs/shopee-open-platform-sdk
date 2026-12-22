package io.github.liroxlabs.shopee.api.shop.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop.get_shop_notification}
 * ({@code GET /api/v2/shop/get_shop_notification}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopNotificationRequest {

    /**
     * The last notification id returned on the previous page; pass 0 (the
     * default) to start from the beginning.
     */
    @Builder.Default
    private Long cursor = 0L;

    /** Page size; default 10, maximum 50. */
    @Builder.Default
    private Integer pageSize = 10;

    private GetShopNotificationRequest(Long cursor, Integer pageSize) {
        this.cursor = cursor;
        this.pageSize = pageSize;
        validate();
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
}