package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.livestream.post_comment}: the identifier of the
 * posted comment (the official sample returns an empty object; the field
 * is populated by the gateway when present).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PostCommentResult {

    /** The identifier of the posted comment. */
    private Long commentId;

    public PostCommentResult() {
    }

    public PostCommentResult(Long commentId) {
        this.commentId = commentId;
    }
}