package io.github.liroxlabs.shopee.api.order.model.request;

/**
 * Package-private helper that validates the {@code *_list} request parameters
 * of the order APIs: an English-comma separated list of ids with at most
 * {@code maxEntries} entries (Shopee limit [1,50] for order / booking /
 * package ids).
 */
final class IdListParam {

    private IdListParam() {
    }

    /**
     * @param paramName   the wire name, used in error messages
     * @param value       the comma separated list
     * @param maxEntries  maximum number of entries
     * @throws IllegalArgumentException when the list is blank or exceeds the limit
     */
    static void validate(String paramName, String value, int maxEntries) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(paramName + " is required");
        }
        int count = 0;
        for (String token : value.split(",")) {
            if (!token.trim().isEmpty()) {
                count++;
            }
        }
        if (count < 1) {
            throw new IllegalArgumentException(paramName + " must contain at least one id");
        }
        if (count > maxEntries) {
            throw new IllegalArgumentException(
                    paramName + " may contain at most " + maxEntries + " ids (Shopee limitation)");
        }
    }
}