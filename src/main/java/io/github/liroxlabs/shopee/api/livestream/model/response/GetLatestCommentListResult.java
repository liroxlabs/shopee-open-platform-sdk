package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.livestream.get_latest_comment_list}: the latest
 * comments of a session.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetLatestCommentListResult {

    /** The offset for the next page request. */
    private Integer nextOffset;

    /** The comments of the current page. */
    private List<CommentEntry> list;

    /** One comment. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CommentEntry {

        /** The identifier of the comment. */
        private Long commentId;

        /** The content of the comment. */
        private String content;

        /** The posting time of the comment (unix seconds). */
        private Long timestamp;

        /** The user id of the one who posted the comment. */
        private Long userId;

        /** The username of the one who posted the comment. */
        private String username;

        public CommentEntry() {
        }
    }
}