package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.reply_comment}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReplyCommentResult {

    private List<ResultEntry> resultList;

    /** One per-request-comment result. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ResultEntry {
        private Long commentId;
        private String failError;
        private String failMessage;
    }
}