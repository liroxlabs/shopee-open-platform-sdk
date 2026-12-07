package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_flash_sale.get_shop_flash_sale_items}
 * ({@code GET /api/v2/shop_flash_sale/get_shop_flash_sale_items}).
 */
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

    private GetShopFlashSaleItemsRequest(Builder b) {
        this.flashSaleId = b.flashSaleId;
        this.offset = b.offset;
        this.limit = b.limit;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long flashSaleId;
        private Long offset;
        private Long limit;

        public Builder flashSaleId(Long flashSaleId) {
            this.flashSaleId = flashSaleId;
            return this;
        }

        public Builder offset(Long offset) {
            this.offset = offset;
            return this;
        }

        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        public GetShopFlashSaleItemsRequest build() {
            GetShopFlashSaleItemsRequest request = new GetShopFlashSaleItemsRequest(this);
            request.validate();
            return request;
        }
    }
}