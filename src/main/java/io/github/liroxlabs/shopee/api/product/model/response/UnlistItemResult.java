package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.unlist_item}: per-item success / failure.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UnlistItemResult {

    private List<FailureEntry> failureList;

    private List<SuccessEntry> successList;

    /** One failed item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailureEntry {
        private Long itemId;
        private String failedReason;
    }

    /** One succeeded item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessEntry {
        private Long itemId;
        private Boolean unlist;
    }
}