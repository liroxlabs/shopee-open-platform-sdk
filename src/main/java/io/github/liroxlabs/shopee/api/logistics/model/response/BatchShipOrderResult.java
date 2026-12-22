package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.logistics.batch_ship_order}
 * ({@code POST /api/v2/logistics/batch_ship_order}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchShipOrderResult {

    /** The per-order result. */
    private List<BatchShipResultEntry> resultList;

    /** The result of one shipped order. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BatchShipResultEntry {

        private String orderSn;

        private String packageNumber;

        /** The error type if this element hit an error. */
        private String failError;

        /** The error details if this element hit an error. */
        private String failMessage;
    }
}