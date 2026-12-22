package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * The price block of a livestream item (shared by the item list, item set,
 * liked/recent item, show item and session item metric responses).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class LivestreamPriceInfoEntry {

    /** The three-digit currency code of the item. */
    private String currency;

    /** The current price in the listing currency (promotion price if any). */
    private Double currentPrice;

    /** The original price in the listing currency. */
    private Double originalPrice;

    public LivestreamPriceInfoEntry(String currency, Double currentPrice, Double originalPrice) {
        this.currency = currency;
        this.currentPrice = currentPrice;
        this.originalPrice = originalPrice;
    }
}