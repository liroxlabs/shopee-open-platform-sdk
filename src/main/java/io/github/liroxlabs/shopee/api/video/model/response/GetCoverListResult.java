package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.video.get_cover_list}: the cover image urls (one
 * per frame) of an uploaded video.
 */
@NoArgsConstructor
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

    public GetCoverListResult(List<String> imageUrlList) {
        this.imageUrlList = imageUrlList;
    }
}