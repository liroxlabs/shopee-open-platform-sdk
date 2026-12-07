package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_model_list}
 * ({@code GET /api/v2/product/get_model_list}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetModelListRequest {

    private final long itemId;

    private GetModelListRequest(Builder b) {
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

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        public GetModelListRequest build() {
            GetModelListRequest request = new GetModelListRequest(this);
            request.validate();
            return request;
        }
    }
}