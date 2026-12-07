package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_local_adjustment_rate}: get
 * the cross-border price adjustment rate of a shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetLocalAdjustmentRateRequest {

    /** The unique identifier of the shop (required). */
    private Long shopId;

    private GetLocalAdjustmentRateRequest(Builder b) {
        this.shopId = b.shopId;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long shopId;

        public Builder shopId(Long shopId) {
            this.shopId = shopId;
            return this;
        }

        public GetLocalAdjustmentRateRequest build() {
            GetLocalAdjustmentRateRequest request =
                    new GetLocalAdjustmentRateRequest(this);
            request.validate();
            return request;
        }
    }
}