package io.github.liroxlabs.shopee.api.shopflashsale.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.shop_flash_sale.get_shop_flash_sale_list}
 * ({@code GET /api/v2/shop_flash_sale/get_shop_flash_sale_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopFlashSaleListResult {

    /** The number of shop flash sales that the shop has. */
    private Long totalCount;

    private List<FlashSaleEntry> flashSaleList;

    /** One shop flash sale. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FlashSaleEntry {

        private Long timeslotId;

        private Long flashSaleId;

        /** 0: deleted, 1: enabled, 2: disabled, 3: system_rejected. */
        private Integer status;

        private Long startTime;

        private Long endTime;

        /** The number of enabled items in the shop flash sale. */
        private Integer enabledItemCount;

        /** The number of items in the shop flash sale. */
        private Integer itemCount;

        /** 1: upcoming, 2: ongoing, 3: expired. */
        private Integer type;

        /** Number of reminders set. */
        private Long remindmeCount;

        /** Number of product clicks. */
        private Long clickCount;
    }
}