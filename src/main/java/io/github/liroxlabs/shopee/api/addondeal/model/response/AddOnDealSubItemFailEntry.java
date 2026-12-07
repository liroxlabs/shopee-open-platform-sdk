package io.github.liroxlabs.shopee.api.addondeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * One sub item of the
 * {@code add_add_on_deal_sub_item} / {@code delete_add_on_deal_sub_item}
 * responses.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddOnDealSubItemFailEntry {

    private Long itemId;

    private Long modelId;

    /** 1 = enable, 2 = disable (add response only). */
    private Integer status;

    /** Error details when the sub item could not be processed. */
    private String failMessage;

    /** Error type when the sub item could not be processed. */
    private String failError;
}