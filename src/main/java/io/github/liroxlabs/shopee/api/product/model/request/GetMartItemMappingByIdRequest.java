package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Request of {@code v2.product.get_mart_item_mapping_by_id}
 * ({@code POST /api/v2/product/get_mart_item_mapping_by_id}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMartItemMappingByIdRequest {

    /** Item ID of the item in the Mart shop. */
    private Long martItemId;

    /** Outlet shop ids used to filter the mapping results. */
    private List<Long> outletShopIdList;

    private GetMartItemMappingByIdRequest(Long martItemId, List<Long> outletShopIdList) {
        this.martItemId = martItemId;
        this.outletShopIdList = outletShopIdList == null
                ? null : new ArrayList<Long>(outletShopIdList);
        validate();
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
}