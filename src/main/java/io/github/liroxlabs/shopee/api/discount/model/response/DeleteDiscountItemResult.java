package io.github.liroxlabs.shopee.api.discount.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.discount.delete_discount_item}
 * ({@code POST /api/v2/discount/delete_discount_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteDiscountItemResult {

    private Long discountId;

    /** Error details per failed item/model. */
    private List<DiscountErrorEntry> errorList;
}