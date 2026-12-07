package io.github.liroxlabs.shopee.core.http;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Raw HTTP result for binary downloads: status code, raw body bytes and the
 * response {@code Content-Type}. 4xx/5xx bodies are returned (not thrown) so
 * the SDK can still inspect error messages.
 *
 * <p>Unlike {@link HttpResponse} the body is <b>not</b> decoded to text -
 * invoice documents (PDF/JPEG/PNG/XML) survive byte-for-byte.
 */
@Getter
@ToString(exclude = "body")
@EqualsAndHashCode(exclude = "body")
public final class BinaryHttpResponse {

    private final int status;
    private final byte[] body;
    private final String contentType;

    public BinaryHttpResponse(int status, byte[] body, String contentType) {
        this.status = status;
        this.body = body == null ? new byte[0] : body;
        this.contentType = contentType;
    }

    /** The raw document bytes (empty when the response had no body). */
    public byte[] getBodyBytes() {
        return body;
    }

    public boolean is2xx() {
        return status >= 200 && status < 300;
    }
}