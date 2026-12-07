package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_courier_delivery_channel_list}: the
 * courier delivery logistics products and their couriers of a region.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCourierDeliveryChannelListRequest {

    /** The region to ship parcels from (cn). */
    private String region;

    private GetCourierDeliveryChannelListRequest(Builder b) {
        this.region = b.region;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String region;

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public GetCourierDeliveryChannelListRequest build() {
            GetCourierDeliveryChannelListRequest request =
                    new GetCourierDeliveryChannelListRequest(this);
            request.validate();
            return request;
        }
    }
}