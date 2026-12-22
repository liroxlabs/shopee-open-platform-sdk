package io.github.liroxlabs.shopee.api.brandportal.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One entry of the {@code video_list} request parameter of
 * {@code v2.principal.get_clip_video_performance}: a shop and the video
 * clip ids to query under it.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class VideoEntry {

    /** The shop identifier that owns the videos. Required. */
    private Long shopId;

    /** The video ids to query under the shop. Required. */
    private List<Long> videoIds;

    /**
     * The currency for amount-based metrics (LOCAL or USD); defaults to USD
     * when omitted.
     */
    private String currency;

    public VideoEntry(Long shopId, List<Long> videoIds, String currency) {
        this.shopId = shopId;
        this.videoIds = videoIds;
        this.currency = currency;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopId == null) {
            throw new IllegalArgumentException("shopId is required");
        }
        BrandPortalValidate.idList("videoIds", videoIds, 100);
        BrandPortalValidate.currency(currency);
    }
}