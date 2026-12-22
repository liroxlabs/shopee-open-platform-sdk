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
 * Request of {@code v2.global_product.update_price}: update the prices
 * of global models (1..50 per call).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdatePriceRequest {

    /** Maximum number of price entries per call. */
    public static final int MAX_ENTRIES = 50;

    /** ID of global item (required). */
    private Long globalItemId;

    /** Price settings for global models (required, 1..50). */
    private List<PriceEntry> priceList;

    private UpdatePriceRequest(Long globalItemId, List<PriceEntry> priceList) {
        this.globalItemId = globalItemId;
        this.priceList = priceList;
        validate();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        m.put("price_list", priceList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
        if (priceList == null || priceList.isEmpty()) {
            throw new IllegalArgumentException(
                    "priceList is required (1.." + MAX_ENTRIES + ")");
        }
        if (priceList.size() > MAX_ENTRIES) {
            throw new IllegalArgumentException(
                    "priceList accepts at most " + MAX_ENTRIES + " entries");
        }
        for (PriceEntry e : priceList) {
            if (e == null || e.getGlobalModelId() == null
                    || e.getOriginalPrice() == null) {
                throw new IllegalArgumentException(
                        "each priceList entry needs globalModelId and "
                                + "originalPrice");
            }
        }
    }

    /** One price setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PriceEntry {

        /** ID of global model. */
        private Long globalModelId;

        /** Original price. */
        private Float originalPrice;

        public PriceEntry() {
        }

        public PriceEntry(Long globalModelId, Float originalPrice) {
            this.globalModelId = globalModelId;
            this.originalPrice = originalPrice;
        }
    }
}