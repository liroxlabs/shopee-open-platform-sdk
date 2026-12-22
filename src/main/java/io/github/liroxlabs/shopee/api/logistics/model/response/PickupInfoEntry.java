package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * The {@code pickup} object of the shipping parameter results: available
 * pickup addresses and their time slots.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PickupInfoEntry {

    /** List of available pickup addresses. */
    private List<PickupAddressEntry> addressList;

    /** One available pickup address with its time slots. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PickupAddressEntry {

        /** The identity of the address. */
        private Long addressId;

        private String region;

        private String state;

        private String city;

        private String district;

        private String town;

        private String address;

        private String zipcode;

        /**
         * Flags of the shop address: default_address, pickup_address,
         * return_address, current_address.
         */
        private List<String> addressFlag;

        /** Pickup time slots corresponding to this address. */
        private List<PickupTimeSlotEntry> timeSlotList;
    }

    /** One pickup time slot. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PickupTimeSlotEntry {

        /** The date of the pickup time (unix timestamp). */
        private Long date;

        /** The text description of the pickup time. */
        private String timeText;

        /** The identity of the pickup time. */
        private String pickupTimeId;

        /** Contains {@code recommended} for the slot Shopee suggests. */
        private List<String> flags;
    }
}