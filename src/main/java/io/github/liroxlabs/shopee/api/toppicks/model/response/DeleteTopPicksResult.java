package io.github.liroxlabs.shopee.api.toppicks.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.top_picks.delete_top_picks}: the id of the
 * deleted collection.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteTopPicksResult {

    /** The collection id that was deleted. */
    private Integer topPicksId;

    public DeleteTopPicksResult(Integer topPicksId) {
        this.topPicksId = topPicksId;
    }
}