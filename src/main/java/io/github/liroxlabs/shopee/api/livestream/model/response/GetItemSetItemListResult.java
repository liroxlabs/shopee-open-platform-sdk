package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.livestream.get_item_set_item_list}: the items of
 * one item set (paged).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemSetItemListResult {

    /** Whether more items exist beyond this page. */
    private Boolean more;

    /** The offset for the next page when {@link #more} is true. */
    private Long nextOffset;

    /** The items of the current page. */
    private List<LivestreamListItemEntry> list;

}