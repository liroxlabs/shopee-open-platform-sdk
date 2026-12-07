package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.batch_get_products_suggested_rate}: fetch the
 * suggested commission rate range of a batch of products.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchGetProductsSuggestedRateRequest {

    /** Maximum number of item ids per call. */
    public static final int MAX_ITEM_IDS = 20;

    /**
     * Item ids, comma separated (e.g. {@code "1,12,123"}), at most 20.
     */
    private String itemIdList;

    private BatchGetProductsSuggestedRateRequest(Builder b) {
        this.itemIdList = b.itemIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("item_id_list", itemIdList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (itemIdList == null || itemIdList.trim().isEmpty()) {
            throw new IllegalArgumentException("itemIdList is required");
        }
        int count = 0;
        for (String part : itemIdList.split(",")) {
            if (!part.trim().isEmpty()) {
                count++;
            }
        }
        if (count == 0) {
            throw new IllegalArgumentException("itemIdList is required");
        }
        if (count > MAX_ITEM_IDS) {
            throw new IllegalArgumentException(
                    "itemIdList must contain at most " + MAX_ITEM_IDS + " ids");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String itemIdList;

        public Builder itemIdList(String itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public BatchGetProductsSuggestedRateRequest build() {
            BatchGetProductsSuggestedRateRequest request =
                    new BatchGetProductsSuggestedRateRequest(this);
            request.validate();
            return request;
        }
    }
}