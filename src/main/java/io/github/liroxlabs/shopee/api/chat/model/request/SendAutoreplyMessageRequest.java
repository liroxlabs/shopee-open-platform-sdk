package io.github.liroxlabs.shopee.api.chat.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.sellerchat.send_autoreply_message}
 * ({@code POST /api/v2/sellerchat/send_autoreply_message}).
 */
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
    private Integer businessType = 0;

    /** Required when {@code businessType} is not 0. */
    private Long conversationId;

    private SendAutoreplyMessageRequest(Builder b) {
        this.toId = b.toId;
        this.content = b.content;
        this.businessType = b.businessType;
        this.conversationId = b.conversationId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long toId;
        private AutoreplyContent content;
        private Integer businessType = 0;
        private Long conversationId;

        public Builder toId(Long toId) {
            this.toId = toId;
            return this;
        }

        public Builder content(AutoreplyContent content) {
            this.content = content;
            return this;
        }

        public Builder businessType(Integer businessType) {
            this.businessType = businessType;
            return this;
        }

        public Builder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        public SendAutoreplyMessageRequest build() {
            SendAutoreplyMessageRequest request = new SendAutoreplyMessageRequest(this);
            request.validate();
            return request;
        }
    }
}