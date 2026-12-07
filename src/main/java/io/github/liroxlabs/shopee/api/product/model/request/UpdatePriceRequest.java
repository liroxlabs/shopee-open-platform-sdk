package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.update_price}
 * ({@code POST /api/v2/product/update_price}).
 *
 * <p>Shopee limits enforced by {@link #validate()}: {@code price_list}
 * length 1-50.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class UpdatePriceRequest {

    private final long itemId;
    private final List<PriceUpdateEntry> priceList;

    private UpdatePriceRequest(Builder b) {
        this.itemId = b.itemId;
        this.priceList = b.priceList;
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private long itemId;
        private List<PriceUpdateEntry> priceList;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: 1-50 models with their new prices. */
        public Builder priceList(List<PriceUpdateEntry> priceList) {
            this.priceList = priceList;
            return this;
        }

        public UpdatePriceRequest build() {
            UpdatePriceRequest request = new UpdatePriceRequest(this);
            request.validate();
            return request;
        }
    }
}