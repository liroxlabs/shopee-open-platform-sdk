package io.github.liroxlabs.shopee.api.discount.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result shared by {@code v2.discount.delete_discount},
 * {@code update_discount} and {@code end_discount}: the discount id and
 * the time when it was modified.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DiscountModifyResult {

    private Long discountId;

    /** The time when the discount was deleted / updated / ended. */
    private Long modifyTime;
}