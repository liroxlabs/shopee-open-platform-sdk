package io.github.liroxlabs.shopee.api.merchant.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.merchant.get_merchant_info}
 * ({@code GET /api/v2/merchant/get_merchant_info}).
 *
 * <p>Flat envelope: the fields sit at the top level of the JSON body.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMerchantInfoResult {

    /** Name of the merchant. */
    private String merchantName;

    /** When the merchant was authorized to the partner. */
    private Long authTime;

    /** Expiration date of the merchant authorization. */
    private Long expireTime;

    /** Three-digit currency code of the merchant. */
    private String merchantCurrency;

    /** Region of the merchant (KR, HK, CN, ...). */
    private String merchantRegion;

    /** Whether the merchant is upgraded to CBS-C. */
    private Boolean isUpgradedCbsc;

    /** Whether the merchant is a CN seller (doc sample). */
    private Boolean isCnsc;
}