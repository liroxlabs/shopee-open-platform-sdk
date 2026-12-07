package io.github.liroxlabs.shopee.api.bundledeal.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.bundle_deal.get_bundle_deal} and
 * {@code get_bundle_deal_item} (both
 * {@code GET /api/v2/bundle_deal/...}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBundleDealIdRequest {

    private Long bundleDealId;

    private GetBundleDealIdRequest(Builder b) {
        this.bundleDealId = b.bundleDealId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("bundle_deal_id", String.valueOf(bundleDealId));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (bundleDealId == null || bundleDealId < 1L) {
            throw new IllegalArgumentException("bundleDealId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long bundleDealId;

        public Builder bundleDealId(Long bundleDealId) {
            this.bundleDealId = bundleDealId;
            return this;
        }

        public GetBundleDealIdRequest build() {
            GetBundleDealIdRequest request = new GetBundleDealIdRequest(this);
            request.validate();
            return request;
        }
    }
}