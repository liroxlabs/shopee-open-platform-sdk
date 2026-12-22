package io.github.liroxlabs.shopee.api.addondeal.model.response;

import io.github.liroxlabs.shopee.api.addondeal.model.common.MainItemEntry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result shared by {@code v2.add_on_deal.add_add_on_deal_main_item},
 * {@code get_add_on_deal_main_item} and {@code update_add_on_deal_main_item}:
 * the add on deal id and its main items.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddOnDealMainItemResult {

    private Long addOnDealId;

    /** The main items of the add on deal. */
    private List<MainItemEntry> mainItemList;

}
