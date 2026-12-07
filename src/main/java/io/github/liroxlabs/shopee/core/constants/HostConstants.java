package io.github.liroxlabs.shopee.core.constants;

/**
 * Gateway hosts of the Shopee Open Platform (per the official docs).
 * The signature scheme is identical on all gateways; only the host differs.
 *
 * <p><b>Which gateway to pick depends on where YOUR SERVICE is deployed</b>
 * (not where the shops are) - use the closest gateway to reduce latency:
 *
 * <ul>
 *   <li>Production:
 *     <ul>
 *       <li>{@link #CHINA} - services deployed near Chinese Mainland</li>
 *       <li>{@link #AMERICAS} - services deployed near US</li>
 *       <li>{@link #INTERNATIONAL} - services deployed near SG (SDK default)</li>
 *     </ul></li>
 *   <li>Sandbox:
 *     <ul>
 *       <li>{@link #SANDBOX} - all developers</li>
 *       <li>{@link #SANDBOX_CHINA} - Chinese Mainland developers</li>
 *     </ul></li>
 * </ul>
 *
 * <p>Defaults: the SDK hard-codes {@link #INTERNATIONAL} as the client host;
 * a {@code shopee.host} entry in the properties configuration overrides it.
 *
 * @author lizhibao
 */
public final class HostConstants {

    private HostConstants() { }

    // ------------------------------------------------------------------
    // production
    // ------------------------------------------------------------------

    /** Production gateway (SG region) - the SDK's hard-coded default. */
    public static final String INTERNATIONAL = "https://partner.shopeemobile.com";

    /** Production gateway for services deployed near Chinese Mainland. */
    public static final String CHINA = "https://openplatform.shopee.cn";

    /** Production gateway for services deployed near US. */
    public static final String AMERICAS = "https://openplatform.shopee.com.br";

    // ------------------------------------------------------------------
    // sandbox
    // ------------------------------------------------------------------

    /** Sandbox gateway for all developers. */
    public static final String SANDBOX = "https://openplatform.sandbox.test-stable.shopee.sg";

    /** Sandbox gateway for Chinese Mainland developers. */
    public static final String SANDBOX_CHINA = "https://openplatform.sandbox.test-stable.shopee.cn";
}