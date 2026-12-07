package io.github.liroxlabs.shopee.api.discount.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.discount.delete_sip_discount}
 * ({@code POST /api/v2/discount/delete_sip_discount}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteSipDiscountResult {

    /** The region of the SIP affiliate shop whose discount was deleted. */
    private String region;
}