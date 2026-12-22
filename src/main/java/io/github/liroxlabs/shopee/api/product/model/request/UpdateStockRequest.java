package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.product.update_stock}
 * ({@code POST /api/v2/product/update_stock}).
 *
 * <p>Shopee limits enforced by {@link #validate()}: {@code stock_list}
 * length 1-50.
 */
@Builder(builderClassName = "Builder")
@Getter
@ToString
@EqualsAndHashCode
public final class UpdateStockRequest {

    private final long itemId;
    private final List<StockUpdateEntry> stockList;

    private UpdateStockRequest(final long itemId, final List<StockUpdateEntry> stockList) {
        this.itemId = itemId;
        this.stockList = stockList;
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
}