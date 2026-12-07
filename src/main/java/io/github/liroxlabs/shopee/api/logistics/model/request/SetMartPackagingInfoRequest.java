package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import io.github.liroxlabs.shopee.api.logistics.model.common.PackagingDimensionEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.PackagingFeeEntry;

/**
 * Request of {@code v2.logistics.set_mart_packaging_info}
 * ({@code POST /api/v2/logistics/set_mart_packaging_info}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetMartPackagingInfoRequest {

    /**
     * Whether the packaging fee configuration is enabled (true = the
     * seller charges a packaging fee).
     */
    private Boolean enable;

    /** The packaging dimension (required when enable = true). */
    private PackagingDimensionEntry dimension;

    /** The packaging fee (required when enable = true). */
    private PackagingFeeEntry packagingFee;

    private SetMartPackagingInfoRequest(Builder b) {
        this.enable = b.enable;
        this.dimension = b.dimension;
        this.packagingFee = b.packagingFee;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (enable == null) {
            throw new IllegalArgumentException("enable is required");
        }
        if (Boolean.TRUE.equals(enable)) {
            if (dimension == null || dimension.getLength() == null
                    || dimension.getWidth() == null || dimension.getHeight() == null) {
                throw new IllegalArgumentException(
                        "dimension.length/width/height are required when enable = true");
            }
            if (packagingFee == null || packagingFee.getValue() == null) {
                throw new IllegalArgumentException(
                        "packagingFee.value is required when enable = true");
            }
        }
    }

    /** The packaging dimension in centimeters. */

    /** The packaging fee in the local currency. */

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Boolean enable;
        private PackagingDimensionEntry dimension;
        private PackagingFeeEntry packagingFee;

        public Builder enable(Boolean enable) {
            this.enable = enable;
            return this;
        }

        public Builder dimension(PackagingDimensionEntry dimension) {
            this.dimension = dimension;
            return this;
        }

        public Builder packagingFee(PackagingFeeEntry packagingFee) {
            this.packagingFee = packagingFee;
            return this;
        }

        public SetMartPackagingInfoRequest build() {
            SetMartPackagingInfoRequest request = new SetMartPackagingInfoRequest(this);
            request.validate();
            return request;
        }
    }
}
