package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_flash_sale.delete_shop_flash_sale}
 * ({@code POST /api/v2/shop_flash_sale/delete_shop_flash_sale}).
 *
 * <p>Ongoing and expired shop flash sales cannot be deleted.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteShopFlashSaleRequest {

    private Long flashSaleId;

    private DeleteShopFlashSaleRequest(Builder b) {
        this.flashSaleId = b.flashSaleId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("flash_sale_id", flashSaleId);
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

        public DeleteShopFlashSaleRequest build() {
            DeleteShopFlashSaleRequest request = new DeleteShopFlashSaleRequest(this);
            request.validate();
            return request;
        }
    }
}