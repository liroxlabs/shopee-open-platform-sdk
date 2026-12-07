package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_comment}
 * ({@code GET /api/v2/product/get_comment}).
 *
 * <p>{@code cursor} defaults to the empty string (first page).
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetCommentRequest {

    private final long itemId;
    private final long commentId;
    private final String cursor;
    private final int pageSize;

    private GetCommentRequest(Builder b) {
        this.itemId = b.itemId;
        this.commentId = b.commentId;
        this.cursor = b.cursor == null ? "" : b.cursor;
        this.pageSize = b.pageSize;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private long itemId;
        private long commentId;
        private String cursor;
        private int pageSize;

        /** Required: the identity of the product item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: the identity of the comment. */
        public Builder commentId(long commentId) {
            this.commentId = commentId;
            return this;
        }

        /** Cursor from the previous {@code next_cursor} (empty for the first page). */
        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        /** Entries per page, 1-100. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public GetCommentRequest build() {
            GetCommentRequest request = new GetCommentRequest(this);
            request.validate();
            return request;
        }
    }
}