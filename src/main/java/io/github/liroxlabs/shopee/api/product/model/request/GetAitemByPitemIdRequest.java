package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_aitem_by_pitem_id}
 * ({@code GET /api/v2/product/get_aitem_by_pitem_id}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetAitemByPitemIdRequest {

    private final long pitemId;

    private GetAitemByPitemIdRequest(final long pitemId) {
        this.pitemId = pitemId;
        validate();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("pitem_id", String.valueOf(pitemId));
        return m;
    }

    public void validate() {
        if (pitemId <= 0) {
            throw new IllegalArgumentException("pitemId is required");
        }
    }
}