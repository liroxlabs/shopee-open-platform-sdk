package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.get_courier_delivery_channel_list}: the
 * courier delivery logistics products and their couriers of a region.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryChannelListRequest {

    /** The region to ship parcels from (cn). */
    private String region;

    private GetCourierDeliveryChannelListRequest(String region) {
        this.region = region;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (region != null) {
            m.put("region", region);
        }
        return m;
    }

    /** @throws IllegalArgumentException when the region is invalid */
    public void validate() {
        if (region == null || !region.equalsIgnoreCase("cn")) {
            throw new IllegalArgumentException("region must be cn: " + region);
        }
    }
}