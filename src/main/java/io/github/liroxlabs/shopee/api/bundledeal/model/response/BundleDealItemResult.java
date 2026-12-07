package io.github.liroxlabs.shopee.api.bundledeal.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result shared by {@code v2.bundle_deal.add_bundle_deal_item},
 * {@code update_bundle_deal_item} and {@code delete_bundle_deal_item}:
 * the failed items and the ids of the items processed successfully.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BundleDealItemResult {

    /** Error details per failed item. */
    private List<FailedItemEntry> failedList;

    /** The ids of the items processed successfully. */
    private List<Long> successList;

    /**
     * One failed item of the
     * {@code add_bundle_deal_item} / {@code update_bundle_deal_item} /
     * {@code delete_bundle_deal_item} responses.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailedItemEntry {

        private Long itemId;

        /** Error type if one element hit an error. */
        private String failError;

        /** Error details if one element hit an error. */
        private String failMessage;
    }
}