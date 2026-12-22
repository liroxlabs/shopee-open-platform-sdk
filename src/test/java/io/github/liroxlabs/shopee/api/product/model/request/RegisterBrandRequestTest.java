package io.github.liroxlabs.shopee.api.product.model.request;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

class RegisterBrandRequestTest {

    private RegisterBrandRequest.Builder base() {
        return RegisterBrandRequest.builder()
                .originalBrandName("Nike")
                .categoryList(Collections.singletonList(1000734L))
                .productImage(BrandProductImage.builder()
                        .imageIdList(Collections.singletonList("a478a5b31c04f21f62026116b621687f")).build())
                .appLogoImageId("e04584942474784e99f6545316b0b82d")
                .brandWebsite("http://nike.com")
                .brandDescription("Nike, Inc. is a multinational corporation")
                .additionalInformation("Nike is the largest shoe manufacturer in the US")
                .pcLogoImageId("e04584942474784e99f6545316b0b82d")
                .brandRegion("US")
                .brandRegistrationWebsite("http://nike.com/registration");
    }

    @Test
    void buildsValidRequest() {
        base().build().toPayload();
    }

    @Test
    void acceptsLicenses() {
        base().licenses(Collections.singletonList(BrandLicenseEntry.builder()
                .fileName("license.png").fileHash("hash123").build()))
                .build().toPayload();
    }

    @Test
    void rejectsMissingRequired() {
        assertThrows(IllegalArgumentException.class, () -> base()
                .originalBrandName("").build());
        assertThrows(IllegalArgumentException.class, () -> base()
                .categoryList(Collections.<Long>emptyList()).build());
        assertThrows(IllegalArgumentException.class, () -> base()
                .productImage(null).build());
    }

    @Test
    void rejectsInvalidLicense() {
        assertThrows(IllegalArgumentException.class, () -> base()
                .licenses(Collections.singletonList(BrandLicenseEntry.builder()
                        .fileName("a.png").build()))
                .build());
    }
}