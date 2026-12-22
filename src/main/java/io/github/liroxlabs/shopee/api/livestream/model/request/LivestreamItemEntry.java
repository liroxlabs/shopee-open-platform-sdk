package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared item entry of the livestream item list requests
 * ({@code v2.livestream.add_item_list}, {@code v2.livestream.update_item_list}
 * and {@code v2.livestream.delete_item_list}).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class LivestreamItemEntry {

    /** Shopee's unique identifier for an item. */
    private Long itemId;

    /** The shop id of this item. */
    private Long shopId;

    public LivestreamItemEntry(Long itemId, Long shopId) {
        this.itemId = itemId;
        this.shopId = shopId;
    }
}