package io.github.liroxlabs.shopee.api.toppicks.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.top_picks.add_top_picks}: the top picks list of
 * the shop after the creation.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddTopPicksResult {

    /** The top picks list of the shop. */
    private List<TopPicksCollectionEntry> collectionList;

    public AddTopPicksResult() {
    }
}