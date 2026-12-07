package io.github.liroxlabs.shopee.api.order.model.response;

import java.util.ArrayList;

import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Payload of {@code v2.order.generate_fbs_invoices}.
 *
 * <p>Returned at the <b>top level</b> of the envelope (field
 * {@code result_list}), with a numeric {@code error} (0 = success).
 * The payload <i>is</i> the list itself - one entry per created download
 * task - so this class directly extends {@link ArrayList} of
 * {@link FbsTaskResult}.
 */
@ToString
@EqualsAndHashCode
public class GenerateFbsInvoicesResult extends ArrayList<GenerateFbsInvoicesResult.FbsTaskResult> {

    public GenerateFbsInvoicesResult() {
        super();
    }

    /** The outcome of one created download task. */
    @lombok.Getter
    @lombok.Setter
    @ToString
    @EqualsAndHashCode
    public static class FbsTaskResult {

        /** The task identifier (use it in get_fbs_invoices_result / download_fbs_invoices). */
        private Long requestId;

        /** Failure error code (null/empty when the task was created). */
        private String failError;

        /** Failure message (null/empty when the task was created). */
        private String failMessage;
    }
}