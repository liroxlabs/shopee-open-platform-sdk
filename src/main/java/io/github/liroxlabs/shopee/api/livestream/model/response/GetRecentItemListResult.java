package io.github.liroxlabs.shopee.api.livestream.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.livestream.get_recent_item_list}: the items the
 * user recently interacted with (paged).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetRecentItemListResult {

    /** Whether more items exist beyond this page. */
    private Boolean more;

    /** The offset for the next page when {@link #more} is true. */
    private Long nextOffset;

    /** The items of the current page. */
    private List<LivestreamListItemEntry> list;

    public GetRecentItemListResult() {
    }
}