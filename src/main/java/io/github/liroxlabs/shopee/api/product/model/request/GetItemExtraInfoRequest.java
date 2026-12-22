package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.product.get_item_extra_info}
 * ({@code GET /api/v2/product/get_item_extra_info}).
 *
 * <p>{@code item_id_list} is sent as a comma-separated value
 * ({@code item_id_list=34001,34002}), as in the official sample.
 * An empty list is allowed (0-50) - the parameter is then omitted.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetItemExtraInfoRequest {

    private final List<Long> itemIdList;

    private GetItemExtraInfoRequest(Builder b) {
        this.itemIdList = b.itemIdList == null
                ? java.util.Collections.<Long>emptyList()
                : java.util.Collections.unmodifiableList(new java.util.ArrayList<Long>(b.itemIdList));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (!itemIdList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < itemIdList.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(itemIdList.get(i));
            }
            m.put("item_id_list", sb.toString());
        }
        return m;
    }

    public void validate() {
        if (itemIdList.size() > 50) {
            throw new IllegalArgumentException("itemIdList length must be between 0 and 50");
        }
        for (Long id : itemIdList) {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("itemIdList entries must be positive");
            }
        }
    }

    public static final class Builder {

        private List<Long> itemIdList;

        /** Item ids (0-50). */
        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public Builder itemIdList(Long... itemIdList) {
            return itemIdList(itemIdList == null ? null : java.util.Arrays.asList(itemIdList));
        }

        public GetItemExtraInfoRequest build() {
            GetItemExtraInfoRequest request = new GetItemExtraInfoRequest(this);
            request.validate();
            return request;
        }
    }
}