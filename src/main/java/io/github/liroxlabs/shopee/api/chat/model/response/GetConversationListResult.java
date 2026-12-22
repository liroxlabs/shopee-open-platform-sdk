package io.github.liroxlabs.shopee.api.chat.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.sellerchat.get_conversation_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetConversationListResult {

    /** Pagination of the conversation list. */
    private PageResultEntry pageResult;

    /** The conversations of the page (reverse chronological). */
    private List<ConversationEntry> conversations;

    /** Pagination info. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PageResultEntry {

        /** Number of conversations on the page. */
        private Integer pageSize;

        /** Cursor for the next page. */
        private NextCursorEntry nextCursor;

        /** Whether more pages exist. */
        private Boolean more;
    }

    /** Cursor for the next page. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NextCursorEntry {

        /** Timestamp to pass as next_timestamp_nano (nanoseconds). */
        private String nextMessageTimeNano;

        /** Conversation id combined with the timestamp. */
        private String conversationId;
    }
}