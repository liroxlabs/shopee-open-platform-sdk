package io.github.liroxlabs.shopee.core.sign;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import io.github.liroxlabs.shopee.core.request.ApiType;

/**
 * Computes the Shopee Open Platform v2 request signature.
 *
 * <p>Sign base string (elements concatenated directly, in this order):
 * <ul>
 *   <li>SHOP:     partner_id + api_path + timestamp + access_token + shop_id</li>
 *   <li>MERCHANT: partner_id + api_path + timestamp + access_token + merchant_id</li>
 *   <li>USER:     partner_id + api_path + timestamp + access_token + user_id</li>
 *   <li>PRINCIPAL: partner_id + api_path + timestamp + access_token + principal_id</li>
 *   <li>PUBLIC:   partner_id + api_path + timestamp</li>
 * </ul>
 *
 * <p>The signature is the HMAC-SHA256 of the base string with the partner key
 * as the MAC key, rendered as a 64-character <b>lowercase</b> hex string.
 */
public final class ShopeeSigner {

    private static final Charset UTF8 = Charset.forName("UTF-8");
    private static final char[] HEX = "0123456789abcdef".toCharArray();

    private final String partnerKey;

    public ShopeeSigner(String partnerKey) {
        if (partnerKey == null || partnerKey.isEmpty()) {
            throw new IllegalArgumentException("partnerKey is required");
        }
        this.partnerKey = partnerKey;
    }

    /**
     * Computes the signature for one API call.
     *
     * @param apiType     SHOP / MERCHANT / USER / PRINCIPAL / PUBLIC
     * @param path        API path without host, e.g. {@code /api/v2/order/get_order_list}
     * @param partnerId   partner id
     * @param timestamp   unix seconds (valid for 5 minutes at the gateway)
     * @param accessToken access token (SHOP / MERCHANT / USER / PRINCIPAL), null for PUBLIC
     * @param scopeId     shopId (SHOP) / merchantId (MERCHANT) / userId (USER) /
     *                    principalId (PRINCIPAL), null for PUBLIC
     * @return 64-character lowercase hex signature
     */
    public String sign(ApiType apiType, String path, long partnerId, long timestamp,
                       String accessToken, Long scopeId) {
        StringBuilder base = new StringBuilder(160);
        base.append(partnerId).append(path).append(timestamp);
        if (apiType == ApiType.SHOP || apiType == ApiType.MERCHANT
                || apiType == ApiType.USER || apiType == ApiType.PRINCIPAL) {
            base.append(accessToken == null ? "" : accessToken);
            if (scopeId != null) {
                base.append(scopeId);
            }
        }
        return hmacSha256HexLower(base.toString());
    }

    private String hmacSha256HexLower(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(partnerKey.getBytes(UTF8), "HmacSHA256"));
            byte[] bytes = mac.doFinal(data.getBytes(UTF8));
            StringBuilder hex = new StringBuilder(bytes.length * 2);
            for (byte b : bytes) {
                hex.append(HEX[(b >> 4) & 0x0F]).append(HEX[b & 0x0F]);
            }
            return hex.toString();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("HmacSHA256 unavailable: " + e.getMessage(), e);
        }
    }
}