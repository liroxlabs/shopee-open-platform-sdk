package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_all_vehicle_list}
 * ({@code GET /api/v2/product/get_all_vehicle_list}).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetAllVehicleListRequest {

    private final int pageSize;
    private final long offset;
    private final String language;

    private GetAllVehicleListRequest(final int pageSize, final long offset, final String language) {
        this.pageSize = pageSize;
        this.offset = offset;
        this.language = language;
        validate();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("page_size", String.valueOf(pageSize));
        m.put("offset", String.valueOf(offset));
        m.put("language", language);
        return m;
    }

    public void validate() {
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
        if (offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0");
        }
        if (language == null || language.trim().isEmpty()) {
            throw new IllegalArgumentException("language is required");
        }
    }
}