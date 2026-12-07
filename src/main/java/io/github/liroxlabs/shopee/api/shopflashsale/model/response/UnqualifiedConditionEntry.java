package io.github.liroxlabs.shopee.api.shopflashsale.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One reason why an item or model failed a criteria check (used by
 * {@code add/update/delete_shop_flash_sale_items} responses and by
 * {@code get_shop_flash_sale_items}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnqualifiedConditionEntry {

    /** Error code for the unqualified item. */
    private Integer unqualifiedCode;

    /** Error message for the unqualified item. */
    private String unqualifiedMsg;
}