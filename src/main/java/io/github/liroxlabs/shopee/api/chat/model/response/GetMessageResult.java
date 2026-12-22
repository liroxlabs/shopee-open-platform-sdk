package io.github.liroxlabs.shopee.api.chat.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.sellerchat.get_message}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMessageResult {

    /** The messages of the page (reverse chronological). */
    private List<MessageEntry> messages;

    /** Pagination of the message list. */
    private PageResultEntry pageResult;

    /** Pagination info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PageResultEntry {

        /** Oldest message id (offset for the next page). */
        private String nextOffset;

        /** Number of messages on the page. */
        private Integer pageSize;
    }
}