package io.github.liroxlabs.shopee.api.product.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.register_brand}
 * ({@code POST /api/v2/product/register_brand}).
 *
 * <p>Note: the doc parameter tree names the origin region
 * {@code brand_region}, but the official request sample body uses
 * {@code brand_country} - the sample wins (samples-win rule), so the wire
 * name is {@code brand_country}.
 */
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

    private RegisterBrandRequest(Builder b) {
        this.originalBrandName = b.originalBrandName;
        this.categoryList = b.categoryList;
        this.productImage = b.productImage;
        this.appLogoImageId = b.appLogoImageId;
        this.brandWebsite = b.brandWebsite;
        this.brandDescription = b.brandDescription;
        this.additionalInformation = b.additionalInformation;
        this.pcLogoImageId = b.pcLogoImageId;
        this.brandRegion = b.brandRegion;
        this.licenses = b.licenses;
        this.brandRegistrationWebsite = b.brandRegistrationWebsite;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String originalBrandName;
        private List<Long> categoryList;
        private BrandProductImage productImage;
        private String appLogoImageId;
        private String brandWebsite;
        private String brandDescription;
        private String additionalInformation;
        private String pcLogoImageId;
        private String brandRegion;
        private List<BrandLicenseEntry> licenses;
        private String brandRegistrationWebsite;

        /** Required: brand name (length &lt;= 254). */
        public Builder originalBrandName(String originalBrandName) {
            this.originalBrandName = originalBrandName;
            return this;
        }

        /** Required: L1/L2 category ids (1-50). */
        public Builder categoryList(List<Long> categoryList) {
            this.categoryList = categoryList;
            return this;
        }

        /** Required: product images of the brand. */
        public Builder productImage(BrandProductImage productImage) {
            this.productImage = productImage;
            return this;
        }

        /** Required: app client logo image hash. */
        public Builder appLogoImageId(String appLogoImageId) {
            this.appLogoImageId = appLogoImageId;
            return this;
        }

        /** Required: official website of the brand. */
        public Builder brandWebsite(String brandWebsite) {
            this.brandWebsite = brandWebsite;
            return this;
        }

        /** Required: brand description. */
        public Builder brandDescription(String brandDescription) {
            this.brandDescription = brandDescription;
            return this;
        }

        /** Required: additional notes or comments. */
        public Builder additionalInformation(String additionalInformation) {
            this.additionalInformation = additionalInformation;
            return this;
        }

        /** Required: pc client logo image hash. */
        public Builder pcLogoImageId(String pcLogoImageId) {
            this.pcLogoImageId = pcLogoImageId;
            return this;
        }

        /** Required: origin region of the brand (wire name {@code brand_country}). */
        public Builder brandRegion(String brandRegion) {
            this.brandRegion = brandRegion;
            return this;
        }

        /** Optional: registration certificates (blacklisted brands). */
        public Builder licenses(List<BrandLicenseEntry> licenses) {
            this.licenses = licenses;
            return this;
        }

        /** Required: link to the brand registration website. */
        public Builder brandRegistrationWebsite(String brandRegistrationWebsite) {
            this.brandRegistrationWebsite = brandRegistrationWebsite;
            return this;
        }

        public RegisterBrandRequest build() {
            RegisterBrandRequest request = new RegisterBrandRequest(this);
            request.validate();
            return request;
        }
    }
}