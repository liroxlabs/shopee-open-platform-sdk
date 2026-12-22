package io.github.liroxlabs.shopee.api.chat.model.response;

import io.github.liroxlabs.shopee.api.chat.model.common.SourceContentEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.sellerchat.send_autoreply_message}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SendAutoreplyMessageResult {

    /** Unique ID of the sent message. */
    private String messageId;

    /** User id of the recipient. */
    private Long toId;

    /** Type of the sent message. */
    private String messageType;

    /** Content of the sent message. */
    private MessageContentEntry content;

    /** Unique ID of the conversation. */
    private Long conversationId;

    /** Send time. */
    private Long createdTimestamp;

    /** Message option (meaningless). */
    private Integer messageOption;

    /** Origin details of the message. */
    private SourceContentEntry sourceContent;
}
