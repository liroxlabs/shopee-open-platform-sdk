package io.github.liroxlabs.shopee.api.merchant.model;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Double-sided cursor used by the merchant warehouse endpoints.
 *
 * <p>First page: pass {@code nextId = 0} (or leave it null) and the
 * desired {@code pageSize}. Following pages: reuse the cursor returned
 * by the previous call.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DoubleSidedCursor {

    /** Limit of one page: 1..30. */
    public static final int MAX_PAGE_SIZE = 30;

    /** Cursor of the next page (0 or null for the first page). */
    private Long nextId;

    /** Cursor of the previous page. */
    private Long prevId;

    /** The size of one page (1..30). */
    private Integer pageSize;

    /** JSON payload for the POST request (only non-null fields). */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        if (nextId != null) {
            m.put("next_id", nextId);
        }
        if (prevId != null) {
            m.put("prev_id", prevId);
        }
        if (pageSize != null) {
            m.put("page_size", pageSize);
        }
        return m;
    }

    /** @throws IllegalArgumentException when the cursor is incomplete */
    public void validate() {
        if (pageSize == null || pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException(
                    "cursor.pageSize is required (1.." + MAX_PAGE_SIZE + ")");
        }
        if (nextId != null && nextId < 0L) {
            throw new IllegalArgumentException("cursor.nextId must be >= 0");
        }
        if (prevId != null && prevId < 0L) {
            throw new IllegalArgumentException("cursor.prevId must be >= 0");
        }
    }
}