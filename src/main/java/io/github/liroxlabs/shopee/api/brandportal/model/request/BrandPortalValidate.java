package io.github.liroxlabs.shopee.api.brandportal.model.request;

import java.util.List;

/**
 * Package-private shared validation for the BrandPortal (v2.principal.*)
 * requests.
 */
final class BrandPortalValidate {

    /** Allowed currencies for amount-based metrics. */
    private static final String CURRENCY_LOCAL = "LOCAL";
    private static final String CURRENCY_USD = "USD";

    private BrandPortalValidate() {
    }

    /** @throws IllegalArgumentException when not a valid YYYY-MM-DD date */
    static void date(String name, String value) {
        if (value == null || !value.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException(name + " must be a valid date in YYYY-MM-DD format: "
                    + value);
        }
    }

    /** @throws IllegalArgumentException when empty */
    static void required(String name, String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(name + " is required");
        }
    }

    /**
     * Validates a per-entry currency: optional, but when present must be
     * LOCAL or USD (per the doc limitations).
     *
     * @throws IllegalArgumentException when the currency is not supported
     */
    static void currency(String value) {
        if (value == null || value.isEmpty()) {
            return;
        }
        if (!CURRENCY_LOCAL.equals(value) && !CURRENCY_USD.equals(value)) {
            throw new IllegalArgumentException("currency must be LOCAL or USD: " + value);
        }
    }

    /**
     * Validates an optional shop/region list: may be null (query everything)
     * or contain up to {@code maxEntries} non-null entries.
     *
     * @throws IllegalArgumentException when the list exceeds the limit
     */
    static void optionalList(String name, List<?> list, int maxEntries) {
        if (list == null) {
            return;
        }
        if (list.size() > maxEntries) {
            throw new IllegalArgumentException(name + " must contain at most " + maxEntries
                    + " entries: " + list.size());
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == null) {
                throw new IllegalArgumentException(name + "[" + i + "] must not be null");
            }
        }
    }

    /**
     * Validates a required id list (content/session/video entries): must be
     * non-null, contain 1..{@code maxEntries} entries.
     *
     * @throws IllegalArgumentException when empty or too long
     */
    static void idList(String name, List<Long> ids, int maxEntries) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException(name + " must contain at least one id");
        }
        if (ids.size() > maxEntries) {
            throw new IllegalArgumentException(name + " must contain at most " + maxEntries
                    + " ids: " + ids.size());
        }
        for (int i = 0; i < ids.size(); i++) {
            if (ids.get(i) == null) {
                throw new IllegalArgumentException(name + "[" + i + "] must not be null");
            }
        }
    }

    /** @throws IllegalArgumentException when negative */
    static void nonNegative(String name, Long value) {
        if (value != null && value < 0) {
            throw new IllegalArgumentException(name + " must be >= 0: " + value);
        }
    }

    /** @throws IllegalArgumentException when not a positive number */
    static void positive(String name, Long value) {
        if (value != null && value <= 0) {
            throw new IllegalArgumentException(name + " must be > 0: " + value);
        }
    }
}