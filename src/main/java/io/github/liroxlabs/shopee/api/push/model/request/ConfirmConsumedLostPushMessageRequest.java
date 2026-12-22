package io.github.liroxlabs.shopee.api.push.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.push.confirm_consumed_lost_push_message}
 * ({@code POST /api/v2/push/confirm_consumed_lost_push_message}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ConfirmConsumedLostPushMessageRequest {

    /** The last_message_id returned by {@code v2.push.get_lost_push_message}. */
    private Long lastMessageId;

    private ConfirmConsumedLostPushMessageRequest(Long lastMessageId) {
        this.lastMessageId = lastMessageId;
        validate();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("last_message_id", lastMessageId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (lastMessageId == null || lastMessageId <= 0L) {
            throw new IllegalArgumentException("lastMessageId is required");
        }
    }
}