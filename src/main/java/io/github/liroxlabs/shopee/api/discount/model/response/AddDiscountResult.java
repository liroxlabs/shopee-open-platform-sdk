package io.github.liroxlabs.shopee.api.discount.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.discount.add_discount}
 * ({@code POST /api/v2/discount/add_discount}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddDiscountResult {

    /** Shopee's unique identifier for the discount activity. */
    private Long discountId;
}