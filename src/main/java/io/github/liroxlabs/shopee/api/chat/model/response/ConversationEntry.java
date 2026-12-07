package io.github.liroxlabs.shopee.api.chat.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One conversation of {@code v2.sellerchat.get_conversation_list} and
 * the payload of {@code v2.sellerchat.get_one_conversation}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ConversationEntry {

    /** Unique ID of the conversation. */
    private String conversationId;

    /** User id of the message recipient. */
    private Long toId;

    /** User name of the message recipient. */
    private String toName;

    /** Avatar of the message recipient. */
    private String toAvatar;

    /** Shop id the conversation belongs to. */
    private Long shopId;

    /** Unread count of the conversation. */
    private Integer unreadCount;

    /** Whether the conversation is pinned. */
    private Boolean pinned;

    /** Whether the conversation is muted. */
    private Boolean mute;

    /** Last message id read by the seller. */
    private String lastReadMessageId;

    /** Last message id of the conversation. */
    private String latestMessageId;

    /** Type of the last message. */
    private String latestMessageType;

    /** Content of the last message (null for several message types). */
    private MessageContentEntry latestMessageContent;

    /** User id of the sender of the last message. */
    private Long latestMessageFromId;

    /** Creation time of the last message (nanoseconds). */
    private Long lastMessageTimestamp;

    /** Last message option (for special developers only). */
    private Integer lastMessageOption;

    /** For special developers only. */
    private String maxGeneralOptionHideTime;
}