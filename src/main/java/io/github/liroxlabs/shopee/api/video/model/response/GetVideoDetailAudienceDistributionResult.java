package io.github.liroxlabs.shopee.api.video.model.response;

import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.video.get_video_detail_audience_distribution}: the
 * audience distribution of the viewers of one posted video.
 *
 * <p>Every field is a distribution map: the key is the category (age
 * bucket, gender, location, follow identity, hour of day, content type or
 * shopping category) and the value is the number of viewers.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetVideoDetailAudienceDistributionResult {

    /** The age distribution of the viewers (key = age bucket). */
    private Map<String, Long> age;

    /** The gender distribution of the viewers (key = gender). */
    private Map<String, Long> gender;

    /** The geographic distribution of the viewers (key = location). */
    private Map<String, Long> location;

    /**
     * The distribution of the viewers based on whether they follow the
     * profile (key = follow identity).
     */
    private Map<String, Long> identity;

    /** The distribution of video views across the hours of the day. */
    private Map<String, Long> activity;

    /** The content types the viewers are most interested in. */
    private Map<String, Long> content;

    /** The product types the viewers are most interested in. */
    private Map<String, Long> shopping;

    public GetVideoDetailAudienceDistributionResult() {
    }
}