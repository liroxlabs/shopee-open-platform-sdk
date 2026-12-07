package io.github.liroxlabs.shopee.api.shopflashsale.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result shared by {@code v2.shop_flash_sale.create_shop_flash_sale},
 * {@code update_shop_flash_sale} and {@code delete_shop_flash_sale}:
 * the flash sale id together with its timeslot and status.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FlashSaleStatusResult {

    private Long timeslotId;

    private Long flashSaleId;

    /** 0: deleted, 1: enabled, 2: disabled, 3: system_rejected. */
    private Integer status;
}