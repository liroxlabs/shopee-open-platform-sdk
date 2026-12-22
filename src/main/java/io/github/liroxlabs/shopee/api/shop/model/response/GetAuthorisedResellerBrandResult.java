package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.shop.get_authorised_reseller_brand}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAuthorisedResellerBrandResult {

    /** Whether the shop is an authorised reseller. */
    private Boolean isAuthorisedReseller;

    /** Number of authorised brands linked with the shop. */
    private Long totalCount;

    /** Whether more pages exist. */
    private Boolean more;

    /** Authorised brands of the current page. */
    private List<AuthorisedBrandEntry> authorisedBrandList;

    /** One authorised brand. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AuthorisedBrandEntry {

        private Long brandId;

        private String brandName;
    }
}