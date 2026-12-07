package io.github.liroxlabs.shopee.api.ads.model.request;

/** Shared validation helpers for the Ads module request DTOs. */
final class AdsDateUtils {

    private AdsDateUtils() {
    }

    /**
     * Validates a DD-MM-YYYY date (the format used by all Ads endpoints),
     * e.g. {@code 30-11-2025}.
     */
    static void validate(String name, String value) {
        if (value == null || !value.matches("\\d{2}-\\d{2}-\\d{4}")) {
            throw new IllegalArgumentException(
                    name + " is required (format DD-MM-YYYY): " + value);
        }
    }
}