package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_aitem_by_pitem_id}
 * ({@code GET /api/v2/product/get_aitem_by_pitem_id}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetAitemByPitemIdRequest {

    private final long pitemId;

    private GetAitemByPitemIdRequest(Builder b) {
        this.pitemId = b.pitemId;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private long pitemId;

        /** Required: id of the item under the SIP Primary Shop. */
        public Builder pitemId(long pitemId) {
            this.pitemId = pitemId;
            return this;
        }

        public GetAitemByPitemIdRequest build() {
            GetAitemByPitemIdRequest request = new GetAitemByPitemIdRequest(this);
            request.validate();
            return request;
        }
    }
}