package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.batch_get_products_suggested_rate}: the
 * suggested commission rate range of a batch of products.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ProductsSuggestedRateResult {

    /** The suggested rate range of each requested item. */
    private List<RateEntry> rates;

    /** One item with its suggested rate range. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class RateEntry {

        /** The item id. */
        private Long itemId;

        /** Minimum suggested commission rate; 1.1 means 1.1%. */
        private Float minRate;

        /** Maximum suggested commission rate; 1.2 means 1.2%. */
        private Float maxRate;
    }
}