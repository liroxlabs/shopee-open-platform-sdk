package io.github.liroxlabs.shopee.api.ads.model.request;

/** Shared validation helpers for comma-separated id list parameters. */
final class AdsIdListUtils {

    private AdsIdListUtils() {
    }

    /**
     * Validates a comma-separated list of positive integers, e.g.
     * {@code 11111,22222}.
     *
     * @param name      parameter name for error messages
     * @param value     the comma-separated value
     * @param maxEntries maximum number of entries allowed
     */
    static void validate(String name, String value, int maxEntries) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " is required");
        }
        String[] parts = value.split(",");
        if (parts.length > maxEntries) {
            throw new IllegalArgumentException(name + " supports at most "
                    + maxEntries + " entries: " + value);
        }
        for (String part : parts) {
            if (!part.trim().matches("\\d+")) {
                throw new IllegalArgumentException(
                        name + " must be comma separated positive integers: "
                                + value);
            }
        }
    }
}