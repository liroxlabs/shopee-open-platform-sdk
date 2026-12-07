package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_flash_sale.get_shop_flash_sale}
 * ({@code GET /api/v2/shop_flash_sale/get_shop_flash_sale}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopFlashSaleRequest {

    private Long flashSaleId;

    private GetShopFlashSaleRequest(Builder b) {
        this.flashSaleId = b.flashSaleId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("flash_sale_id", String.valueOf(flashSaleId));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (flashSaleId == null || flashSaleId <= 0L) {
            throw new IllegalArgumentException("flashSaleId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long flashSaleId;

        public Builder flashSaleId(Long flashSaleId) {
            this.flashSaleId = flashSaleId;
            return this;
        }

        public GetShopFlashSaleRequest build() {
            GetShopFlashSaleRequest request = new GetShopFlashSaleRequest(this);
            request.validate();
            return request;
        }
    }
}