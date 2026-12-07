package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.shop.get_profile}: shop logo, name and description.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProfileResult {

    /** Image URL of the shop logo. */
    private String shopLogo;

    /** Content of the shop description. */
    private String description;

    /** Content of the shop name. */
    private String shopName;

    /** Invoice issuer: "Shopee" or "Other" (BR CN cross-border shops). */
    private String invoiceIssuer;
}