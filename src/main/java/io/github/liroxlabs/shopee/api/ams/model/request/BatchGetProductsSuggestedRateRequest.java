package io.github.liroxlabs.shopee.api.ams.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ams.batch_get_products_suggested_rate}: fetch the
 * suggested commission rate range of a batch of products.
 */
@Builder(builderClassName = "Builder")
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

    private BatchGetProductsSuggestedRateRequest(String itemIdList) {
        this.itemIdList = itemIdList;
        validate();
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
}