package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ads.get_shop_toggle_info}: the shop's ads toggle
 * states.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopToggleInfoResult {

    /** Timestamp of the data in the response. */
    private Long dataTimestamp;

    /** Auto top-up toggle on/off. */
    private Boolean autoTopUp;

    /** Campaign surge toggle on/off. */
    private Boolean campaignSurge;
}