package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.livestream.get_item_count}: the item count of
 * the shopping bag of a session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemCountResult {

    /** The current number of items in the shopping bag. */
    private Long itemCount;

    /** The maximum number of items allowed in the shopping bag. */
    private Long maxItemCount;

    public GetItemCountResult() {
    }

    public GetItemCountResult(Long itemCount, Long maxItemCount) {
        this.itemCount = itemCount;
        this.maxItemCount = maxItemCount;
    }
}