package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_ssp_detail}
 * ({@code GET /api/v2/product/get_ssp_detail}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetSspDetailRequest {

    private final long sspId;

    private final Long csspId;

    private GetSspDetailRequest(final long sspId, final Long csspId) {
        this.sspId = sspId;
        this.csspId = csspId;
        validate();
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
}