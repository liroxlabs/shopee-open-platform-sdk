package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.set_address_config}
 * ({@code POST /api/v2/logistics/set_address_config}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetAddressConfigRequest {

    /** Whether to show the pickup address. */
    private Boolean showPickupAddress;

    /** The address type configuration of the shop. */
    private AddressTypeConfig addressTypeConfig;

    private SetAddressConfigRequest(Builder b) {
        this.showPickupAddress = b.showPickupAddress;
        this.addressTypeConfig = b.addressTypeConfig;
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
        if (showPickupAddress == null) {
            throw new IllegalArgumentException("showPickupAddress is required");
        }
        if (addressTypeConfig == null
                || addressTypeConfig.getAddressId() == null
                || addressTypeConfig.getAddressType() == null
                || addressTypeConfig.getAddressType().isEmpty()) {
            throw new IllegalArgumentException(
                    "addressTypeConfig.addressId and addressType are required");
        }
    }

    /** The address type configuration. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AddressTypeConfig {

        /** The identifier of the address. */
        private Long addressId;

        /**
         * Address types: DEFAULT_ADDRESS, PICKUP_ADDRESS, RETURN_ADDRESS,
         * INBOUND_PICKUP_ADDRESS.
         */
        private List<String> addressType;
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Boolean showPickupAddress;
        private AddressTypeConfig addressTypeConfig;

        public Builder showPickupAddress(Boolean showPickupAddress) {
            this.showPickupAddress = showPickupAddress;
            return this;
        }

        public Builder addressTypeConfig(AddressTypeConfig addressTypeConfig) {
            this.addressTypeConfig = addressTypeConfig;
            return this;
        }

        public SetAddressConfigRequest build() {
            SetAddressConfigRequest request = new SetAddressConfigRequest(this);
            request.validate();
            return request;
        }
    }
}