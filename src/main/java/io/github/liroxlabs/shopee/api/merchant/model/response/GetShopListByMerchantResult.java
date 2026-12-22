package io.github.liroxlabs.shopee.api.merchant.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.merchant.get_shop_list_by_merchant}
 * ({@code GET /api/v2/merchant/get_shop_list_by_merchant}).
 *
 * <p>Flat envelope: {@code shop_list} sits at the top level of the body.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopListByMerchantResult {

    /** Shops authorized to the partner and bound to the merchant. */
    private List<ShopEntry> shopList;

    /** Whether the list is more than one page. */
    private Boolean more;

    /** Whether the merchant is a CN seller (doc sample). */
    private Boolean isCnsc;

    /** One shop bound to the merchant. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopEntry {

        private Long shopId;

        /** SIP affiliate shops (primary shop only). */
        private List<AffiShopEntry> sipAffiShops;
    }

    /** One SIP affiliate shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AffiShopEntry {

        /** Affiliate shop's id. */
        private Long affiShopId;
    }
}