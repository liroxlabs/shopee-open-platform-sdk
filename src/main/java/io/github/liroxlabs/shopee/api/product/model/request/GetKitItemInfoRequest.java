package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_kit_item_info}
 * ({@code GET /api/v2/product/get_kit_item_info}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetKitItemInfoRequest {

    private final long itemId;

    private GetKitItemInfoRequest(Builder b) {
        this.itemId = b.itemId;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private long itemId;

        /** Required: id of the kit item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        public GetKitItemInfoRequest build() {
            GetKitItemInfoRequest request = new GetKitItemInfoRequest(this);
            request.validate();
            return request;
        }
    }
}