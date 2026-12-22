package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared entry of the Shopee Video responses: the scheduled posting
 * info.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class VideoScheduledInfoEntry {

    /** Whether the video is posted at a scheduled time. */
    private Boolean scheduledPost;

    /** The scheduled post time (millisecond timestamp). */
    private Long scheduledPostTime;

    public VideoScheduledInfoEntry(Boolean scheduledPost, Long scheduledPostTime) {
        this.scheduledPost = scheduledPost;
        this.scheduledPostTime = scheduledPostTime;
    }
}