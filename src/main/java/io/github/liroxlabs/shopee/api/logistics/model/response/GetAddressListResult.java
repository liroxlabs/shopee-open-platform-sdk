package io.github.liroxlabs.shopee.api.logistics.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.logistics.get_address_list}
 * ({@code GET /api/v2/logistics/get_address_list}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAddressListResult {

    /** Whether the shop shows the pickup address. */
    private Boolean showPickupAddress;

    /** The address list of the shop. */
    private List<AddressEntry> addressList;

    /** One shop address. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AddressEntry {

        /** The identity of the address. */
        private Long addressId;

        private String region;

        private String state;

        private String city;

        private String address;

        private String zipcode;

        private String district;

        private String town;

        /**
         * Flags of the address: DEFAULT_ADDRESS, PICK_UP_ADDRESS,
         * RETURN_ADDRESS, INBOUND_PICKUP_ADDRESS.
         */
        private List<String> addressType;
    }
}