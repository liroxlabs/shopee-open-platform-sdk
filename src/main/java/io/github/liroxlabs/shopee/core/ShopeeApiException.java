package io.github.liroxlabs.shopee.core;

/**
 * Exception thrown by the SDK for:
 * <ul>
 *   <li>network / transport failures (errorCode {@code network_error})</li>
 *   <li>non-JSON responses (errorCode {@code non_json_response.<status>})</li>
 *   <li>HTTP failures with parseable envelopes ({@code http_error.<status>} or the
 *       business error code)</li>
 *   <li>business errors reported via {@code ShopeeApiResponse.requireData()}
 *       (errorCode = the {@code error} field of the response)</li>
 *   <li>invalid requests or configuration ({@code invalid_request},
 *       {@code json_serialize_error}, {@code config_parse_error}, ...)</li>
 * </ul>
 */
public class ShopeeApiException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final String errorCode;
    private final String requestId;
    private final int httpStatus;

    public ShopeeApiException(String errorCode, String message) {
        this(errorCode, message, null, -1, null);
    }

    public ShopeeApiException(String errorCode, String message, String requestId) {
        this(errorCode, message, requestId, -1, null);
    }

    public ShopeeApiException(String errorCode, String message, Throwable cause) {
        this(errorCode, message, null, -1, cause);
    }

    public ShopeeApiException(String errorCode, String message, String requestId, int httpStatus) {
        this(errorCode, message, requestId, httpStatus, null);
    }

    public ShopeeApiException(String errorCode, String message, String requestId, Throwable cause) {
        this(errorCode, message, requestId, -1, cause);
    }

    public ShopeeApiException(String errorCode, String message, String requestId,
                              int httpStatus, Throwable cause) {
        super(buildMessage(errorCode, message, requestId, httpStatus), cause);
        this.errorCode = errorCode;
        this.requestId = requestId;
        this.httpStatus = httpStatus;
    }

    private static String buildMessage(String errorCode, String message,
                                       String requestId, int httpStatus) {
        StringBuilder sb = new StringBuilder("Shopee API error [")
                .append(errorCode == null || errorCode.isEmpty() ? "-" : errorCode)
                .append(']');
        if (message != null && !message.isEmpty()) {
            sb.append(" - ").append(message);
        }
        if (httpStatus > 0) {
            sb.append(" (HTTP ").append(httpStatus).append(')');
        }
        if (requestId != null && !requestId.isEmpty()) {
            sb.append(" (requestId=").append(requestId).append(')');
        }
        return sb.toString();
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getRequestId() {
        return requestId;
    }

    public int getHttpStatus() {
        return httpStatus;
    }
}