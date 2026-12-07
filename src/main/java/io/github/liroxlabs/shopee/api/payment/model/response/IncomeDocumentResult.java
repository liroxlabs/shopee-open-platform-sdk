package io.github.liroxlabs.shopee.api.payment.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Shared response of {@code v2.payment.get_income_statement} and
 * {@code v2.payment.get_income_report} (both
 * {@code GET /api/v2/payment/*}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class IncomeDocumentResult {

    /** The identifier of the income file request. */
    private Long id;

    /** The income file name. */
    private String fileName;

    /**
     * The file status: STATUS_INVALID = 0, STATUS_PROCESSING = 1,
     * STATUS_DOWNLOADABLE = 2, STATUS_DOWNLOADED = 3, STATUS_FAILED = 4.
     */
    private Integer status;

    /** The file generation time. */
    private Long generatedTime;

    /** The link to download the income file. */
    private String fileLink;
}