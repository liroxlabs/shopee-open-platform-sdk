package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * The {@code batch_download} object of {@code v2.order.generate_fbs_invoices}:
 * the tax document download task to create (BR FBS sellers only).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FbsBatchDownload {

    /** Required: start date, format YYYYMMDD (e.g. 20240101). */
    private Long start;

    /** Required: end date, format YYYYMMDD (e.g. 20240131). */
    private Long end;

    /**
     * Required: the tax document type.
     * 1 REMESSA, 2 RETURN, 3 SYMBOLIC_RETURN, 4 SALE, 5 ENTRADA,
     * 6 SYMBOLIC_REMESSA, 7 ALL, 8 EXPORT, 9 CANCELLATION, 10 EXPORT_DEVOLUCAO,
     * 11 TRANSFER, 12 TRANSFER_REMESSA, 13 REVERSE_TRANSFER.
     */
    private Integer documentType;

    /** Required: 1 = xml only, 2 = pdf only, 3 = both. */
    private Integer fileType;

    /**
     * Optional: 1 = authorized only, 2 = cancelled, 3 = disabled invoice.
     * When omitted, documents under ALL statuses are included.
     */
    private Integer documentStatus;

    /**
     * Required: the CNPJ of the seller's branch (e.g. "00.000.000/0000-00").
     * Must match one of the CNPJ branches registered for the seller;
     * multiple selection is not allowed.
     */
    private String cnpj;
}