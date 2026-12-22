package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_comment}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCommentResult {

    /** Whether more comment pages follow. */
    private Boolean more;

    /** Cursor for the next page (pass back as {@code cursor}). */
    private String nextCursor;

    private List<ItemCommentEntry> itemCommentList;

    /** One comment entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemCommentEntry {

        private String orderSn;

        /** The identity of the comment. */
        private String commentId;

        /** The content of the comment. */
        private String comment;

        private String buyerUsername;

        private Long itemId;

        private Long modelId;

        /** Buyer's rating for the item. */
        private Integer ratingStar;

        /** Editable status: EXPIRED / EDITABLE / HAVE_EDIT_ONCE. */
        private String editable;

        private Boolean hidden;

        /** Unix seconds. */
        private Long createTime;

        /**
         * The seller's reply. Note: the doc parameter tree names this field
         * {@code comment_reply}, but the official response sample uses
         * {@code cmt_reply} - the sample wins (samples-win rule).
         */
        private CommentReply cmtReply;

        /** Model ids of the buyer's purchase corresponding to the comment. */
        private List<Long> modelIdList;

        private Media media;

        /** The reply of the comment. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class CommentReply {
            private String reply;
            private Boolean hidden;
            /** Unix seconds. */
            private Long createTime;
        }

        /** Media attached to the comment. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class Media {
            private List<String> imageUrlList;
            private List<String> videoUrlList;
        }
    }
}