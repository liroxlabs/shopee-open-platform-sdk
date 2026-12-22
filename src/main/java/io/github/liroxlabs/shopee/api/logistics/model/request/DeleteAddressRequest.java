package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.delete_address}
 * ({@code POST /api/v2/logistics/delete_address}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteAddressRequest {

    /** The identity of the address to delete. */
    private Long addressId;

    private DeleteAddressRequest(Long addressId) {
        this.addressId = addressId;
        validate();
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
}