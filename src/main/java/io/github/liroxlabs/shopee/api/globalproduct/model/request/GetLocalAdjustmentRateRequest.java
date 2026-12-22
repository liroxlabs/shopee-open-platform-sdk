package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_local_adjustment_rate}: get
 * the cross-border price adjustment rate of a shop.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetLocalAdjustmentRateRequest {

    /** The unique identifier of the shop (required). */
    private Long shopId;

    private GetLocalAdjustmentRateRequest(Long shopId) {
        this.shopId = shopId;
        validate();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("shop_id", String.valueOf(shopId));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopId == null) {
            throw new IllegalArgumentException("shopId is required");
        }
    }
}