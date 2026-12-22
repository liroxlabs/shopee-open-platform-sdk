package io.github.liroxlabs.shopee.api.fbs.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.fbs.query_br_sku_block_status}: queries whether a
 * product is blocked from selling its warehouse stock (BR).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryBrSkuBlockStatusRequest {

    /** The shop sku id (itemID_modelID, e.g. "123_234"). Required. */
    private String shopSkuId;

    private QueryBrSkuBlockStatusRequest(String shopSkuId) {
        this.shopSkuId = shopSkuId;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("shop_sku_id", shopSkuId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopSkuId == null || shopSkuId.isEmpty()) {
            throw new IllegalArgumentException("shopSkuId is required");
        }
    }
}