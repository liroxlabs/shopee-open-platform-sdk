package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.delete_address}
 * ({@code POST /api/v2/logistics/delete_address}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteAddressRequest {

    /** The identity of the address to delete. */
    private Long addressId;

    private DeleteAddressRequest(Builder b) {
        this.addressId = b.addressId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the address id is missing
     */
    public void validate() {
        if (addressId == null) {
            throw new IllegalArgumentException("addressId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long addressId;

        public Builder addressId(Long addressId) {
            this.addressId = addressId;
            return this;
        }

        public DeleteAddressRequest build() {
            DeleteAddressRequest request = new DeleteAddressRequest(this);
            request.validate();
            return request;
        }
    }
}