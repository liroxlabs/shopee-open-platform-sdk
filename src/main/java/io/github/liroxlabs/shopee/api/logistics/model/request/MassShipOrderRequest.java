package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.mass_ship_order}
 * ({@code POST /api/v2/logistics/mass_ship_order}).
 *
 * <p>Batches shipment for up to 50 packages under the same
 * {@code product_location_id} and the same {@code logistics_channel_id}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MassShipOrderRequest {

    private static final int MAX_PACKAGES = 50;

    /** The logistics channel id. */
    private Long logisticsChannelId;

    /** The product location (warehouse) id. */
    private String productLocationId;

    /** The packages to ship (1-50). */
    private List<PackageNumberEntry> packageList;

    /** Pickup info; required when {@code info_needed} contains {@code pickup}. */
    private PickupShippingInfo pickup;

    /** Dropoff info; required when {@code info_needed} contains {@code dropoff}. */
    private DropoffShippingInfo dropoff;

    /** Per-package tracking numbers for non-integrated channels. */
    private List<NonIntegratedTrackingEntry> nonIntegrated;

    private MassShipOrderRequest(Builder b) {
        this.logisticsChannelId = b.logisticsChannelId;
        this.productLocationId = b.productLocationId;
        this.packageList = b.packageList;
        this.pickup = b.pickup;
        this.dropoff = b.dropoff;
        this.nonIntegrated = b.nonIntegrated;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing or
     *         the package list is out of the 1-50 range
     */
    public void validate() {
        if (logisticsChannelId == null) {
            throw new IllegalArgumentException("logisticsChannelId is required");
        }
        if (productLocationId == null || productLocationId.isEmpty()) {
            throw new IllegalArgumentException("productLocationId is required");
        }
        if (packageList == null || packageList.isEmpty() || packageList.size() > MAX_PACKAGES) {
            throw new IllegalArgumentException("packageList must contain 1-50 packages");
        }
        for (PackageNumberEntry e : packageList) {
            if (e == null || e.getPackageNumber() == null || e.getPackageNumber().isEmpty()) {
                throw new IllegalArgumentException("packageList[].packageNumber is required");
            }
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long logisticsChannelId;
        private String productLocationId;
        private List<PackageNumberEntry> packageList;
        private PickupShippingInfo pickup;
        private DropoffShippingInfo dropoff;
        private List<NonIntegratedTrackingEntry> nonIntegrated;

        public Builder logisticsChannelId(Long logisticsChannelId) {
            this.logisticsChannelId = logisticsChannelId;
            return this;
        }

        public Builder productLocationId(String productLocationId) {
            this.productLocationId = productLocationId;
            return this;
        }

        public Builder packageList(List<PackageNumberEntry> packageList) {
            this.packageList = packageList;
            return this;
        }

        public Builder packageList(String... packageNumbers) {
            this.packageList = PackageNumberEntry.of(packageNumbers);
            return this;
        }

        public Builder pickup(PickupShippingInfo pickup) {
            this.pickup = pickup;
            return this;
        }

        public Builder dropoff(DropoffShippingInfo dropoff) {
            this.dropoff = dropoff;
            return this;
        }

        public Builder nonIntegrated(List<NonIntegratedTrackingEntry> nonIntegrated) {
            this.nonIntegrated = nonIntegrated;
            return this;
        }

        public MassShipOrderRequest build() {
            MassShipOrderRequest request = new MassShipOrderRequest(this);
            request.validate();
            return request;
        }
    }

    /**
     * One {@code non_integrated[]} entry of
     * {@code v2.logistics.mass_ship_order}: the tracking number per
     * package.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class NonIntegratedTrackingEntry {

        /** Shopee's unique identifier for the package. */
        private String packageNumber;

        /** The tracking number assigned by the shipping carrier. */
        private String trackingNumber;

        public NonIntegratedTrackingEntry() {
        }

        public NonIntegratedTrackingEntry(String packageNumber, String trackingNumber) {
            this.packageNumber = packageNumber;
            this.trackingNumber = trackingNumber;
        }
    }
}