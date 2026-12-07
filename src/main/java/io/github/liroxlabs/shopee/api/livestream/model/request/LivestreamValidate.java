package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.List;

/** Shared validation helpers for the Livestream module request DTOs. */
final class LivestreamValidate {

    private LivestreamValidate() {
    }

    /** Validates a required non-empty item list whose entries carry both ids. */
    static void itemList(String name, List<LivestreamItemEntry> entries) {
        if (entries == null || entries.isEmpty()) {
            throw new IllegalArgumentException(name + " must contain at least one entry");
        }
        for (LivestreamItemEntry entry : entries) {
            if (entry == null || entry.getItemId() == null
                    || entry.getShopId() == null) {
                throw new IllegalArgumentException(
                        "each " + name + " entry needs itemId and shopId");
            }
        }
    }

    /** Validates a pagination offset (>= 0). */
    static void offset(String name, Integer offset) {
        if (offset == null) {
            throw new IllegalArgumentException(name + " is required");
        }
        if (offset < 0) {
            throw new IllegalArgumentException(name + " must be >= 0: " + offset);
        }
    }

    /** Validates a required page size in 1-100. */
    static void pageSize(String name, Integer pageSize) {
        if (pageSize == null) {
            throw new IllegalArgumentException(name + " is required");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException(name + " must be 1-100: " + pageSize);
        }
    }
}