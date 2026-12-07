package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_flash_sale.update_shop_flash_sale}
 * ({@code POST /api/v2/shop_flash_sale/update_shop_flash_sale}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateShopFlashSaleRequest {

    private Long flashSaleId;

    /** The status to set: 1 = enabled, 2 = disabled. */
    private Integer status;

    private UpdateShopFlashSaleRequest(Builder b) {
        this.flashSaleId = b.flashSaleId;
        this.status = b.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("flash_sale_id", flashSaleId);
        m.put("status", status);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (flashSaleId == null || flashSaleId <= 0L) {
            throw new IllegalArgumentException("flashSaleId is required");
        }
        if (status == null || (status != 1 && status != 2)) {
            throw new IllegalArgumentException("status is required (1 = enabled, 2 = disabled)");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long flashSaleId;
        private Integer status;

        public Builder flashSaleId(Long flashSaleId) {
            this.flashSaleId = flashSaleId;
            return this;
        }

        public Builder status(Integer status) {
            this.status = status;
            return this;
        }

        public UpdateShopFlashSaleRequest build() {
            UpdateShopFlashSaleRequest request = new UpdateShopFlashSaleRequest(this);
            request.validate();
            return request;
        }
    }
}