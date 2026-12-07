package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.order.handle_prescription_check}
 * (the {@code response} object).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class HandlePrescriptionCheckResult {

    /**
     * Whether the request (approve/reject) has been executed successfully.
     * Boolean (not primitive) on purpose: the wire field is {@code is_success},
     * which Jackson only derives correctly from a wrapper-typed getter.
     */
    private Boolean isSuccess;
}