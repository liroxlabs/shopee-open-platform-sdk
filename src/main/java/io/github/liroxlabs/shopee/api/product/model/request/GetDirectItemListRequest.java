package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_direct_item_list}
 * ({@code GET /api/v2/product/get_direct_item_list}).
 *
 * <p>{@code mainItemId} is sent as a JSON-style array query value
 * ({@code main_item_id=[801931707]}), as in the official sample.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetDirectItemListRequest {

    private final List<Long> mainItemId;

    private GetDirectItemListRequest(Builder b) {
        this.mainItemId = b.mainItemId == null
                ? null
                : Collections.unmodifiableList(new ArrayList<Long>(b.mainItemId));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (mainItemId != null && !mainItemId.isEmpty()) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < mainItemId.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(mainItemId.get(i));
            }
            sb.append(']');
            m.put("main_item_id", sb.toString());
        }
        return m;
    }

    public void validate() {
        if (mainItemId == null || mainItemId.isEmpty()) {
            throw new IllegalArgumentException("mainItemId must not be empty");
        }
        for (Long id : mainItemId) {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("mainItemId entries must be positive");
            }
        }
    }

    public static final class Builder {

        private List<Long> mainItemId;

        /** Required: item ids of the main shop. */
        public Builder mainItemId(List<Long> mainItemId) {
            this.mainItemId = mainItemId;
            return this;
        }

        public Builder mainItemId(Long... mainItemId) {
            return mainItemId(mainItemId == null ? null : java.util.Arrays.asList(mainItemId));
        }

        public GetDirectItemListRequest build() {
            GetDirectItemListRequest request = new GetDirectItemListRequest(this);
            request.validate();
            return request;
        }
    }
}