package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.search_item}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchItemResult {

    /** Item ids matching the search. */
    private List<Long> itemIdList;

    /** Total number of matching items. */
    private Long totalCount;

    /** Cursor for the next page (pass back as {@code offset}). */
    private String nextOffset;
}