package io.github.liroxlabs.shopee.api.addondeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.add_on_deal.delete_add_on_deal_main_item}
 * ({@code POST /api/v2/add_on_deal/delete_add_on_deal_main_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteAddOnDealMainItemResult {

    private Long addOnDealId;

    /** The main items that were deleted. */
    private List<DeletedMainItemEntry> mainItemList;

    /** One deleted main item (doc sample shape). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DeletedMainItemEntry {

        private Long itemId;
    }
}