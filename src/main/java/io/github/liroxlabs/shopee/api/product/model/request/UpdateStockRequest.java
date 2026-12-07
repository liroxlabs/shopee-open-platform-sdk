package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.update_stock}
 * ({@code POST /api/v2/product/update_stock}).
 *
 * <p>Shopee limits enforced by {@link #validate()}: {@code stock_list}
 * length 1-50.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateStockRequest {

    private final long itemId;
    private final List<StockUpdateEntry> stockList;

    private UpdateStockRequest(Builder b) {
        this.itemId = b.itemId;
        this.stockList = b.stockList;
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
        if (stockList == null || stockList.isEmpty() || stockList.size() > 50) {
            throw new IllegalArgumentException("stockList length must be between 1 and 50");
        }
        for (StockUpdateEntry entry : stockList) {
            if (entry == null) {
                throw new IllegalArgumentException("stockList must not contain null entries");
            }
            entry.validate();
        }
    }

    public static final class Builder {

        private long itemId;
        private List<StockUpdateEntry> stockList;

        /** Required: id of the item. */
        public Builder itemId(long itemId) {
            this.itemId = itemId;
            return this;
        }

        /** Required: 1-50 models with their new stock. */
        public Builder stockList(List<StockUpdateEntry> stockList) {
            this.stockList = stockList;
            return this;
        }

        public UpdateStockRequest build() {
            UpdateStockRequest request = new UpdateStockRequest(this);
            request.validate();
            return request;
        }
    }
}