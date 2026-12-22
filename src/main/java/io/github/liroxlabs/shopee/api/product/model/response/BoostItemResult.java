package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.boost_item}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BoostItemResult {

    private List<FailureEntry> failureList;

    /** Success list is an object carrying the boosted item ids (not a list). */
    private SuccessList successList;

    /** One failed item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailureEntry {
        private Long itemId;
        private String failedReason;
    }

    /** The boosted item ids. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessList {
        private List<Long> itemIdList;
    }
}