package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Request of {@code v2.product.get_comment}
 * ({@code GET /api/v2/product/get_comment}).
 *
 * <p>{@code cursor} defaults to the empty string (first page).
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class GetCommentRequest {

    private final long itemId;
    private final long commentId;
    private final String cursor;
    private final int pageSize;

    private GetCommentRequest(
            final long itemId,
            final long commentId,
            final String cursor,
            final int pageSize) {
        this.itemId = itemId;
        this.commentId = commentId;
        this.cursor = cursor == null ? "" : cursor;
        this.pageSize = pageSize;
        validate();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("item_id", String.valueOf(itemId));
        m.put("comment_id", String.valueOf(commentId));
        if (cursor != null && !cursor.isEmpty()) {
            m.put("cursor", cursor);
        }
        m.put("page_size", String.valueOf(pageSize));
        return m;
    }

    public void validate() {
        if (itemId <= 0) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (commentId <= 0) {
            throw new IllegalArgumentException("commentId is required");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("pageSize must be between 1 and 100");
        }
    }
}