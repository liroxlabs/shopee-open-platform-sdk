package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_vehicle_list_by_compatibility_detail}
 * ({@code GET /api/v2/product/get_vehicle_list_by_compatibility_detail}).
 *
 * <p>{@code compatibilityDetails} is {@code Brand}, {@code Model},
 * {@code Year} or {@code Version} - which level of the vehicle chain the
 * response list returns.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetVehicleListByCompatibilityDetailRequest {

    private final String compatibilityDetails;
    private final long brandId;
    private final long modelId;
    private final long yearId;
    private final String language;

    private GetVehicleListByCompatibilityDetailRequest(Builder b) {
        this.compatibilityDetails = b.compatibilityDetails;
        this.brandId = b.brandId;
        this.modelId = b.modelId;
        this.yearId = b.yearId;
        this.language = b.language;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("compatibility_details", compatibilityDetails);
        m.put("brand_id", String.valueOf(brandId));
        m.put("model_id", String.valueOf(modelId));
        m.put("year_id", String.valueOf(yearId));
        m.put("language", language);
        return m;
    }

    public void validate() {
        if (!"Brand".equals(compatibilityDetails) && !"Model".equals(compatibilityDetails)
                && !"Year".equals(compatibilityDetails) && !"Version".equals(compatibilityDetails)) {
            throw new IllegalArgumentException(
                    "compatibilityDetails must be Brand, Model, Year or Version");
        }
        if (brandId <= 0) {
            throw new IllegalArgumentException("brandId is required");
        }
        if (modelId < 0) {
            throw new IllegalArgumentException("modelId must be >= 0");
        }
        if (yearId < 0) {
            throw new IllegalArgumentException("yearId must be >= 0");
        }
        if (language == null || language.trim().isEmpty()) {
            throw new IllegalArgumentException("language is required");
        }
    }

    public static final class Builder {

        private String compatibilityDetails;
        private long brandId;
        private long modelId;
        private long yearId;
        private String language;

        /** Required: Brand / Model / Year / Version. */
        public Builder compatibilityDetails(String compatibilityDetails) {
            this.compatibilityDetails = compatibilityDetails;
            return this;
        }

        /** Required: id of the brand. */
        public Builder brandId(long brandId) {
            this.brandId = brandId;
            return this;
        }

        /** Required: id of the model (0 when the level is not set). */
        public Builder modelId(long modelId) {
            this.modelId = modelId;
            return this;
        }

        /** Required: id of the year (0 when the level is not set). */
        public Builder yearId(long yearId) {
            this.yearId = yearId;
            return this;
        }

        /** Required: language, e.g. {@code en} / {@code pt-br}. */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public GetVehicleListByCompatibilityDetailRequest build() {
            GetVehicleListByCompatibilityDetailRequest request =
                    new GetVehicleListByCompatibilityDetailRequest(this);
            request.validate();
            return request;
        }
    }
}