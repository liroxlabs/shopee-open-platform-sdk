package io.github.liroxlabs.shopee.api.returns.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.returns.query_proof}
 * ({@code GET /api/v2/returns/query_proof}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class QueryProofResult {

    /** The images in the dispute proof. */
    private List<MediaEntry> image;

    /** The videos in the dispute proof. */
    private List<MediaEntry> video;

    /** The text description of the dispute proof. */
    private String description;

    /** One image/video entry. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MediaEntry {

        /** The url of the image/video. */
        private String url;

        /** The thumbnail of the image/video. */
        private String thumbnail;
    }
}