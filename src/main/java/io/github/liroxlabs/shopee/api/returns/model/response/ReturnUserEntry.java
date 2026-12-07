package io.github.liroxlabs.shopee.api.returns.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Buyer information shared by {@code v2.returns.get_return_list} and
 * {@code v2.returns.get_return_detail}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ReturnUserEntry {

    /** Buyer's nickname (masked as "****" for non-integrated returns in TW). */
    private String username;

    /** Buyer's email (empty for non-integrated returns in TW). */
    private String email;

    /** Buyer's portrait. */
    private String portrait;
}