package io.github.liroxlabs.shopee.core.http;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Raw HTTP result: status code and decoded body. 4xx/5xx bodies are returned
 * (not thrown) so the SDK can still parse JSON error envelopes.
 */
@Getter
@ToString(exclude = "body")
@EqualsAndHashCode
public final class HttpResponse {

    private final int status;
    private final String body;

    public HttpResponse(int status, String body) {
        this.status = status;
        this.body = body == null ? "" : body;
    }

    public boolean is2xx() {
        return status >= 200 && status < 300;
    }
}