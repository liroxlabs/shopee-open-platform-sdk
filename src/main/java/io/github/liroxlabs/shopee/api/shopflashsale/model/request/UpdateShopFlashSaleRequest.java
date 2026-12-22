package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop_flash_sale.update_shop_flash_sale}
 * ({@code POST /api/v2/shop_flash_sale/update_shop_flash_sale}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateShopFlashSaleRequest {

    private Long flashSaleId;

    /** The status to set: 1 = enabled, 2 = disabled. */
    private Integer status;

    private UpdateShopFlashSaleRequest(Long flashSaleId, Integer status) {
        this.flashSaleId = flashSaleId;
        this.status = status;
        validate();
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
}