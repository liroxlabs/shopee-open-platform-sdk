package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_mart_item_by_outlet_item_id}
 * ({@code POST /api/v2/product/get_mart_item_by_outlet_item_id}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMartItemByOutletItemIdRequest {

    /** Item ID of the item in the outlet shop. */
    private Long outletItemId;

    private GetMartItemByOutletItemIdRequest(Long outletItemId) {
        this.outletItemId = outletItemId;
        validate();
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
}