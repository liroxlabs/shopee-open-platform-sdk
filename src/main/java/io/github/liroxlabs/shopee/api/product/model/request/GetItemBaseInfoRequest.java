package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.product.get_item_base_info}
 * ({@code GET /api/v2/product/get_item_base_info}).
 *
 * <p>{@code item_id_list} is sent as a JSON-style array value
 * ({@code item_id_list=[34001,34002]}), as in the official sample;
 * 0-50 items (empty list omits the parameter).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetItemBaseInfoRequest {

    private final List<Long> itemIdList;
    private final boolean needTaxInfo;
    private final boolean needComplaintPolicy;

    private GetItemBaseInfoRequest(Builder b) {
        this.itemIdList = b.itemIdList == null
                ? java.util.Collections.<Long>emptyList()
                : java.util.Collections.unmodifiableList(new java.util.ArrayList<Long>(b.itemIdList));
        this.needTaxInfo = b.needTaxInfo;
        this.needComplaintPolicy = b.needComplaintPolicy;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (!itemIdList.isEmpty()) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < itemIdList.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(itemIdList.get(i));
            }
            m.put("item_id_list", sb.append(']').toString());
        }
        m.put("need_tax_info", String.valueOf(needTaxInfo));
        m.put("need_complaint_policy", String.valueOf(needComplaintPolicy));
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
        private boolean needTaxInfo;
        private boolean needComplaintPolicy;

        /** Item ids (0-50). */
        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public Builder itemIdList(Long... itemIdList) {
            return itemIdList(itemIdList == null ? null : java.util.Arrays.asList(itemIdList));
        }

        /** Whether tax info is returned. */
        public Builder needTaxInfo(boolean needTaxInfo) {
            this.needTaxInfo = needTaxInfo;
            return this;
        }

        /** Whether the complaint policy is returned (PL local sellers). */
        public Builder needComplaintPolicy(boolean needComplaintPolicy) {
            this.needComplaintPolicy = needComplaintPolicy;
            return this;
        }

        public GetItemBaseInfoRequest build() {
            GetItemBaseInfoRequest request = new GetItemBaseInfoRequest(this);
            request.validate();
            return request;
        }
    }
}