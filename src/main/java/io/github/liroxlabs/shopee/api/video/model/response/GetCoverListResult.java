package io.github.liroxlabs.shopee.api.video.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.video.get_cover_list}: the cover image urls (one
 * per frame) of an uploaded video.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCoverListResult {

    /**
     * The image urls, one per frame of the uploaded video; select one as
     * the video cover when calling v2.video.edit_video_info.
     */
    private List<String> imageUrlList;

    public GetCoverListResult() {
    }

    public GetCoverListResult(List<String> imageUrlList) {
        this.imageUrlList = imageUrlList;
    }
}