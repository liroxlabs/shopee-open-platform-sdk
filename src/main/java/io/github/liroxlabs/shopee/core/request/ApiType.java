package io.github.liroxlabs.shopee.core.request;

/**
 * Shopee Open Platform v2 API type. Determines which common parameters are
 * attached to the request and how the sign base string is built:
 *
 * <ul>
 *   <li>{@link #SHOP} - partner_id + path + timestamp + access_token + shop_id</li>
 *   <li>{@link #MERCHANT} - partner_id + path + timestamp + access_token + merchant_id</li>
 *   <li>{@link #USER} - partner_id + path + timestamp + access_token + user_id</li>
 *   <li>{@link #PRINCIPAL} - partner_id + path + timestamp + access_token + principal_id</li>
 *   <li>{@link #PUBLIC} - partner_id + path + timestamp (no access token required)</li>
 * </ul>
 */
public enum ApiType {
    SHOP,
    MERCHANT,
    USER,
    PRINCIPAL,
    PUBLIC
}