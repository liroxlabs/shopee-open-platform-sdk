package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.update_price}
 * ({@code POST /api/v2/product/update_price}).
 *
 * <p>Shopee limits enforced by {@link #validate()}: {@code price_list}
 * length 1-50.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class UpdatePriceRequest {

    private final long itemId;
    private final List<PriceUpdateEntry> priceList;

    private UpdatePriceRequest(final long itemId, final List<PriceUpdateEntry> priceList) {
        this.itemId = itemId;
        this.priceList = priceList;
        validate();
    }

    /** The request as its JSON payload (null fields are omitted by the mapper). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemId <= 0) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (priceList == null || priceList.isEmpty() || priceList.size() > 50) {
            throw new IllegalArgumentException("priceList length must be between 1 and 50");
        }
        for (PriceUpdateEntry entry : priceList) {
            if (entry == null) {
                throw new IllegalArgumentException("priceList must not contain null entries");
            }
            entry.validate();
        }
    }
}