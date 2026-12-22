package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.livestream.create_session}: the identifier of the
 * newly created session.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateSessionResult {

    /** The identifier of the newly created livestream session. */
    private Long sessionId;

    public CreateSessionResult(Long sessionId) {
        this.sessionId = sessionId;
    }
}