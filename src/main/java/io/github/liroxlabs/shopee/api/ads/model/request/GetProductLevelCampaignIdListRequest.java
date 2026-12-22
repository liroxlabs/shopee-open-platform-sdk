package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.ads.get_product_level_campaign_id_list}: a paged
 * list of the product-level campaign ids of a shop. All parameters are
 * optional.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductLevelCampaignIdListRequest {

    /** Applicable values of {@code ad_type}. */
    public static final List<String> AD_TYPES =
            Arrays.asList("", "all", "auto", "manual");

    /** Ad type filter: "", all, auto or manual. */
    private String adType;

    /** Number of records to skip. Default 0 on the server side. */
    private Long offset;

    /** Maximum number of records to return. */
    private Long limit;

    private GetProductLevelCampaignIdListRequest(String adType, Long offset, Long limit) {
        this.adType = adType;
        this.offset = offset;
        this.limit = limit;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (adType != null) {
            m.put("ad_type", adType);
        }
        if (offset != null) {
            m.put("offset", String.valueOf(offset));
        }
        if (limit != null) {
            m.put("limit", String.valueOf(limit));
        }
        return m;
    }

    /** @throws IllegalArgumentException when fields are invalid */
    public void validate() {
        if (adType != null && !AD_TYPES.contains(adType)) {
            throw new IllegalArgumentException(
                    "adType must be one of " + AD_TYPES + ": " + adType);
        }
        if (offset != null && offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0: " + offset);
        }
        if (limit != null && limit <= 0) {
            throw new IllegalArgumentException("limit must be > 0: " + limit);
        }
    }
}