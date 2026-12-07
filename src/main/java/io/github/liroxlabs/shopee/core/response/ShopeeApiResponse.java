package io.github.liroxlabs.shopee.core.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.github.liroxlabs.shopee.core.ShopeeApiException;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Envelope of a Shopee Open Platform v2 business response:
 * {@code {error, message, request_id, warning, response: {...}}}.
 *
 * <p>{@code data} holds the deserialized {@code response} object.
 * Auth endpoints answer with flat token fields instead - use
 * {@code ShopeeClient.auth()} for those.
 *
 * @param <T> the type of the deserialized payload
 */
@Getter
@Setter
@ToString(exclude = "rawBody")
@EqualsAndHashCode(exclude = "rawBody")
public class ShopeeApiResponse<T> {

    /** Empty means "no error" - that is how Shopee signals success. */
    private String error;
    private String message;
    private String requestId;
    private String warning;
    private T data;
    /** Raw response text (debug/diagnostics only; excluded from toString/equals). */
    private String rawBody;

    /** True when the call did not report an error. */
    @JsonIgnore
    public boolean isSuccess() {
        return error == null || error.isEmpty();
    }

    /**
     * Returns the deserialized payload, or throws {@link ShopeeApiException}
     * carrying the error code, message and request id when the call failed.
     */
    public T requireData() {
        if (!isSuccess()) {
            throw new ShopeeApiException(error, message, requestId);
        }
        return data;
    }
}