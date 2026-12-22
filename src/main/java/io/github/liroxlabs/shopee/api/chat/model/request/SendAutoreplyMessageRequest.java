package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.send_autoreply_message}
 * ({@code POST /api/v2/sellerchat/send_autoreply_message}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SendAutoreplyMessageRequest {

    /** User id of the message recipient. */
    private Long toId;

    /** The autoreply message content (text). */
    private AutoreplyContent content;

    /** 0 = seller-buyer chat (default), 11 = seller-affiliate chat. */
    @Builder.Default
    private Integer businessType = 0;

    /** Required when {@code businessType} is not 0. */
    private Long conversationId;

    private SendAutoreplyMessageRequest(
            Long toId,
            AutoreplyContent content,
            Integer businessType,
            Long conversationId) {
        this.toId = toId;
        this.content = content;
        this.businessType = businessType;
        this.conversationId = conversationId;
        validate();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (toId == null) {
            throw new IllegalArgumentException("toId is required");
        }
        if (content == null || content.getText() == null || content.getText().isEmpty()) {
            throw new IllegalArgumentException("content.text is required");
        }
        if (businessType != null && businessType != 0 && conversationId == null) {
            throw new IllegalArgumentException(
                    "conversationId is required when businessType is not 0");
        }
    }

    /** The text content of an autoreply. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AutoreplyContent {

        private String text;
    }
}