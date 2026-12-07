package io.github.liroxlabs.shopee.api.discount.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.discount.add_discount_item}
 * ({@code POST /api/v2/discount/add_discount_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddDiscountItemResult {

    private Long discountId;

    /** The number of items added successfully. */
    private Integer count;

    /** Error details per failed item/model. */
    private List<DiscountErrorEntry> errorList;

    /** Warning carried by the response envelope (doc sample). */
    private String warning;
}