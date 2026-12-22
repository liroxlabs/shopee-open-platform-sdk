package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.update_price}: per-model success / failure.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdatePriceResult {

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

    /** One succeeded model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SuccessEntry {
        private Long modelId;
        private Double originalPrice;
    }
}