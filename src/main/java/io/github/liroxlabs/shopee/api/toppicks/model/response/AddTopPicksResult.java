package io.github.liroxlabs.shopee.api.toppicks.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.top_picks.add_top_picks}: the top picks list of
 * the shop after the creation.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddTopPicksResult {

    /** The top picks list of the shop. */
    private List<TopPicksCollectionEntry> collectionList;

}