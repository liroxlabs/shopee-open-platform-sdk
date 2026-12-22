package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_kit_item_info}
 * ({@code GET /api/v2/product/get_kit_item_info}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetKitItemInfoRequest {

    private final long itemId;

    private GetKitItemInfoRequest(final long itemId) {
        this.itemId = itemId;
        validate();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("item_id", String.valueOf(itemId));
        return m;
    }

    public void validate() {
        if (itemId <= 0) {
            throw new IllegalArgumentException("itemId is required");
        }
    }
}