package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code comment_list} of {@code v2.product.reply_comment}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReplyCommentEntry {

    /** Required: the identity of the comment. */
    private Long commentId;

    /** Required: the content of the reply. */
    private String comment;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (commentId == null || commentId <= 0) {
            throw new IllegalArgumentException("commentId is required");
        }
        if (comment == null || comment.trim().isEmpty()) {
            throw new IllegalArgumentException("comment is required");
        }
    }
}