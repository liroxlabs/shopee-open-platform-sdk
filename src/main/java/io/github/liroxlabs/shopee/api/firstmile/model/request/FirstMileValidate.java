package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.List;

/** Shared validation helpers for the FirstMile module request DTOs. */
final class FirstMileValidate {

    private FirstMileValidate() {
    }

    /** Validates a required YYYY-MM-DD date. */
    static void date(String name, String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(name + " is required (format YYYY-MM-DD)");
        }
        if (!value.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException(name + " is invalid (format YYYY-MM-DD): " + value);
        }
    }

    /** Validates a required non-empty order list (max 50 entries, order_sn set). */
    static void orderList(String name, List<FirstMileOrderEntry> entries) {
        if (entries == null || entries.isEmpty()) {
            throw new IllegalArgumentException(name + " must contain at least one entry");
        }
        if (entries.size() > 50) {
            throw new IllegalArgumentException(name + " supports at most 50 entries: "
                    + entries.size());
        }
        for (FirstMileOrderEntry entry : entries) {
            if (entry == null || entry.getOrderSn() == null
                    || entry.getOrderSn().isEmpty()) {
                throw new IllegalArgumentException(
                        "each " + name + " entry needs a non-empty orderSn");
            }
        }
    }

    /** Validates a required non-empty id list (max 50 entries). */
    static void idList(String name, List<String> ids, int maxEntries) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException(name + " must contain at least one id");
        }
        if (ids.size() > maxEntries) {
            throw new IllegalArgumentException(name + " supports at most " + maxEntries
                    + " entries: " + ids.size());
        }
        for (String id : ids) {
            if (id == null || id.isEmpty()) {
                throw new IllegalArgumentException(name + " must not contain empty ids");
            }
        }
    }
}