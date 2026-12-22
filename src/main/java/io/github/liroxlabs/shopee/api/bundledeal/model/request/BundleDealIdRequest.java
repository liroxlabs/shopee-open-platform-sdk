package io.github.liroxlabs.shopee.api.bundledeal.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.bundle_deal.end_bundle_deal} and
 * {@code v2.bundle_deal.delete_bundle_deal} (both
 * {@code POST /api/v2/bundle_deal/...}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BundleDealIdRequest {

    private Long bundleDealId;

    private BundleDealIdRequest(Long bundleDealId) {
        this.bundleDealId = bundleDealId;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("bundle_deal_id", bundleDealId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (bundleDealId == null || bundleDealId < 1L) {
            throw new IllegalArgumentException("bundleDealId is required");
        }
    }
}