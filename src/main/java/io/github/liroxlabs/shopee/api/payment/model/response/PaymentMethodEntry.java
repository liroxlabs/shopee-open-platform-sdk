package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One element of the {@code response} array of
 * {@code v2.payment.get_payment_method_list}
 * ({@code GET /api/v2/payment/get_payment_method_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PaymentMethodEntry {

    /** The payment methods available in the region. */
    private List<String> paymentMethod;

    /** The region the methods apply to (e.g. ID, MY, SG). */
    private String region;
}