package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_mart_item_mapping_by_id}
 * ({@code POST /api/v2/product/get_mart_item_mapping_by_id}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMartItemMappingByIdRequest {

    /** Item ID of the item in the Mart shop. */
    private Long martItemId;

    /** Outlet shop ids used to filter the mapping results. */
    private List<Long> outletShopIdList;

    private GetMartItemMappingByIdRequest(Builder b) {
        this.martItemId = b.martItemId;
        this.outletShopIdList = b.outletShopIdList == null
                ? null : new ArrayList<Long>(b.outletShopIdList);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (martItemId == null) {
            throw new IllegalArgumentException("martItemId is required");
        }
        if (outletShopIdList == null || outletShopIdList.isEmpty()) {
            throw new IllegalArgumentException("outletShopIdList is required");
        }
        for (Long shopId : outletShopIdList) {
            if (shopId == null) {
                throw new IllegalArgumentException(
                        "outletShopIdList must not contain null entries");
            }
        }
    }

    public static final class Builder {

        private Long martItemId;
        private List<Long> outletShopIdList;

        /** Required: item ID in the Mart shop. */
        public Builder martItemId(long martItemId) {
            this.martItemId = martItemId;
            return this;
        }

        /** Required: outlet shop id filter. */
        public Builder outletShopIdList(List<Long> outletShopIdList) {
            this.outletShopIdList = outletShopIdList;
            return this;
        }

        public GetMartItemMappingByIdRequest build() {
            GetMartItemMappingByIdRequest request = new GetMartItemMappingByIdRequest(this);
            request.validate();
            return request;
        }
    }
}