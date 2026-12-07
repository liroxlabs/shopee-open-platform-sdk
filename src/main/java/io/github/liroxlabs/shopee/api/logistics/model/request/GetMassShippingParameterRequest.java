package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_mass_shipping_parameter}
 * ({@code POST /api/v2/logistics/get_mass_shipping_parameter}).
 *
 * <p>Only batches the shipping parameter for packages under the same
 * {@code product_location_id} and the same {@code logistics_channel_id};
 * {@code package_list} holds 1–50 packages.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMassShippingParameterRequest {

    private static final int MAX_PACKAGES = 50;

    /** The logistics channel id. */
    private Long logisticsChannelId;

    /** The product location (warehouse) id. */
    private String productLocationId;

    /** The packages to fetch parameters for (1-50). */
    private List<PackageNumberEntry> packageList;

    private GetMassShippingParameterRequest(Builder b) {
        this.logisticsChannelId = b.logisticsChannelId;
        this.productLocationId = b.productLocationId;
        this.packageList = b.packageList;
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

        public GetMassShippingParameterRequest build() {
            GetMassShippingParameterRequest request = new GetMassShippingParameterRequest(this);
            request.validate();
            return request;
        }
    }
}