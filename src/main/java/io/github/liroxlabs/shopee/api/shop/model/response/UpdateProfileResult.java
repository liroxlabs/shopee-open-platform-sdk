package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.shop.update_profile}.
 *
 * <p>The doc parameter tree lists the updated fields, but the official
 * response sample carries an empty {@code response} object - the fields
 * are therefore optional.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateProfileResult {

    /** Image URL of the shop logo after the update. */
    private String shopLogo;

    /** Content of the shop description after the update. */
    private String description;

    /** Content of the shop name after the update. */
    private String shopName;
}