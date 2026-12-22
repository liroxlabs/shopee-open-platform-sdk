package io.github.liroxlabs.shopee.api.discount.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.discount.get_sip_discounts}
 * ({@code GET /api/v2/discount/get_sip_discounts}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSipDiscountsResult {

    /** The discounts in each region, filtered by the region parameter. */
    private List<SipDiscountEntry> discountList;
}