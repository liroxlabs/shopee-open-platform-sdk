package io.github.liroxlabs.shopee.api.push.inbound;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;

/**
 * Signature verification for inbound push requests, per the push mechanism
 * documentation on open.shopee.com.
 *
 * <p>Shopee signs every push with the app's partner key and sends the
 * signature in the HTTP {@code Authorization} header. The signature is the
 * lower-case hex of
 *
 * <pre>
 * HMAC-SHA256(key = partnerKey, data = callbackUrl + "|" + rawRequestBody)
 * </pre>
 *
 * where {@code callbackUrl} is the exact request URL the push was delivered
 * to and {@code rawRequestBody} is the request body exactly as received
 * (do NOT re-serialise the parsed JSON — whitespace changes break the hash).
 *
 * <p>The companion demo code in the docs confirms this:
 * {@code hmac_sha256_hex(partner_key, url + "|" + raw_body)}.
 */
public final class ShopeePushVerifier {

    private static final char[] HEX = "0123456789abcdef".toCharArray();

    private ShopeePushVerifier() {
    }

    /**
     * Compute the expected signature for a push request.
     *
     * @param callbackUrl the request URL the push was delivered to
     * @param rawBody     the raw request body, exactly as received
     * @param partnerKey  the app's partner key
     * @return lower-case hex HMAC-SHA256 digest
     */
    public static String sign(String callbackUrl, String rawBody, String partnerKey) {
        String base = nullToEmpty(callbackUrl) + "|" + nullToEmpty(rawBody);
        return hmacSha256Hex(base, partnerKey);
    }

    /**
     * Verify the {@code Authorization} header of a push request.
     *
     * @param callbackUrl   the request URL the push was delivered to
     * @param rawBody       the raw request body, exactly as received
     * @param partnerKey    the app's partner key
     * @param authorization the value of the HTTP {@code Authorization} header,
     *                      may be null
     * @return true only when the signature matches in constant time
     */
    public static boolean verify(String callbackUrl, String rawBody, String partnerKey, String authorization) {
        if (authorization == null || authorization.trim().isEmpty() || partnerKey == null) {
            return false;
        }
        String expected = sign(callbackUrl, rawBody, partnerKey);
        byte[] expectedBytes = expected.getBytes(StandardCharsets.UTF_8);
        byte[] actualBytes = authorization.trim().getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(expectedBytes, actualBytes);
    }

    private static String hmacSha256Hex(String data, String key) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] raw = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            char[] out = new char[raw.length * 2];
            for (int i = 0; i < raw.length; i++) {
                int v = raw[i] & 0xFF;
                out[i * 2] = HEX[v >>> 4];
                out[i * 2 + 1] = HEX[v & 0x0F];
            }
            return new String(out);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("HmacSHA256 unavailable", e);
        }
    }

    private static String nullToEmpty(String s) {
        return s == null ? "" : s;
    }
}