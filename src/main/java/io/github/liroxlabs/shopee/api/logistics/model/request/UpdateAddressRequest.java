package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.update_address}
 * ({@code POST /api/v2/logistics/update_address}).
 *
 * <p>Note: the region cannot actually be changed; the field is still
 * required on the wire.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateAddressRequest {

    /** Unique identifier of the address (from get_address_list). */
    private Long addressId;

    /** The region of the address (not modifiable). */
    private String region;

    /** The state of the address. */
    private String state;

    /** The city of the address. */
    private String city;

    /** The district of the address. */
    private String district;

    /** The town of the address. */
    private String town;

    /** The detailed address description. */
    private String address;

    /** The zipcode of the address. */
    private String zipcode;

    /** Recipient's name at this address. */
    private String name;

    /** Contact phone number of the recipient. */
    private String phone;

    /**
     * Geolocation information, a JSON string (e.g. {@code "-"} to clear
     * the existing geo info).
     */
    private String geoInfo;

    private UpdateAddressRequest(
            Long addressId,
            String region,
            String state,
            String city,
            String district,
            String town,
            String address,
            String zipcode,
            String name,
            String phone,
            String geoInfo) {
        this.addressId = addressId;
        this.region = region;
        this.state = state;
        this.city = city;
        this.district = district;
        this.town = town;
        this.address = address;
        this.zipcode = zipcode;
        this.name = name;
        this.phone = phone;
        this.geoInfo = geoInfo;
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
        if (addressId == null) {
            throw new IllegalArgumentException("addressId is required");
        }
        if (region == null || region.isEmpty()) {
            throw new IllegalArgumentException("region is required");
        }
        if (state == null || state.isEmpty()) {
            throw new IllegalArgumentException("state is required");
        }
        if (city == null || city.isEmpty()) {
            throw new IllegalArgumentException("city is required");
        }
        if (district == null) {
            throw new IllegalArgumentException("district is required");
        }
        if (town == null) {
            throw new IllegalArgumentException("town is required");
        }
        if (address == null || address.isEmpty()) {
            throw new IllegalArgumentException("address is required");
        }
        if (zipcode == null || zipcode.isEmpty()) {
            throw new IllegalArgumentException("zipcode is required");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
        if (phone == null || phone.isEmpty()) {
            throw new IllegalArgumentException("phone is required");
        }
        if (geoInfo == null) {
            throw new IllegalArgumentException("geoInfo is required");
        }
    }
}