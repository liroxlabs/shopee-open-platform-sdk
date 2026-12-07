package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_item_tenure_info}
 * ({@code POST /api/v2/product/get_item_tenure_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemTenureInfoRequest {

    /**
     * Item id. Leave 0 (default) to only get the shop tenure info.
     */
    private Long itemId;

    private GetItemTenureInfoRequest(Builder b) {
        this.itemId = b.itemId == null ? 0L : b.itemId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemId < 0) {
            throw new IllegalArgumentException("itemId must not be negative");
        }
    }

    public static final class Builder {

        private Long itemId;

        /** Optional: item id (0 = shop-level tenure info). */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        public GetItemTenureInfoRequest build() {
            GetItemTenureInfoRequest request = new GetItemTenureInfoRequest(this);
            request.validate();
            return request;
        }
    }
}