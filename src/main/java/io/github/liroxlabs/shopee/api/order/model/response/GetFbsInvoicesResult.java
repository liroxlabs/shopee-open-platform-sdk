package io.github.liroxlabs.shopee.api.order.model.response;

import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;

/**
 * Payload of {@code v2.order.get_fbs_invoices_result}.
 *
 * <p>Returned at the <b>top level</b> of the envelope (field
 * {@code result_list}), with a numeric {@code error} (0 = success).
 * The payload <i>is</i> the list itself - one status entry per queried
 * task id - so this class directly extends {@link ArrayList} of
 * {@link FbsTaskStatus}.
 */
@ToString
@EqualsAndHashCode
public class GetFbsInvoicesResult extends ArrayList<GetFbsInvoicesResult.FbsTaskStatus> {

    public GetFbsInvoicesResult() {
        super();
    }

    /** The status of one download task. */
    @lombok.Getter
    @lombok.Setter
    @ToString
    @EqualsAndHashCode
    public static class FbsTaskStatus {

        /** The task identifier (as queried). */
        private Long requestId;

        /** The file name of the generated document (present when READY). */
        private String fileName;

        /** The task status, e.g. READY. */
        private String status;
    }
}