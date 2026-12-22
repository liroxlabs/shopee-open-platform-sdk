package io.github.liroxlabs.shopee.api.video.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.video.get_video_detail_metric_trend}: the daily
 * trend of one metric of a posted video.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailMetricTrendRequest {

    /**
     * Applicable metric names.
     */
    public static final String[] METRIC_NAMES = {
            "Views", "Likes", "Comments", "Shares", "FollowersGrowth",
            "PlacedOrders", "PlacedSales", "PlacedBuyers", "SoldItems",
            "ProductClicks", "UniqueBuyers", "ConversionRate",
            "ProductClickRate"
    };

    /** The unique identifier of the posted Shopee Video. Required. */
    private String postId;

    /** The metric to obtain the trend for. Required. */
    private String metricName;

    private GetVideoDetailMetricTrendRequest(String postId, String metricName) {
        this.postId = postId;
        this.metricName = metricName;
        validate();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("post_id", postId);
        m.put("metric_name", metricName);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (postId == null || postId.isEmpty()) {
            throw new IllegalArgumentException("postId is required");
        }
        if (metricName == null || metricName.isEmpty()) {
            throw new IllegalArgumentException("metricName is required");
        }
        for (String n : METRIC_NAMES) {
            if (n.equalsIgnoreCase(metricName)) {
                return;
            }
        }
        throw new IllegalArgumentException("metricName is invalid: " + metricName);
    }
}