package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.reply_comment}
 * ({@code POST /api/v2/product/reply_comment}).
 *
 * <p>Shopee limits enforced by {@link #validate()}: {@code comment_list}
 * length 1-100.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class ReplyCommentRequest {

    private final List<ReplyCommentEntry> commentList;

    private ReplyCommentRequest(final List<ReplyCommentEntry> commentList) {
        this.commentList = commentList;
        validate();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (commentList == null || commentList.isEmpty() || commentList.size() > 100) {
            throw new IllegalArgumentException("commentList length must be between 1 and 100");
        }
        for (ReplyCommentEntry entry : commentList) {
            if (entry == null) {
                throw new IllegalArgumentException("commentList must not contain null entries");
            }
            entry.validate();
        }
    }
}