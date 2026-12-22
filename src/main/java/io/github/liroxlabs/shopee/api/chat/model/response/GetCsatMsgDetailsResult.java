package io.github.liroxlabs.shopee.api.chat.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.sellerchat.get_csat_msg_details}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCsatMsgDetailsResult {

    /** Conversations with the requested CSAT result. */
    private List<CsatConversationEntry> data;

    /** Number of conversations containing the CSAT result. */
    private Long conversationTotalCount;

    /** Whether more data is available. */
    private Boolean hasMore;

    /** One conversation with a CSAT card. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class CsatConversationEntry {

        private Long conversationId;

        private Long sellerCsatCardMessageId;

        private List<Long> messageIdList;
    }
}
