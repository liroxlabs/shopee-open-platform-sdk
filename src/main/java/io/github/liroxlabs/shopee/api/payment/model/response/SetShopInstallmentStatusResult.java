package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.payment.set_shop_installment_status}
 * ({@code POST /api/v2/payment/set_shop_installment_status}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetShopInstallmentStatusResult {

    /** The installment status for the shop (1 = enabled, 0 = disabled). */
    private Integer installmentStatus;
}