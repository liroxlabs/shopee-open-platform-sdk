package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_channel_list}: the first-mile
 * logistics channels of a region.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetChannelListRequest {

    /** Available regions. */
    public static final String[] REGIONS = { "cn", "kr" };

    /** The region to ship parcels from (cn / kr). */
    private String region;

    private GetChannelListRequest(Builder b) {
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
        if (region == null || region.isEmpty()) {
            throw new IllegalArgumentException("region is required (cn/kr)");
        }
        boolean known = false;
        for (String r : REGIONS) {
            if (r.equalsIgnoreCase(region)) {
                known = true;
                break;
            }
        }
        if (!known) {
            throw new IllegalArgumentException("region must be cn or kr: " + region);
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String region;

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public GetChannelListRequest build() {
            GetChannelListRequest request = new GetChannelListRequest(this);
            request.validate();
            return request;
        }
    }
}