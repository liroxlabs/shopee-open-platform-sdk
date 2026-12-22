package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.logistics.batch_update_tpf_warehouse_tracking_status}
 * ({@code POST /api/v2/logistics/batch_update_tpf_warehouse_tracking_status}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BatchUpdateTpfWarehouseTrackingStatusRequest {

    /** The name of the 3PF warehouse vendor, e.g. "Shopee 3PF". */
    private String tpfName;

    /**
     * The 3PF tracking status, e.g. 3pf_warehouse_order_created,
     * 3pf_warehouse_outbound_done (lower case).
     */
    private String tpfTrackingStatus;

    /** The packages to update. */
    private List<TpfPackageStatusEntry> packageList;

    private BatchUpdateTpfWarehouseTrackingStatusRequest(
            String tpfName,
            String tpfTrackingStatus,
            List<TpfPackageStatusEntry> packageList) {
        this.tpfName = tpfName;
        this.tpfTrackingStatus = tpfTrackingStatus;
        this.packageList = packageList;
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
        if (tpfName == null || tpfName.isEmpty()) {
            throw new IllegalArgumentException("tpfName is required");
        }
        if (tpfTrackingStatus == null || tpfTrackingStatus.isEmpty()) {
            throw new IllegalArgumentException("tpfTrackingStatus is required");
        }
        if (packageList == null || packageList.isEmpty()) {
            throw new IllegalArgumentException("packageList is required");
        }
        for (TpfPackageStatusEntry e : packageList) {
            if (e == null || e.getOrderSn() == null || e.getOrderSn().isEmpty()
                    || e.getPackageNumber() == null || e.getPackageNumber().isEmpty()
                    || e.getUpdateTime() == null) {
                throw new IllegalArgumentException(
                        "packageList[].orderSn/packageNumber/updateTime are required");
            }
        }
    }

    /** One package with its 3PF tracking status timestamp. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class TpfPackageStatusEntry {

        /** Shopee's unique identifier for the order. */
        private String orderSn;

        /** Shopee's unique identifier for the package under the order. */
        private String packageNumber;

        /**
         * Timestamp of the 3PF tracking status (must fall between the
         * order creation and the 3PL pickup).
         */
        private Long updateTime;
    }
}