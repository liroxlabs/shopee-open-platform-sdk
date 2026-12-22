package io.github.liroxlabs.shopee.api.discount.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.discount.update_discount_item}
 * ({@code POST /api/v2/discount/update_discount_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateDiscountItemResult {

    private Long discountId;

    /** The number of items modified successfully. */
    private Integer count;

    /** Error details per failed item/model. */
    private List<DiscountErrorEntry> errorList;
}