package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.shop_flash_sale.get_shop_flash_sale_items}
 * ({@code GET /api/v2/shop_flash_sale/get_shop_flash_sale_items}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopFlashSaleItemsRequest {

    /** Maximum allowed offset. */
    public static final long MAX_OFFSET = 1000L;

    /** Maximum allowed page size. */
    public static final long MAX_LIMIT = 100L;

    private Long flashSaleId;

    /** 0..1000. */
    private Long offset;

    /** 1..100. */
    private Long limit;

    private GetShopFlashSaleItemsRequest(Long flashSaleId, Long offset, Long limit) {
        this.flashSaleId = flashSaleId;
        this.offset = offset;
        this.limit = limit;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("flash_sale_id", String.valueOf(flashSaleId));
        m.put("offset", String.valueOf(offset));
        m.put("limit", String.valueOf(limit));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (flashSaleId == null || flashSaleId <= 0L) {
            throw new IllegalArgumentException("flashSaleId is required");
        }
        if (offset == null || offset < 0L || offset > MAX_OFFSET) {
            throw new IllegalArgumentException("offset is required (0.." + MAX_OFFSET + ")");
        }
        if (limit == null || limit < 1L || limit > MAX_LIMIT) {
            throw new IllegalArgumentException("limit is required (1.." + MAX_LIMIT + ")");
        }
    }
}