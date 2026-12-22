package io.github.liroxlabs.shopee.api.firstmile.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.first_mile.get_channel_list}: the first-mile
 * logistics channels of a region.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetChannelListRequest {

    /** Available regions. */
    public static final String[] REGIONS = { "cn", "kr" };

    /** The region to ship parcels from (cn / kr). */
    private String region;

    private GetChannelListRequest(String region) {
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
}