package io.github.liroxlabs.shopee.api.product.model.request;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

class ReplyCommentRequestTest {

    private ReplyCommentEntry entry(long commentId, String comment) {
        return ReplyCommentEntry.builder().commentId(commentId).comment(comment).build();
    }

    @Test
    void buildsValidRequest() {
        ReplyCommentRequest req = ReplyCommentRequest.builder()
                .commentList(Arrays.asList(entry(1540927L, "Thank you!"),
                        entry(1540928L, "Welcome again")))
                .build();
        req.toPayload();
    }

    @Test
    void rejectsOver100() {
        java.util.List<ReplyCommentEntry> list = new java.util.ArrayList<ReplyCommentEntry>();
        for (int i = 0; i < 101; i++) {
            list.add(entry(1000L + i, "ok"));
        }
        assertThrows(IllegalArgumentException.class,
                () -> ReplyCommentRequest.builder().commentList(list).build());
    }

    @Test
    void rejectsEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> ReplyCommentRequest.builder()
                .commentList(Collections.<ReplyCommentEntry>emptyList()).build());
    }

    @Test
    void rejectsBlankComment() {
        assertThrows(IllegalArgumentException.class,
                () -> ReplyCommentEntry.builder().commentId(1L).comment(" ").build().validate());
    }
}