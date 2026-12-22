package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_global_item_id}: map shop item
 * ids to global item ids (up to 20 item ids).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalItemIdRequest {

    /** Maximum number of item ids per call. */
    public static final int MAX_ITEM_IDS = 20;

    /** Id of shop (required). */
    private Long shopId;

    /** Item id list (required, 1..20). */
    private List<Long> itemIdList;

    private GetGlobalItemIdRequest(Long shopId, List<Long> itemIdList) {
        this.shopId = shopId;
        this.itemIdList = itemIdList;
        validate();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("shop_id", String.valueOf(shopId));
        m.put("item_id_list", GetPublishableShopRequest.join(itemIdList));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopId == null) {
            throw new IllegalArgumentException("shopId is required");
        }
        if (itemIdList == null || itemIdList.isEmpty()) {
            throw new IllegalArgumentException(
                    "itemIdList is required (1.." + MAX_ITEM_IDS + ")");
        }
        if (itemIdList.size() > MAX_ITEM_IDS) {
            throw new IllegalArgumentException(
                    "itemIdList accepts at most " + MAX_ITEM_IDS + " ids");
        }
    }
}