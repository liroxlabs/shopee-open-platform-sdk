package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.get_video_detail_metric_trend}: the daily
 * trend of one metric of a posted video.
 */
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

    private GetVideoDetailMetricTrendRequest(Builder b) {
        this.postId = b.postId;
        this.metricName = b.metricName;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String postId;
        private String metricName;

        public Builder postId(String postId) {
            this.postId = postId;
            return this;
        }

        public Builder metricName(String metricName) {
            this.metricName = metricName;
            return this;
        }

        public GetVideoDetailMetricTrendRequest build() {
            GetVideoDetailMetricTrendRequest request =
                    new GetVideoDetailMetricTrendRequest(this);
            request.validate();
            return request;
        }
    }
}