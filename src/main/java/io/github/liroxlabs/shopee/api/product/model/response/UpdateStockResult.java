package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.update_stock}: per-model success / failure.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateStockResult {

    private List<FailureEntry> failureList;

    private List<SuccessEntry> successList;

    /** One failed model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailureEntry {
        private Long modelId;
        private String failedReason;
    }

    /** One succeeded model (location_id + stock returned in pairs). */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessEntry {
        private Long modelId;
        private String locationId;
        private Long stock;
    }
}