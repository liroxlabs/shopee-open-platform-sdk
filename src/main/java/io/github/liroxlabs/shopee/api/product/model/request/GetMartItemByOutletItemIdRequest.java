package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_mart_item_by_outlet_item_id}
 * ({@code POST /api/v2/product/get_mart_item_by_outlet_item_id}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMartItemByOutletItemIdRequest {

    /** Item ID of the item in the outlet shop. */
    private Long outletItemId;

    private GetMartItemByOutletItemIdRequest(Builder b) {
        this.outletItemId = b.outletItemId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (outletItemId == null) {
            throw new IllegalArgumentException("outletItemId is required");
        }
    }

    public static final class Builder {

        private Long outletItemId;

        /** Required: item ID in the outlet shop. */
        public Builder outletItemId(long outletItemId) {
            this.outletItemId = outletItemId;
            return this;
        }

        public GetMartItemByOutletItemIdRequest build() {
            GetMartItemByOutletItemIdRequest request = new GetMartItemByOutletItemIdRequest(this);
            request.validate();
            return request;
        }
    }
}