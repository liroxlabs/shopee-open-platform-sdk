package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_vehicle_list_by_compatibility_detail}
 * ({@code GET /api/v2/product/get_vehicle_list_by_compatibility_detail}).
 *
 * <p>{@code compatibilityDetails} is {@code Brand}, {@code Model},
 * {@code Year} or {@code Version} - which level of the vehicle chain the
 * response list returns.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetVehicleListByCompatibilityDetailRequest {

    private final String compatibilityDetails;
    private final long brandId;
    private final long modelId;
    private final long yearId;
    private final String language;

    private GetVehicleListByCompatibilityDetailRequest(
            final String compatibilityDetails,
            final long brandId,
            final long modelId,
            final long yearId,
            final String language) {
        this.compatibilityDetails = compatibilityDetails;
        this.brandId = brandId;
        this.modelId = modelId;
        this.yearId = yearId;
        this.language = language;
        validate();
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
}