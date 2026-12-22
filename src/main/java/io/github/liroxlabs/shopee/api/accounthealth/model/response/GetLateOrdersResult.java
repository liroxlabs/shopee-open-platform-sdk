package io.github.liroxlabs.shopee.api.accounthealth.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.account_health.get_late_orders}
 * ({@code GET /api/v2/account_health/get_late_orders}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetLateOrdersResult {

    /** The late orders of the shop. */
    private List<LateOrderEntry> lateOrderList;

    /** Total number of late orders. */
    private Integer totalCount;

    /** One late order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LateOrderEntry {

        private String orderSn;

        /** The shipping deadline of the order. */
        private Long shippingDeadline;

        /** Late-by days. */
        private Integer lateByDays;
    }
}