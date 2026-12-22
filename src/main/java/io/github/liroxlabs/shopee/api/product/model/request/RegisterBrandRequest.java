package io.github.liroxlabs.shopee.api.product.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.register_brand}
 * ({@code POST /api/v2/product/register_brand}).
 *
 * <p>Note: the doc parameter tree names the origin region
 * {@code brand_region}, but the official request sample body uses
 * {@code brand_country} - the sample wins (samples-win rule), so the wire
 * name is {@code brand_country}.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class RegisterBrandRequest {

    private final String originalBrandName;
    private final List<Long> categoryList;
    private final BrandProductImage productImage;
    private final String appLogoImageId;
    private final String brandWebsite;
    private final String brandDescription;
    private final String additionalInformation;
    private final String pcLogoImageId;
    @JsonProperty("brand_country")
    private final String brandRegion;
    private final List<BrandLicenseEntry> licenses;
    private final String brandRegistrationWebsite;

    private RegisterBrandRequest(
            final String originalBrandName,
            final List<Long> categoryList,
            final BrandProductImage productImage,
            final String appLogoImageId,
            final String brandWebsite,
            final String brandDescription,
            final String additionalInformation,
            final String pcLogoImageId,
            final String brandRegion,
            final List<BrandLicenseEntry> licenses,
            final String brandRegistrationWebsite) {
        this.originalBrandName = originalBrandName;
        this.categoryList = categoryList;
        this.productImage = productImage;
        this.appLogoImageId = appLogoImageId;
        this.brandWebsite = brandWebsite;
        this.brandDescription = brandDescription;
        this.additionalInformation = additionalInformation;
        this.pcLogoImageId = pcLogoImageId;
        this.brandRegion = brandRegion;
        this.licenses = licenses;
        this.brandRegistrationWebsite = brandRegistrationWebsite;
        validate();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (originalBrandName == null || originalBrandName.isEmpty()) {
            throw new IllegalArgumentException("originalBrandName is required");
        }
        if (originalBrandName.length() > 254) {
            throw new IllegalArgumentException("originalBrandName length must be <= 254");
        }
        if (categoryList == null || categoryList.isEmpty() || categoryList.size() > 50) {
            throw new IllegalArgumentException("categoryList length must be between 1 and 50");
        }
        if (productImage == null) {
            throw new IllegalArgumentException("productImage is required");
        }
        if (productImage.getImageIdList() != null) {
            if (productImage.getImageIdList().size() > 10) {
                throw new IllegalArgumentException("productImage.imageIdList length must be <= 10");
            }
            for (String id : productImage.getImageIdList()) {
                if (id == null || id.length() > 498) {
                    throw new IllegalArgumentException("productImage.imageIdList entries length must be <= 498");
                }
            }
        }
        requireLength(appLogoImageId, "appLogoImageId", 498);
        requireLength(brandWebsite, "brandWebsite", 254);
        requireLength(brandDescription, "brandDescription", 254);
        requireLength(additionalInformation, "additionalInformation", 254);
        requireLength(pcLogoImageId, "pcLogoImageId", 498);
        requireLength(brandRegion, "brandRegion", 64);
        requireLength(brandRegistrationWebsite, "brandRegistrationWebsite", 254);
        if (licenses != null) {
            for (BrandLicenseEntry license : licenses) {
                if (license == null) {
                    throw new IllegalArgumentException("licenses must not contain null entries");
                }
                license.validate();
            }
        }
    }

    private static void requireLength(String value, String name, int max) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(name + " is required");
        }
        if (value.length() > max) {
            throw new IllegalArgumentException(name + " length must be <= " + max);
        }
    }
}