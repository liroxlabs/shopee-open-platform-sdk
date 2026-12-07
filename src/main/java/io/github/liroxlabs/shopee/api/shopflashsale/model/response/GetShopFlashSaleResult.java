package io.github.liroxlabs.shopee.api.shopflashsale.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.shop_flash_sale.get_shop_flash_sale}
 * ({@code GET /api/v2/shop_flash_sale/get_shop_flash_sale}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopFlashSaleResult {

    private Long timeslotId;

    private Long flashSaleId;

    /** 0: deleted, 1: enabled, 2: disabled. */
    private Integer status;

    private Long startTime;

    private Long endTime;

    /** The number of enabled items in the shop flash sale. */
    private Integer enabledItemCount;

    /** The number of items in the shop flash sale. */
    private Integer itemCount;

    /** 1: upcoming, 2: ongoing, 3: expired. */
    private Integer type;
}