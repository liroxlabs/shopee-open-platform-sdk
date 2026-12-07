package io.github.liroxlabs.shopee.api.logistics.model.request;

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

    private UpdateAddressRequest(Builder b) {
        this.addressId = b.addressId;
        this.region = b.region;
        this.state = b.state;
        this.city = b.city;
        this.district = b.district;
        this.town = b.town;
        this.address = b.address;
        this.zipcode = b.zipcode;
        this.name = b.name;
        this.phone = b.phone;
        this.geoInfo = b.geoInfo;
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long addressId;
        private String region;
        private String state;
        private String city;
        private String district;
        private String town;
        private String address;
        private String zipcode;
        private String name;
        private String phone;
        private String geoInfo;

        public Builder addressId(Long addressId) {
            this.addressId = addressId;
            return this;
        }

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder district(String district) {
            this.district = district;
            return this;
        }

        public Builder town(String town) {
            this.town = town;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder zipcode(String zipcode) {
            this.zipcode = zipcode;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder geoInfo(String geoInfo) {
            this.geoInfo = geoInfo;
            return this;
        }

        public UpdateAddressRequest build() {
            UpdateAddressRequest request = new UpdateAddressRequest(this);
            request.validate();
            return request;
        }
    }
}