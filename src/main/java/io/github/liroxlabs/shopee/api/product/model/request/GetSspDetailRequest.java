package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_ssp_detail}
 * ({@code GET /api/v2/product/get_ssp_detail}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetSspDetailRequest {

    private final long sspId;

    private final Long csspId;

    private GetSspDetailRequest(Builder b) {
        this.sspId = b.sspId;
        this.csspId = b.csspId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("ssp_id", String.valueOf(sspId));
        if (csspId != null) {
            m.put("cssp_id", String.valueOf(csspId));
        }
        return m;
    }

    public void validate() {
        if (sspId <= 0) {
            throw new IllegalArgumentException("sspId is required");
        }
    }

    public static final class Builder {

        private long sspId;
        private Long csspId;

        /** Required: id of the SSP. */
        public Builder sspId(long sspId) {
            this.sspId = sspId;
            return this;
        }

        /** Optional: id of the country-specific product. */
        public Builder csspId(long csspId) {
            this.csspId = csspId;
            return this;
        }

        public GetSspDetailRequest build() {
            GetSspDetailRequest request = new GetSspDetailRequest(this);
            request.validate();
            return request;
        }
    }
}