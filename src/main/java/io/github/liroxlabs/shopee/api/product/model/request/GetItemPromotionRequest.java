package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.product.get_item_promotion}
 * ({@code GET /api/v2/product/get_item_promotion}).
 *
 * <p>{@code item_id_list} is sent comma-separated, 1-50 items.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetItemPromotionRequest {

    private final List<Long> itemIdList;

    private GetItemPromotionRequest(Builder b) {
        this.itemIdList = b.itemIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < itemIdList.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(itemIdList.get(i));
        }
        m.put("item_id_list", sb.toString());
        return m;
    }

    public void validate() {
        if (itemIdList == null || itemIdList.isEmpty() || itemIdList.size() > 50) {
            throw new IllegalArgumentException("itemIdList length must be between 1 and 50");
        }
        for (Long id : itemIdList) {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("itemIdList entries must be positive");
            }
        }
    }

    public static final class Builder {

        private List<Long> itemIdList;

        /** Required: 1-50 item ids. */
        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public Builder itemIdList(Long... itemIdList) {
            return itemIdList(itemIdList == null ? null : java.util.Arrays.asList(itemIdList));
        }

        public GetItemPromotionRequest build() {
            GetItemPromotionRequest request = new GetItemPromotionRequest(this);
            request.validate();
            return request;
        }
    }
}