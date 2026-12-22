package io.github.liroxlabs.shopee.api.toppicks.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One top picks collection. Shared by the responses of
 * {@code v2.top_picks.add_top_picks}, {@code get_top_picks_list} and
 * {@code update_top_picks}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TopPicksCollectionEntry {

    /** Whether the collection is activated. */
    private Boolean isActivated;

    /** The items of the collection. */
    private List<ItemEntry> itemList;

    /** The collection id. */
    private Integer topPicksId;

    /** The title of the collection. */
    private String name;

    /** One item of a top picks collection. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemEntry {

        /** The item name. */
        private String itemName;

        /** The item id. */
        private Long itemId;

        /** The price before tax (returned as a string, e.g. "2000.00"). */
        private Double currentPrice;

        /** The price after tax (returned as a string, e.g. "3000.00"). */
        private Double inflatedPriceOfCurrentPrice;

        /** The sales of the item. */
        private Integer sales;

        public ItemEntry() {
        }
    }
}