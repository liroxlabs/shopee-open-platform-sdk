package io.github.liroxlabs.shopee.api.chat.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.sellerchat.get_unread_conversation_count}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetUnreadConversationCountResult {

    /** Total unread count of the shop. */
    private Integer totalUnreadCount;
}