package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.get_mass_tracking_number}
 * ({@code POST /api/v2/logistics/get_mass_tracking_number}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetMassTrackingNumberRequest {

    private static final int MAX_PACKAGES = 50;

    /** The packages to fetch tracking numbers for (1-50). */
    private List<PackageNumberEntry> packageList;

    /** The response fields to return, e.g. {@code first_mile_tracking_number}. */
    private String responseOptionalFields;

    private GetMassTrackingNumberRequest(Builder b) {
        this.packageList = b.packageList;
        this.responseOptionalFields = b.responseOptionalFields;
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
        if (packageList == null || packageList.isEmpty() || packageList.size() > MAX_PACKAGES) {
            throw new IllegalArgumentException("packageList must contain 1-50 packages");
        }
        for (PackageNumberEntry e : packageList) {
            if (e == null || e.getPackageNumber() == null || e.getPackageNumber().isEmpty()) {
                throw new IllegalArgumentException("packageList[].packageNumber is required");
            }
        }
        if (responseOptionalFields == null || responseOptionalFields.isEmpty()) {
            throw new IllegalArgumentException("responseOptionalFields is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<PackageNumberEntry> packageList;
        private String responseOptionalFields;

        public Builder packageList(List<PackageNumberEntry> packageList) {
            this.packageList = packageList;
            return this;
        }

        public Builder packageList(String... packageNumbers) {
            this.packageList = PackageNumberEntry.of(packageNumbers);
            return this;
        }

        public Builder responseOptionalFields(String responseOptionalFields) {
            this.responseOptionalFields = responseOptionalFields;
            return this;
        }

        public GetMassTrackingNumberRequest build() {
            GetMassTrackingNumberRequest request = new GetMassTrackingNumberRequest(this);
            request.validate();
            return request;
        }
    }
}