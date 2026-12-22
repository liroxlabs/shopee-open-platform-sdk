package io.github.liroxlabs.shopee.api.logistics.model.request;

import io.github.liroxlabs.shopee.api.logistics.model.common.PackagingDimensionEntry;
import io.github.liroxlabs.shopee.api.logistics.model.common.PackagingFeeEntry;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.set_mart_packaging_info}
 * ({@code POST /api/v2/logistics/set_mart_packaging_info}).
 */
@Builder(builderClassName = "Builder")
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

    private SetMartPackagingInfoRequest(
            Boolean enable,
            PackagingDimensionEntry dimension,
            PackagingFeeEntry packagingFee) {
        this.enable = enable;
        this.dimension = dimension;
        this.packagingFee = packagingFee;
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
}
