package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.global_product.update_stock}: update the stocks
 * of global models (1..50 per call).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateStockRequest {

    /** Maximum number of stock entries per call. */
    public static final int MAX_ENTRIES = 50;

    /** ID of global item (required). */
    private Long globalItemId;

    /** Stock settings for global models (required, 1..50). */
    private List<ModelStockEntry> stockList;

    private UpdateStockRequest(Long globalItemId, List<ModelStockEntry> stockList) {
        this.globalItemId = globalItemId;
        this.stockList = stockList;
        validate();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        m.put("stock_list", stockList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
        if (stockList == null || stockList.isEmpty()) {
            throw new IllegalArgumentException(
                    "stockList is required (1.." + MAX_ENTRIES + ")");
        }
        if (stockList.size() > MAX_ENTRIES) {
            throw new IllegalArgumentException(
                    "stockList accepts at most " + MAX_ENTRIES + " entries");
        }
        for (ModelStockEntry e : stockList) {
            if (e == null || e.getGlobalModelId() == null) {
                throw new IllegalArgumentException(
                        "each stockList entry needs a globalModelId");
            }
        }
    }

    /** One stock setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ModelStockEntry {

        /** ID of global model. */
        private Long globalModelId;

        /** Seller stock list. */
        private List<SellerStockEntry> sellerStock;

        public ModelStockEntry() {
        }

        public ModelStockEntry(Long globalModelId,
                               List<SellerStockEntry> sellerStock) {
            this.globalModelId = globalModelId;
            this.sellerStock = sellerStock;
        }
    }
}