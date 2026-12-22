package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.payment.set_shop_installment_status}
 * ({@code POST /api/v2/payment/set_shop_installment_status}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetShopInstallmentStatusRequest {

    /** The status of installment: 1 = enabled, 0 = disabled. */
    private Integer installmentStatus;

    private SetShopInstallmentStatusRequest(Integer installmentStatus) {
        this.installmentStatus = installmentStatus;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (installmentStatus == null
                || (installmentStatus != 0 && installmentStatus != 1)) {
            throw new IllegalArgumentException("installmentStatus must be 0 or 1");
        }
    }
}