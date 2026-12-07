package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_all_vehicle_list}
 * ({@code GET /api/v2/product/get_all_vehicle_list}).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetAllVehicleListRequest {

    private final int pageSize;
    private final long offset;
    private final String language;

    private GetAllVehicleListRequest(Builder b) {
        this.pageSize = b.pageSize;
        this.offset = b.offset;
        this.language = b.language;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private int pageSize;
        private long offset;
        private String language;

        /** Required: page size, max 100. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Required: starting entry of the page. */
        public Builder offset(long offset) {
            this.offset = offset;
            return this;
        }

        /** Required: language, e.g. {@code en} / {@code pt-br}. */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public GetAllVehicleListRequest build() {
            GetAllVehicleListRequest request = new GetAllVehicleListRequest(this);
            request.validate();
            return request;
        }
    }
}