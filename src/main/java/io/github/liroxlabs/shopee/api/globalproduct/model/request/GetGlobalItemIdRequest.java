package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_global_item_id}: map shop item
 * ids to global item ids (up to 20 item ids).
 */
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

    private GetGlobalItemIdRequest(Builder b) {
        this.shopId = b.shopId;
        this.itemIdList = b.itemIdList;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long shopId;
        private List<Long> itemIdList;

        public Builder shopId(Long shopId) {
            this.shopId = shopId;
            return this;
        }

        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public GetGlobalItemIdRequest build() {
            GetGlobalItemIdRequest request =
                    new GetGlobalItemIdRequest(this);
            request.validate();
            return request;
        }
    }
}