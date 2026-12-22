package io.github.liroxlabs.shopee.core.shop;

import io.github.liroxlabs.shopee.core.constants.HostConstants;

/**
 * Shopee Open Platform gateway sites. The signature scheme is identical on
 * all sites; only the host differs. See {@link HostConstants} for which
 * gateway fits where <b>your service</b> is deployed.
 */
public enum ShopeeSiteEnum {

    INTERNATIONAL(HostConstants.INTERNATIONAL),
    CHINA(HostConstants.CHINA),
    AMERICAS(HostConstants.AMERICAS),
    SANDBOX(HostConstants.SANDBOX),
    SANDBOX_CHINA(HostConstants.SANDBOX_CHINA);

    private final String host;

    ShopeeSiteEnum(String host) {
        this.host = host;
    }

    public String host() {
        return host;
    }

    /**
     * Resolves a configuration value to a gateway host: a site name
     * (international / china / americas / sandbox / sandbox-china,
     * case-insensitive) or a full {@code http(s)://...} URL.
     *
     * @return the host, or null when the input is null/empty
     */
    public static String resolveHost(String siteOrHost) {
        if (siteOrHost == null || siteOrHost.trim().isEmpty()) {
            return null;
        }
        String s = siteOrHost.trim();
        if (s.startsWith("http://") || s.startsWith("https://")) {
            return s;
        }
        // match the site name case-insensitively, ignoring -/_ (e.g. "sandbox-china"
        // matches SANDBOX_CHINA)
        String normalized = s.toLowerCase().replace("-", "").replace("_", "");
        for (ShopeeSiteEnum site : values()) {
            if (site.name().toLowerCase().replace("_", "").equals(normalized)) {
                return site.host;
            }
        }
        throw new IllegalArgumentException("Unknown site '" + siteOrHost
                + "'; expected international / china / americas / sandbox / "
                + "sandbox-china or a full http(s) URL");
    }
}