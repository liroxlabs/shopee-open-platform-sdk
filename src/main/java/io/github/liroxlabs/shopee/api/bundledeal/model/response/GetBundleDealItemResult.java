package io.github.liroxlabs.shopee.api.bundledeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.bundle_deal.get_bundle_deal_item}
 * ({@code GET /api/v2/bundle_deal/get_bundle_deal_item}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBundleDealItemResult {

    /** The items of the bundle deal. */
    private List<BundleDealItemStatusEntry> itemList;

    /** The total number of items in this bundle deal. */
    private Integer totalCount;

    /** One item with its status. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BundleDealItemStatusEntry {

        private Long itemId;

        /** 1 = enable, 0 = disable. */
        private Integer status;
    }
}