package io.github.liroxlabs.shopee.api.toppicks.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.top_picks.get_top_picks_list}: the top picks
 * list of the shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetTopPicksListResult {

    /** The top picks list of the shop. */
    private List<TopPicksCollectionEntry> collectionList;

    public GetTopPicksListResult() {
    }
}