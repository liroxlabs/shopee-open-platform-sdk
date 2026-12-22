package io.github.liroxlabs.shopee.api.bundledeal.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.bundle_deal.get_bundle_deal} and
 * {@code get_bundle_deal_item} (both
 * {@code GET /api/v2/bundle_deal/...}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBundleDealIdRequest {

    private Long bundleDealId;

    private GetBundleDealIdRequest(Long bundleDealId) {
        this.bundleDealId = bundleDealId;
        validate();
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
}