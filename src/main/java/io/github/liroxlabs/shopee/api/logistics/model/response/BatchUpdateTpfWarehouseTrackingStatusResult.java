package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.batch_update_tpf_warehouse_tracking_status}
 * ({@code POST /api/v2/logistics/batch_update_tpf_warehouse_tracking_status}).
 *
 * <p>NOTE: the official sample wraps the result object in a one-element
 * array under {@code response}; the documented tree (and this SDK) use
 * the plain object.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchUpdateTpfWarehouseTrackingStatusResult {

    /** The orders updated successfully. */
    private List<TpfSuccessEntry> successList;

    /** The orders that failed to update. */
    private List<TpfFailEntry> failList;

    /** One successfully updated package. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TpfSuccessEntry {

        private String orderSn;

        private String packageNumber;
    }

    /** One failed package. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TpfFailEntry {

        private String orderSn;

        private String packageNumber;

        /** The reason for failure. */
        private String failError;

        /** The reason for failure (detail). */
        private String failMessage;
    }
}