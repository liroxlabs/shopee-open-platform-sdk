package io.github.liroxlabs.shopee.api.brandportal.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of a {@code shop_list} request parameter of the BrandPortal
 * (v2.principal.*) endpoints: the shop to query and the optional currency
 * for its amount-based metrics.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopEntry {

    /** The shop identifier of the target shop. Required. */
    private Long shopId;

    /**
     * The currency for amount-based metrics (LOCAL or USD); defaults to USD
     * when omitted.
     */
    private String currency;

    public ShopEntry(Long shopId, String currency) {
        this.shopId = shopId;
        this.currency = currency;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopId == null) {
            throw new IllegalArgumentException("shopId is required");
        }
        BrandPortalValidate.currency(currency);
    }
}