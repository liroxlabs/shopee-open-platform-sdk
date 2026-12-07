package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Shared response of {@code v2.payment.generate_income_statement} and
 * {@code v2.payment.generate_income_report} (both
 * {@code GET /api/v2/payment/*}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class IncomeFileIdResult {

    /** The identifier of the generated income file. */
    private Long id;
}