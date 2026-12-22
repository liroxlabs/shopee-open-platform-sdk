package io.github.liroxlabs.shopee.api.chat.model.response;

import io.github.liroxlabs.shopee.api.chat.model.common.SourceContentEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.sellerchat.send_message}: the message that was
 * sent out.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SendMessageResult {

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

    /** Region of the shop. */
    private String region;

    /** Origin details of the message. */
    private SourceContentEntry sourceContent;
}
