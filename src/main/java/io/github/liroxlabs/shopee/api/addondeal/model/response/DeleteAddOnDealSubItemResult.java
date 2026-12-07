package io.github.liroxlabs.shopee.api.addondeal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.add_on_deal.delete_add_on_deal_sub_item}
 * ({@code POST /api/v2/add_on_deal/delete_add_on_deal_sub_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteAddOnDealSubItemResult {

    private Long addOnDealId;

    /** The sub items with per-item error details. */
    private List<AddOnDealSubItemFailEntry> subItemList;
}