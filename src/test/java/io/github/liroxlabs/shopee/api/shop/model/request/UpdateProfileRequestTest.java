package io.github.liroxlabs.shopee.api.shop.model.request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UpdateProfileRequestTest {

    @Test
    void buildsValidRequest() {
        UpdateProfileRequest.builder()
                .shopName("Shopee 24h Offical Shop")
                .shopLogo("https://cf.shopee.sg/file/8424390be4677b0b3c37ce6499ce261a")
                .description("Welcome to our shop")
                .build()
                .toPayload();
    }

    @Test
    void rejectsMissingFields() {
        assertThrows(IllegalArgumentException.class, () -> UpdateProfileRequest.builder()
                .shopLogo("l").description("d").build());
        assertThrows(IllegalArgumentException.class, () -> UpdateProfileRequest.builder()
                .shopName("n").description("d").build());
        assertThrows(IllegalArgumentException.class, () -> UpdateProfileRequest.builder()
                .shopName("n").shopLogo("l").build());
    }
}