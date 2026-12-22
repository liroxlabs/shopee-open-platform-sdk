package io.github.liroxlabs.shopee.api.fbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.fbs.query_br_shop_block_status}: whether the shop
 * is blocked from FBS (BR).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryBrShopBlockStatusResult {

    /** The shop id. */
    private Long shopId;

    /** Whether the shop is blocked. */
    private Boolean isBlock;

}