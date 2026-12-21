package io.github.liroxlabs.shopee.core;

/**
 * Source of the current API partner key, independent of where the key is
 * stored (Nacos encrypted config, database, environment, ...).
 *
 * <p>Rotation flow: reset the key in the Shopee Console (the new key takes
 * effect immediately; the old key can stay valid for up to 72h - platform
 * announcement 1180), publish the new key to this source, and the SDK picks
 * it up:
 * <ul>
 *   <li>automatically on the partner-key error path ({@code
 *       error_partner_key_expired} / {@code error_sign}, see
 *       {@code ApiConstants.isPartnerKeyError}) - at most one failed call per
 *       instance, the retried call then succeeds;</li>
 *   <li>proactively via {@link ShopeeClient#reloadApiPartnerKey()} (e.g. a
 *       polling task);</li>
 *   <li>or pushed in with {@link ShopeeClient#updateApiPartnerKey(String)}
 *       (e.g. a Nacos config listener) - that path needs no provider.</li>
 * </ul>
 *
 * <p>The SDK calls this method <b>only</b> on those paths - never per request
 * - so the implementation should be cheap (a local cache is fine) and must be
 * thread-safe. Returning {@code null} or an empty string means "no change":
 * the current key stays in use.
 */
@FunctionalInterface
public interface ApiPartnerKeyProvider {

    /** @return the current API partner key, or null/empty for "no change" */
    String currentApiPartnerKey();
}
