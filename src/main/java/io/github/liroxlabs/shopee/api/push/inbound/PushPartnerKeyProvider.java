package io.github.liroxlabs.shopee.api.push.inbound;

/**
 * Source of the current push partner key, independent of where the key is
 * stored (Nacos encrypted config, database, environment, ...).
 *
 * <p>{@link PushReceiver} calls this method only when signature verification
 * fails (self-heal: after a Console rotation the platform may already sign
 * with the new key while this instance still holds the old one) and on
 * explicit {@link PushReceiver#reloadPushPartnerKey()} - never on the success
 * path. The implementation should be cheap (it runs inside the 3-second
 * response window of a failing push) and thread-safe; returning null/empty
 * means "no change".
 */
@FunctionalInterface
public interface PushPartnerKeyProvider {

    /** @return the current push partner key, or null/empty for "no change" */
    String currentPushPartnerKey();
}
