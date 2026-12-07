package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.get_ads_fácil_shop_rate} (path
 * {@code /api/v2/ads/get_ads_facil_shop_rate}): the shop's Ads Fácil
 * participation rate. This endpoint returns a flat body without the
 * standard envelope fields (handled via {@code dataField("*")}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAdsFacilShopRateResult {

    /** The rate of the shop that chose to participate in the program. */
    private Double rate;

    /** The update time in timestamp format. */
    private Long updateAt;
}