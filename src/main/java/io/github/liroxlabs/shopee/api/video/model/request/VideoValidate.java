package io.github.liroxlabs.shopee.api.video.model.request;

/** Shared validation helpers for the Video module request DTOs. */
final class VideoValidate {

    /** Applicable period types. */
    static final String[] PERIOD_TYPES = {
            "Day", "Week", "Month", "Last7d", "Last15d", "Last30d"
    };

    /** Applicable sort directions. */
    static final String[] SORTS = { "asc", "desc" };

    private VideoValidate() {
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

    /** Validates a required period type (Day / Week / Month / Last7d / Last15d / Last30d). */
    static void periodType(String name, String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(name + " is required");
        }
        for (String t : PERIOD_TYPES) {
            if (t.equalsIgnoreCase(value)) {
                return;
            }
        }
        throw new IllegalArgumentException(name + " must be one of Day/Week/Month/Last7d/Last15d/"
                + "Last30d: " + value);
    }

    /** Validates a required sort direction (asc / desc). */
    static void sort(String name, String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(name + " is required");
        }
        for (String s : SORTS) {
            if (s.equalsIgnoreCase(value)) {
                return;
            }
        }
        throw new IllegalArgumentException(name + " must be asc or desc: " + value);
    }

    /** Validates required pagination (pageNo >= 1, 1 <= pageSize <= max). */
    static void pagination(Integer pageNo, Integer pageSize) {
        if (pageNo == null || pageNo < 1) {
            throw new IllegalArgumentException("pageNo is required and must start from 1: " + pageNo);
        }
        if (pageSize == null || pageSize < 1 || pageSize > 20) {
            throw new IllegalArgumentException("pageSize must be 1-20: " + pageSize);
        }
    }
}