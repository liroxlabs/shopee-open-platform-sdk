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
 * Request of {@code v2.product.get_main_item_list}
 * ({@code GET /api/v2/product/get_main_item_list}).
 *
 * <p>{@code directItemId} is sent as a JSON-style array query value
 * ({@code direct_item_id=[801931707]}), as in the official sample.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetMainItemListRequest {

    private final List<Long> directItemId;

    private GetMainItemListRequest(Builder b) {
        this.directItemId = b.directItemId == null
                ? null
                : Collections.unmodifiableList(new ArrayList<Long>(b.directItemId));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (directItemId != null && !directItemId.isEmpty()) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < directItemId.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(directItemId.get(i));
            }
            sb.append(']');
            m.put("direct_item_id", sb.toString());
        }
        return m;
    }

    public void validate() {
        if (directItemId == null || directItemId.isEmpty()) {
            throw new IllegalArgumentException("directItemId must not be empty");
        }
        for (Long id : directItemId) {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("directItemId entries must be positive");
            }
        }
    }

    public static final class Builder {

        private List<Long> directItemId;

        /** Required: item ids of direct shops. */
        public Builder directItemId(List<Long> directItemId) {
            this.directItemId = directItemId;
            return this;
        }

        public Builder directItemId(Long... directItemId) {
            return directItemId(directItemId == null ? null : java.util.Arrays.asList(directItemId));
        }

        public GetMainItemListRequest build() {
            GetMainItemListRequest request = new GetMainItemListRequest(this);
            request.validate();
            return request;
        }
    }
}