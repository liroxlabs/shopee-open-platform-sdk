package io.github.liroxlabs.shopee.api.discount.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One failed item/model of the
 * {@code add_discount_item} / {@code update_discount_item} /
 * {@code delete_discount_item} responses.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DiscountErrorEntry {

    private Long itemId;

    private Long modelId;

    /** Error details if one element hit an error. */
    private String failMessage;

    /** Error type if one element hit an error. */
    private String failError;
}